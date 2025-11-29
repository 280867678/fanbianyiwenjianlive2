package io.agora.rtc.gdp;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import com.slzhibo.library.utils.ConstantUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import org.apache.commons.compress.archivers.tar.TarConstants;

public class GlUtil {
    public static final float[] IDENTITY_MATRIX = new float[16];
    private static final int SIZEOF_FLOAT = 4;
    public static final String TAG = "GDPGlUtil";

    static {
        Matrix.setIdentityM(IDENTITY_MATRIX, 0);
    }

    private GlUtil() {
    }

    public static int createProgram(String str, String str2) {
        str = loadShader(35633, str);
        int i = 0;
        if (str == null) {
            return 0;
        }
        str2 = loadShader(35632, str2);
        if (str2 == null) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        checkGlError("glCreateProgram");
        String str3 = TAG;
        if (glCreateProgram == 0) {
            Log.e(str3, "Could not create program");
        }
        GLES20.glAttachShader(glCreateProgram, str);
        str = "glAttachShader";
        checkGlError(str);
        GLES20.glAttachShader(glCreateProgram, str2);
        checkGlError(str);
        GLES20.glLinkProgram(glCreateProgram);
        str2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, str2, 0);
        if (str2[0] != 1) {
            Log.e(str3, "Could not link program: ");
            Log.e(str3, GLES20.glGetProgramInfoLog(glCreateProgram));
            GLES20.glDeleteProgram(glCreateProgram);
        } else {
            i = glCreateProgram;
        }
        return i;
    }

    public static int loadShader(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("glCreateShader type=");
        stringBuilder.append(i);
        checkGlError(stringBuilder.toString());
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        str = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, str, 0);
        if (str[0] != null) {
            return glCreateShader;
        }
        str = new StringBuilder();
        str.append("Could not compile shader ");
        str.append(i);
        str.append(":");
        i = str.toString();
        str = TAG;
        Log.e(str, i);
        i = new StringBuilder();
        i.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        i.append(GLES20.glGetShaderInfoLog(glCreateShader));
        Log.e(str, i.toString());
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    public static void checkGlError(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(": glError 0x");
            stringBuilder.append(Integer.toHexString(glGetError));
            str = stringBuilder.toString();
            Log.e(TAG, str);
            throw new RuntimeException(str);
        }
    }

    public static void checkLocation(int i, String str) {
        if (i < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to locate '");
            stringBuilder.append(str);
            stringBuilder.append("' in program");
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    public static int createImageTexture(ByteBuffer byteBuffer, int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i4 = iArr[0];
        checkGlError("glGenTextures");
        GLES20.glBindTexture(3553, i4);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, TarConstants.DEFAULT_BLKSIZE, 9729);
        String str = "loadImageTexture";
        checkGlError(str);
        GLES20.glTexImage2D(3553, 0, i3, i, i2, 0, i3, 5121, byteBuffer);
        checkGlError(str);
        return i4;
    }

    public static FloatBuffer createFloatBuffer(float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(null);
        return asFloatBuffer;
    }

    public static void logVersionInfo() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("vendor  : ");
        stringBuilder.append(GLES20.glGetString(7936));
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        Log.i(str, stringBuilder2);
        stringBuilder = new StringBuilder();
        stringBuilder.append("renderer: ");
        stringBuilder.append(GLES20.glGetString(7937));
        Log.i(str, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("version : ");
        stringBuilder.append(GLES20.glGetString(7938));
        Log.i(str, stringBuilder.toString());
    }
}
