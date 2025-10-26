package javaGl;

import java.lang.foreign.Arena;

import opengl.GL;
import opengl.GLU;
import opengl.Glut;

public class Main implements Runnable {
	
	public static void main(String[] args) throws Throwable {
		new Main().run();
	}
	
	GL gl;
	GLU glu;
	Glut glut;
	Box box;
	
	public Main() { }
	
	@Override
	public void run() {
		try (Arena arena = Arena.ofConfined()) {
			glut = new Glut(arena);
			gl = new GL(arena);
			glu = new GLU(arena);
			box = new Box();
			
			try {
	    		glut.init( new String[] { "This program" } );
	    		glut.initDisplayMode( Glut.GLUT_DOUBLE | Glut.GLUT_RGB | Glut.GLUT_DEPTH );
	    		//glut.initDisplayMode( Glut.GLUT_SINGLE );
	    		glut.initWindowPosition(50, 50);
	    		glut.initWindowSize(500, 500);
	    		glut.createWindow("Test Glut Program");
	    		
	    		glut.displayFunc(this::displayBox);
	    		glut.idleFunc(this::rotateBox);
    		
				gl.enable(GL.GL_DEPTH_TEST);

				glut.mainLoop();
			} catch (Throwable e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    		
		}
	}
	
	public void displaySimpleTriangle() {
		try {
		    gl.clearColor( 0, 0, 0, 1 );  // (In fact, this is the default.)
		    gl.clear( GL.GL_COLOR_BUFFER_BIT );
		    
		    gl.begin(GL.GL_TRIANGLES);
		    gl.color3f( 1, 0, 0 ); // red
		    gl.vertex2f( -0.8f, -0.8f );
		    gl.color3f( 0, 1, 0 ); // green
		    gl.vertex2f( 0.8f, -0.8f );
		    gl.color3f( 0, 0, 1 ); // blue
		    gl.vertex2f( 0f, 0.9f );
		    gl.end(); 
		    
		    glut.swapBuffers(); // Required to copy color buffer onto the screen
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}
	
	public void displaySimpleQuad() {
		try {
		    gl.clearColor( 0, 0, 0, 1 );  // (In fact, this is the default.)
		    gl.clear( GL.GL_COLOR_BUFFER_BIT );
		    
		    gl.begin(GL.GL_QUADS);
		    gl.color3f( 1, 0, 0 ); // red
		    gl.vertex2f( -0.8f, -0.8f );
		    gl.color3f( 0, 1, 0 ); // green
		    gl.vertex2f( 0.8f, -0.8f );
		    gl.color3f( 1, 1, 0 ); // yellow
		    gl.vertex2f( 0.8f, 0.9f );
		    gl.color3f( -0, 0, 1 ); // blue
		    gl.vertex2f( -0.8f, 0.9f );
		    gl.end(); 
		    
		    glut.swapBuffers(); // Required to copy color buffer onto the screen
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}
	
	float rotx = 0f;
	float roty = 0f;
	
	public void displayBox() {
		try {
		    gl.clearColor( 0, 0, 0, 1 );  // (In fact, this is the default.)
		    gl.clear( GL.GL_COLOR_BUFFER_BIT | GL.GL_DEPTH_BUFFER_BIT );
		    
		    // put opengl into projection matrix mode
		    gl.matrixMode(GL.GL_PROJECTION);
		    gl.loadIdentity();
		    
		    gl.matrixMode(GL.GL_MODELVIEW);
		    gl.loadIdentity();
		    
		    box.draw(gl);
		    
		    glut.swapBuffers(); // Required to copy color buffer onto the screen
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}
	
	
	transient long last = System.currentTimeMillis();
	
	public void rotateBox() {

		try {
			long current = System.currentTimeMillis();
			long diff = current - last;
			box.rot_x = (box.rot_x + 0.12f * diff ) % 360;
			box.rot_y = (box.rot_y + 0.08f * diff ) % 360;
			last = current;
			// System.out.format("diff: %d, rotx: %.3f, roty: %.3f\n", diff, rotx, roty );
			glut.postRedisplay();
		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}