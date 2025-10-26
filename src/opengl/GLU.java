package opengl;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.SymbolLookup;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;

public class GLU {
	final Linker linker;
	final SymbolLookup GLU;
	final Arena arena;
	
	final MethodHandle 
		gluPerspective,
		gluLookAt;
	
	public GLU(Arena arena) {
		linker = Linker.nativeLinker();
        GLU = SymbolLookup.libraryLookup("glu32", arena);
        this.arena = arena;
        
        gluPerspective  = initFunction("gluPerspective", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT)
        );
        gluLookAt  = initFunction("gluLookAt", 
            	FunctionDescriptor.ofVoid(
            		ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, 
            		ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT,
            		ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT, ValueLayout.JAVA_FLOAT)
            );
	}
	
    private MethodHandle initFunction(String functionName, FunctionDescriptor descriptor) {
        var functionAddress = GLU.find(functionName).orElseThrow();
        return linker.downcallHandle(functionAddress, descriptor);
    }
    
    public void perspective(float a, float b, float c, float d) throws Throwable {
    	gluPerspective.invokeExact(a, b, c, d);
    }

	public void lookAt(float a, float b, float c, float d, float e, float f, float g, float h, float i) throws Throwable {
		gluLookAt.invokeExact(a, b, c, d, e, f, g, h, i);
	}
	
	
}