package p067e.p170j.p171a.p172a.p215u0.p216h;

import android.annotation.TargetApi;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.text.TextUtils;
import com.tencent.qcloud.core.util.IOUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* renamed from: e.j.a.a.u0.h.d */
/* loaded from: classes.dex */
public final class GlUtil {
    /* renamed from: a */
    public static void m6608a() {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            do {
                C4646o.m6185b("Spherical.Utils", "glError " + GLU.gluErrorString(glGetError));
                glGetError = GLES20.glGetError();
            } while (glGetError != 0);
        }
    }

    @TargetApi(15)
    /* renamed from: b */
    public static int m6605b() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(iArr));
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        m6608a();
        return iArr[0];
    }

    /* renamed from: a */
    public static int m6606a(String[] strArr, String[] strArr2) {
        m6608a();
        int glCreateShader = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(glCreateShader, TextUtils.join(IOUtils.LINE_SEPARATOR_UNIX, strArr));
        GLES20.glCompileShader(glCreateShader);
        m6608a();
        int glCreateShader2 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(glCreateShader2, TextUtils.join(IOUtils.LINE_SEPARATOR_UNIX, strArr2));
        GLES20.glCompileShader(glCreateShader2);
        m6608a();
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, glCreateShader);
        GLES20.glAttachShader(glCreateProgram, glCreateShader2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            C4646o.m6185b("Spherical.Utils", "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram));
        }
        m6608a();
        return glCreateProgram;
    }

    /* renamed from: a */
    public static FloatBuffer m6607a(float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }
}
