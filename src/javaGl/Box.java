package javaGl;

import opengl.GL;

public class Box {
	
	float tra_x = 0.0f;
	float tra_y = 0.0f;
	float tra_z = 0.0f;
	
	public float rot_x = 0.0f;
	public float rot_y = 0.0f;
	
	public void draw(GL gl) {
		
		try {
			gl.pushMatrix();
			gl.rotatef(rot_x, 1.0f, 0.0f, 0.0f);
			gl.rotatef(rot_y, 0.0f, 1.0f, 0.0f);
			
			gl.translatef(tra_x, tra_y, tra_z);
	
			gl.begin(GL.GL_QUADS);
		    gl.color3f( 1, 0, 0 ); // red -- back
		    gl.vertex3f( -0.5f, -0.5f, 0.5f );
		    gl.vertex3f(  0.5f, -0.5f, 0.5f );
		    gl.vertex3f(  0.5f,  0.5f, 0.5f );
		    gl.vertex3f( -0.5f,  0.5f, 0.5f );
		    
		    gl.color3f( 0, 0, 1 ); // blue -- right
		    gl.vertex3f(  0.5f, -0.5f,  0.5f );
		    gl.vertex3f(  0.5f, -0.5f, -0.5f );
		    gl.vertex3f(  0.5f,  0.5f, -0.5f );
		    gl.vertex3f(  0.5f,  0.5f,  0.5f );
		    
		    gl.color3f( 1, 1, 0 ); // yellow -- left
		    gl.vertex3f( -0.5f, -0.5f, -0.5f );
		    gl.vertex3f( -0.5f, -0.5f,  0.5f );
		    gl.vertex3f( -0.5f,  0.5f,  0.5f );
		    gl.vertex3f( -0.5f,  0.5f, -0.5f );
		    
		    gl.color3f( 0, 1, 0 ); // green -- bottom
		    gl.vertex3f( -0.5f, -0.5f, -0.5f );
		    gl.vertex3f(  0.5f, -0.5f, -0.5f );
		    gl.vertex3f(  0.5f, -0.5f,  0.5f );
		    gl.vertex3f( -0.5f, -0.5f,  0.5f );
		    
		    gl.color3f( 0, 1, 1 ); // cyan -- top
		    gl.vertex3f( -0.5f, 0.5f, -0.5f );
		    gl.vertex3f(  0.5f, 0.5f, -0.5f );
		    gl.vertex3f(  0.5f, 0.5f,  0.5f );
		    gl.vertex3f( -0.5f, 0.5f,  0.5f );
		    
		    gl.color3f( 1, 0, 1 ); // magenta -- front
		    gl.vertex3f( -0.5f, -0.5f, -0.5f );
		    gl.vertex3f(  0.5f, -0.5f, -0.5f );
		    gl.vertex3f(  0.5f,  0.5f, -0.5f );
		    gl.vertex3f( -0.5f,  0.5f, -0.5f );
		    gl.end(); 

		    gl.popMatrix();
		} catch( Throwable e ) {
			e.printStackTrace();
		}
	}
}
