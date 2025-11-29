package io.agora.rtc.gl;

import android.opengl.GLES20;
import android.util.Log;
import java.nio.FloatBuffer;

public class GlShader {
    private static final String TAG = "GlShader";
    private int program = GLES20.glCreateProgram();

    private static int compileShader(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        if (glCreateShader != 0) {
            GLES20.glShaderSource(glCreateShader, str);
            GLES20.glCompileShader(glCreateShader);
            int[] iArr = new int[]{0};
            GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
            if (iArr[0] == 1) {
                GlUtil.checkNoGLES2Error("compileShader");
                return glCreateShader;
            }
            str = new StringBuilder();
            str.append("Could not compile shader ");
            str.append(i);
            str.append(":");
            str.append(GLES20.glGetShaderInfoLog(glCreateShader));
            Log.e(TAG, str.toString());
            throw new RuntimeException(GLES20.glGetShaderInfoLog(glCreateShader));
        }
        str = new StringBuilder();
        str.append("glCreateShader() failed. GLES20 error: ");
        str.append(GLES20.glGetError());
        throw new RuntimeException(str.toString());
    }

    public GlShader(String str, String str2) {
        str = compileShader(35633, str);
        str2 = compileShader(35632, str2);
        int i = this.program;
        if (i != 0) {
            GLES20.glAttachShader(i, str);
            GLES20.glAttachShader(this.program, str2);
            GLES20.glLinkProgram(this.program);
            int[] iArr = new int[]{0};
            GLES20.glGetProgramiv(this.program, 35714, iArr, 0);
            if (iArr[0] == 1) {
                GLES20.glDeleteShader(str);
                GLES20.glDeleteShader(str2);
                GlUtil.checkNoGLES2Error("Creating GlShader");
                return;
            }
            str = new StringBuilder();
            str.append("Could not link program: ");
            str.append(GLES20.glGetProgramInfoLog(this.program));
            Log.e(TAG, str.toString());
            throw new RuntimeException(GLES20.glGetProgramInfoLog(this.program));
        }
        str2 = new StringBuilder();
        str2.append("glCreateProgram() failed. GLES20 error: ");
        str2.append(GLES20.glGetError());
        throw new RuntimeException(str2.toString());
    }

    public int getAttribLocation(String str) {
        int i = this.program;
        if (i != -1) {
            i = GLES20.glGetAttribLocation(i, str);
            if (i >= 0) {
                return i;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Could not locate '");
            stringBuilder.append(str);
            stringBuilder.append("' in program");
            throw new RuntimeException(stringBuilder.toString());
        }
        throw new RuntimeException("The program has been released");
    }

    public void setVertexAttribArray(String str, int i, FloatBuffer floatBuffer) {
        setVertexAttribArray(str, i, 0, floatBuffer);
    }

    public void setVertexAttribArray(String str, int i, int i2, FloatBuffer floatBuffer) {
        if (this.program != -1) {
            int attribLocation = getAttribLocation(str);
            GLES20.glEnableVertexAttribArray(attribLocation);
            GLES20.glVertexAttribPointer(attribLocation, i, 5126, false, i2, floatBuffer);
            GlUtil.checkNoGLES2Error("setVertexAttribArray");
            return;
        }
        throw new RuntimeException("The program has been released");
    }

    public int getUniformLocation(String str) {
        int i = this.program;
        if (i != -1) {
            i = GLES20.glGetUniformLocation(i, str);
            if (i >= 0) {
                return i;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Could not locate uniform '");
            stringBuilder.append(str);
            stringBuilder.append("' in program");
            throw new RuntimeException(stringBuilder.toString());
        }
        throw new RuntimeException("The program has been released");
    }

    public void useProgram() {
        int i = this.program;
        if (i != -1) {
            GLES20.glUseProgram(i);
            GlUtil.checkNoGLES2Error("glUseProgram");
            return;
        }
        throw new RuntimeException("The program has been released");
    }

    public void release() {
        Log.d(TAG, "Deleting shader.");
        int i = this.program;
        if (i != -1) {
            GLES20.glDeleteProgram(i);
            this.program = -1;
        }
    }
}
