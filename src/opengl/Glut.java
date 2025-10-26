package opengl;

import java.lang.foreign.AddressLayout;
import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.SymbolLookup;
import java.lang.foreign.ValueLayout;
import java.lang.foreign.ValueLayout.OfInt;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.function.IntConsumer;

public class Glut {
	final Linker linker;
	final SymbolLookup GLUT;
	final Arena arena;
	
	final MethodHandle 
		glutInit,
		glutInitDisplayMode,
		glutInitWindowPosition,
		glutInitWindowSize,
		glutCreateWindow,
		glutDisplayFunc,
		glutReshapeFunc,
		glutMainLoop,
		glutSwapBuffers,
		glutIdleFunc,
		glutTimerFunc,
		glutPostRedisplay,
		glutGet;
	
	public static final int
		GLUT_RGB                          = 0x0000,
		GLUT_RGBA                         = 0x0000,
		GLUT_INDEX                        = 0x0001,
		GLUT_SINGLE                       = 0x0000,
		GLUT_DOUBLE                       = 0x0002,
		GLUT_ACCUM                        = 0x0004,
		GLUT_ALPHA                        = 0x0008,
		GLUT_DEPTH                        = 0x0010,
		GLUT_STENCIL                      = 0x0020,
		GLUT_MULTISAMPLE                  = 0x0080,
		GLUT_STEREO                       = 0x0100,
		GLUT_LUMINANCE                    = 0x0200,
		
		GLUT_ELAPSED_TIME                 = 0x02BC;
	

	public Glut(Arena arena) {
		linker = Linker.nativeLinker();
        GLUT = SymbolLookup.libraryLookup("freeglut", arena);
        glutInit = initFunction("glutInit",  
        	FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS)
        );
        glutInitDisplayMode = initFunction("glutInitDisplayMode", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT)
        );
        glutInitWindowPosition = initFunction("glutInitWindowPosition", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT, ValueLayout.JAVA_INT)
        );
        glutInitWindowSize = initFunction("glutInitWindowSize", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT, ValueLayout.JAVA_INT)
        );
        glutCreateWindow = initFunction("glutCreateWindow", 
            FunctionDescriptor.ofVoid(ValueLayout.ADDRESS)
        );
        glutDisplayFunc = initFunction("glutDisplayFunc", 
        	FunctionDescriptor.ofVoid(ValueLayout.ADDRESS)
        );
        glutIdleFunc = initFunction("glutIdleFunc", 
        	FunctionDescriptor.ofVoid(ValueLayout.ADDRESS)
        );
        glutReshapeFunc = initFunction("glutReshapeFunc", 
        	FunctionDescriptor.ofVoid(ValueLayout.ADDRESS)
        );
        glutTimerFunc = initFunction("glutTimerFunc", 
        	FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT, ValueLayout.ADDRESS, ValueLayout.JAVA_INT)
        );
        glutMainLoop = initFunction("glutMainLoop", FunctionDescriptor.ofVoid());
        glutSwapBuffers = initFunction("glutSwapBuffers", FunctionDescriptor.ofVoid());
        glutPostRedisplay = initFunction("glutPostRedisplay", FunctionDescriptor.ofVoid());
        glutGet = initFunction("glutGet", FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.JAVA_INT));
        this.arena = arena;
	}

	public void init(String[] args) throws Throwable {
    	MemorySegment argc = arena.allocateFrom(OfInt.JAVA_INT, args.length);
    	MemorySegment argv = arena.allocate(ValueLayout.ADDRESS, args.length);
    	for (int i = 0; i < args.length; i++) {
    		argv.set(AddressLayout.ADDRESS, i, arena.allocateFrom(args[i]));
		}

		glutInit.invokeExact(argc, argv);
	}

	void initGlut(String[] argv) throws Throwable {
		MemorySegment[] ms = new MemorySegment[argv.length];
		for (int i = 0; i < argv.length; i++) {
			ms[i] = arena.allocateFrom(argv[i]);
		}
		MemorySegment argc = arena.allocateFrom(OfInt.JAVA_INT, argv.length);
		MemorySegment args = null; //arena.a
		glutInit.invoke(argc, args);
	}
	
	public void initDisplayMode(int mode) throws Throwable {
		glutInitDisplayMode.invokeExact(mode);
	}
	
	public void initWindowPosition(int x, int y) throws Throwable {
		glutInitWindowPosition.invokeExact(x, y);
	}
	
	public void initWindowSize(int x, int y) throws Throwable {
		glutInitWindowSize.invokeExact(x, y);
	}
	
	public void createWindow(String title) throws Throwable {
		MemorySegment _title = arena.allocateFrom(title);
		glutCreateWindow.invokeExact(_title);
	}
	
	public void displayFunc(Runnable callback) throws Throwable {
		MethodHandle callBackHandle = MethodHandles.lookup()
			.findVirtual(Runnable.class, "run",  MethodType.methodType(void.class))
			.bindTo(callback);
		MemorySegment _callback = linker.upcallStub(callBackHandle, FunctionDescriptor.ofVoid(), arena);
		glutDisplayFunc.invokeExact(_callback);
	}
	
	@FunctionalInterface
	public static interface IntBiConsumer {
		void accept(int a, int b);
	}
	
	public void reshapeFunc(IntBiConsumer callback) throws Throwable {
		MethodHandle callBackHandle = MethodHandles.lookup()
			.findVirtual(IntBiConsumer.class, "accept",  MethodType.methodType(void.class, int.class, int.class))
			.bindTo(callback);
		MemorySegment _callback = linker.upcallStub(callBackHandle, FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT, ValueLayout.JAVA_INT), arena);
		glutReshapeFunc.invokeExact(_callback);
	}
	
	public void swapBuffers() throws Throwable {
		glutSwapBuffers.invokeExact();
	}
	
	public void mainLoop() throws Throwable {
		glutMainLoop.invokeExact();
	}
	
    // To acquire MethodHandle for foreign function all we need is the name and the descriptor (the function signature)
    private MethodHandle initFunction(String functionName, FunctionDescriptor descriptor) {
        var functionAddress = GLUT.find(functionName).orElseThrow();

        return linker.downcallHandle(functionAddress, descriptor);
    }



	public void idleFunc(Runnable callback) throws Throwable {
		MethodHandle callBackHandle = MethodHandles.lookup()
			.findVirtual(Runnable.class, "run",  MethodType.methodType(void.class))
			.bindTo(callback);
		MemorySegment _callback = linker.upcallStub(callBackHandle, FunctionDescriptor.ofVoid(), arena);
		glutIdleFunc.invokeExact(_callback);
	}



	public void postRedisplay() throws Throwable {
		glutPostRedisplay.invokeExact();
	}

	public void timerFunc(int ms, IntConsumer callback, int value) throws Throwable {
		MethodHandle callBackHandle = MethodHandles.lookup()
			.findVirtual(IntConsumer.class, "accept",  MethodType.methodType(void.class, int.class))
			.bindTo(callback);
		MemorySegment _callback = linker.upcallStub(callBackHandle, FunctionDescriptor.ofVoid(ValueLayout.JAVA_INT), arena);
		glutTimerFunc.invokeExact(ms, _callback, value);
	}
	
	public int get(int query) throws Throwable {
		return (int) glutGet.invokeExact(query);
	}
	
}