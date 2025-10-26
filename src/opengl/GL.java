package opengl;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.SymbolLookup;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;

public class GL {
	final Linker linker;
	final SymbolLookup GL;
	final Arena arena;
	
	final MethodHandle 
		glMatrixMode,
		glLoadIdentity,
		glViewport,
		glClear,
		glTranslatef,
		glBegin,
		glEnd,
		glEnable,
		glVertex3f,
		glColor3f,
		glVertex2f,
		glClearColor,
		glDepthFunc,
		glClearDepth,
		glRotatef,
		glFlush,
		glPopMatrix,
		glPushMatrix;
	
	public static final int 
		GL_COLOR_BUFFER_BIT  = 0x00004000,
		GL_DEPTH_BUFFER_BIT  = 0x00000100,
		
		GL_MODELVIEW  = 0x1700,
		GL_PROJECTION = 0x1701,
		
		GL_TRIANGLES  = 0x0004,
		GL_QUADS = 0x0007,
		
		GL_DEPTH_TEST = 0x0B71,
		GL_LEQUAL = 0x0203;
				

	public GL(Arena arena) {
		linker = Linker.nativeLinker();
        GL = SymbolLookup.libraryLookup("opengl32", arena);
        this.arena = arena;
        
        glMatrixMode  = initFunction("glMatrixMode", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT)
        );
        glLoadIdentity  = initFunction("glLoadIdentity", 
        	FunctionDescriptor.ofVoid()
        );
        glViewport  = initFunction("glViewport", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT, ValueLayout.JAVA_INT, ValueLayout.JAVA_INT, ValueLayout.JAVA_INT)
        );
        glClear  = initFunction("glClear", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT)
        );
        glTranslatef = initFunction("glTranslatef", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT)
        );
        glBegin = initFunction("glBegin", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT)
        );
        glEnd = initFunction("glEnd", FunctionDescriptor.ofVoid() );
        glVertex3f = initFunction("glVertex3f", 
        		FunctionDescriptor.ofVoid(ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT)
        );
        glColor3f = initFunction("glColor3f", 
        		FunctionDescriptor.ofVoid(ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT)
        );
        glVertex2f =  initFunction("glVertex2f", 
        		FunctionDescriptor.ofVoid(ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT)
        );
        glClearColor = initFunction("glClearColor", 
        		FunctionDescriptor.ofVoid(ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT)
        );
        glEnable = initFunction("glEnable", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT)
        );
        glDepthFunc = initFunction("glDepthFunc", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT)
        );
        glClearDepth = initFunction("glClearDepth", 
	    	FunctionDescriptor.ofVoid(ValueLayout.JAVA_FLOAT)
        );
        glRotatef = initFunction("glRotatef", 
	    	FunctionDescriptor.ofVoid(ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT)
        );
        glFlush = initFunction("glFlush", FunctionDescriptor.ofVoid());
        glPopMatrix = initFunction("glPopMatrix", FunctionDescriptor.ofVoid());
        glPushMatrix = initFunction("glPushMatrix", FunctionDescriptor.ofVoid());
	}
	
    // To acquire MethodHandle for foreign function all we need is the name and the descriptor (the function signature)
    private MethodHandle initFunction(String functionName, FunctionDescriptor descriptor) {
        var functionAddress = GL.find(functionName).orElseThrow();
        return linker.downcallHandle(functionAddress, descriptor);
    }
    
    public void matrixMode(int mode) throws Throwable {
    	glMatrixMode.invokeExact(mode);
    }
    
    public void loadIdentity() throws Throwable {
		glLoadIdentity.invokeExact();
	}

	public void viewport(int a, int b, int c, int d) throws Throwable {
		glViewport.invokeExact(a, b, c, d);
	}

	public void clear(int mode) throws Throwable {
		glClear.invokeExact(mode);
	}

	public void translatef(float x, float y, float z) throws Throwable {
		glTranslatef.invokeExact(x, y, z);
	}

	public void begin(int mode) throws Throwable {
		glBegin.invokeExact(mode);
	}
	
	public void end() throws Throwable {
		glEnd.invokeExact();
	}
	
	public void color3f(float x, float y, float z) throws Throwable {
		glColor3f.invokeExact(x, y, z);
	}
	
	public void vertex3f(float x, float y, float z) throws Throwable {
		glVertex3f.invokeExact(x, y, z);
	}
	
	public void vertex2f(float x, float y) throws Throwable {
		glVertex2f.invokeExact(x, y);
	}

	public void clearColor(float r, float g, float b, float a) throws Throwable {
		glClearColor.invokeExact(r, g, b, a);
	}

	public void enable(int cap) throws Throwable {
		glEnable.invokeExact(cap);
	}

	public void depthFunc(int mode) throws Throwable {
		glDepthFunc.invokeExact(mode);
	}

	public void clearDepth(float f) throws Throwable {
		glClearDepth.invokeExact(f);
	}

	public void rotatef(float rot, float x, float y, float z) throws Throwable {
		glRotatef.invokeExact(rot, x, y, z);
	}

	public void flush() throws Throwable {
		glFlush.invokeExact();
	}

	public void popMatrix() throws Throwable {
		glPopMatrix.invokeExact();
	}
	
	public void pushMatrix() throws Throwable {
		glPushMatrix.invokeExact();
	}
}