package com.tencent.liteav.basic.p363e;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLUtils;
import com.tencent.liteav.basic.log.TXCLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* renamed from: com.tencent.liteav.basic.e.i */
/* loaded from: classes5.dex */
public class C12441i {

    /* renamed from: f */
    private static float[] f42653f = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: g */
    private static float[] f42654g = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: h */
    private static float[] f42655h = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    /* renamed from: i */
    private static float[] f42656i = {1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: j */
    private static float[] f42657j = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};

    /* renamed from: a */
    public static FloatBuffer f42648a = m30000a(f42653f);

    /* renamed from: b */
    public static FloatBuffer f42649b = m30000a(f42654g);

    /* renamed from: c */
    public static FloatBuffer f42650c = m30000a(f42655h);

    /* renamed from: d */
    public static FloatBuffer f42651d = m30000a(f42656i);

    /* renamed from: e */
    public static FloatBuffer f42652e = m30000a(f42657j);

    /* renamed from: k */
    private static int f42658k = 2;

    /* renamed from: com.tencent.liteav.basic.e.i$a */
    /* loaded from: classes5.dex */
    public static class C12442a {

        /* renamed from: a */
        public int[] f42659a = null;

        /* renamed from: b */
        public int[] f42660b = null;

        /* renamed from: c */
        public int f42661c = -1;

        /* renamed from: d */
        public int f42662d = -1;
    }

    /* renamed from: com.tencent.liteav.basic.e.i$b */
    /* loaded from: classes5.dex */
    public interface AbstractC12443b {
    }

    /* renamed from: a */
    public static void m30010a(int i) {
        f42658k = i;
    }

    /* renamed from: a */
    public static final int m30011a() {
        return f42658k;
    }

    /* renamed from: a */
    public static void m29998a(C12442a[] aVarArr) {
        if (aVarArr != null) {
            for (C12442a aVar : aVarArr) {
                if (aVar != null) {
                    m30004a(aVar);
                }
            }
        }
    }

    /* renamed from: a */
    public static C12442a[] m29997a(C12442a[] aVarArr, int i, int i2, int i3) {
        if (aVarArr == null) {
            aVarArr = new C12442a[i];
        }
        for (int i4 = 0; i4 < aVarArr.length; i4++) {
            aVarArr[i4] = m30003a(aVarArr[i4], i2, i3);
        }
        return aVarArr;
    }

    /* renamed from: a */
    public static C12442a m30003a(C12442a aVar, int i, int i2) {
        if (aVar == null) {
            aVar = new C12442a();
        }
        if (aVar.f42659a == null) {
            aVar.f42659a = new int[1];
        }
        if (aVar.f42660b == null) {
            aVar.f42660b = new int[1];
        }
        aVar.f42661c = i;
        aVar.f42662d = i2;
        m29999a(aVar.f42659a, aVar.f42660b, aVar.f42661c, aVar.f42662d);
        return aVar;
    }

    /* renamed from: a */
    public static C12442a m30004a(C12442a aVar) {
        if (aVar == null) {
            return aVar;
        }
        if (aVar.f42659a != null) {
            GLES20.glDeleteFramebuffers(1, aVar.f42659a, 0);
            aVar.f42659a = null;
        }
        if (aVar.f42660b != null) {
            GLES20.glDeleteTextures(1, aVar.f42660b, 0);
            aVar.f42660b = null;
        }
        return null;
    }

    /* renamed from: a */
    public static int m30007a(int i, int i2, int i3, int i4, int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexImage2D(3553, 0, i3, i, i2, 0, i4, 5121, null);
        return iArr[0];
    }

    /* renamed from: a */
    public static FloatBuffer m30000a(float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    /* renamed from: a */
    public static int m30008a(int i, int i2, int i3, int i4, IntBuffer intBuffer) {
        int c = m29995c();
        GLES20.glBindTexture(3553, c);
        GLES20.glTexImage2D(3553, 0, i3, i, i2, 0, i4, 5121, intBuffer);
        GLES20.glBindTexture(3553, 0);
        return c;
    }

    /* renamed from: a */
    public static int m30009a(int i, int i2, int i3, int i4) {
        return m30008a(i, i2, i3, i4, (IntBuffer) null);
    }

    /* renamed from: a */
    public static int m30005a(Bitmap bitmap, int i, boolean z) {
        int[] iArr = new int[1];
        if (i == -1) {
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(3553, iArr[0]);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
        } else {
            GLES20.glBindTexture(3553, i);
            GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap);
            iArr[0] = i;
        }
        if (z) {
            bitmap.recycle();
        }
        return iArr[0];
    }

    /* renamed from: a */
    public static int m30006a(int i, int i2, int[] iArr) {
        GLES30.glGenBuffers(1, iArr, 0);
        GLES30.glBindBuffer(35051, iArr[0]);
        GLES30.glBufferData(35051, i * i2 * 4, null, 35049);
        GLES30.glBindBuffer(35051, 0);
        return iArr[0];
    }

    /* renamed from: b */
    public static int m29996b() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        return iArr[0];
    }

    /* renamed from: a */
    public static void m29999a(int[] iArr, int[] iArr2, int i, int i2) {
        GLES20.glGenFramebuffers(1, iArr, 0);
        iArr2[0] = m30007a(i, i2, 6408, 6408, iArr2);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr2[0], 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    /* renamed from: c */
    public static int m29995c() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glBindTexture(3553, 0);
        return iArr[0];
    }

    /* renamed from: a */
    public static int m30002a(String str, int i) {
        int[] iArr = new int[1];
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        TXCLog.m29917d("Load Shader Failed", "Compilation\n" + GLES20.glGetShaderInfoLog(glCreateShader));
        return 0;
    }

    /* renamed from: a */
    public static int m30001a(String str, String str2) {
        int[] iArr = new int[1];
        int a = m30002a(str, 35633);
        if (a == 0) {
            TXCLog.m29917d("Load Program", "Vertex Shader Failed");
            return 0;
        }
        int a2 = m30002a(str2, 35632);
        if (a2 == 0) {
            TXCLog.m29917d("Load Program", "Fragment Shader Failed");
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, a);
        GLES20.glAttachShader(glCreateProgram, a2);
        GLES20.glLinkProgram(glCreateProgram);
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] <= 0) {
            TXCLog.m29917d("Load Program", "Linking Failed");
            return 0;
        }
        GLES20.glDeleteShader(a);
        GLES20.glDeleteShader(a2);
        return glCreateProgram;
    }
}
