package com.tencent.liteav.basic.p363e;

import android.graphics.PointF;
import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import com.umeng.socialize.net.dplus.C16398a;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.LinkedList;

/* renamed from: com.tencent.liteav.basic.e.g */
/* loaded from: classes5.dex */
public class C12431g {

    /* renamed from: a */
    protected int f42600a;

    /* renamed from: b */
    protected int f42601b;

    /* renamed from: c */
    protected int f42602c;

    /* renamed from: d */
    protected int f42603d;

    /* renamed from: e */
    protected int f42604e;

    /* renamed from: f */
    protected int f42605f;

    /* renamed from: g */
    protected boolean f42606g;

    /* renamed from: h */
    protected FloatBuffer f42607h;

    /* renamed from: i */
    protected FloatBuffer f42608i;

    /* renamed from: j */
    protected float[] f42609j;

    /* renamed from: k */
    protected float[] f42610k;

    /* renamed from: l */
    protected AbstractC12439a f42611l;

    /* renamed from: m */
    protected int f42612m;

    /* renamed from: n */
    protected int f42613n;

    /* renamed from: o */
    protected boolean f42614o;

    /* renamed from: p */
    protected boolean f42615p;

    /* renamed from: q */
    protected boolean f42616q;

    /* renamed from: r */
    private final LinkedList<Runnable> f42617r;

    /* renamed from: s */
    private final String f42618s;

    /* renamed from: t */
    private final String f42619t;

    /* renamed from: u */
    private boolean f42620u;

    /* renamed from: v */
    private int f42621v;

    /* renamed from: w */
    private float[] f42622w;

    /* renamed from: x */
    private String f42623x;

    /* renamed from: com.tencent.liteav.basic.e.g$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12439a {
        /* renamed from: a */
        void mo27460a(int i);
    }

    /* renamed from: d */
    public void mo29645d() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public void mo29659i() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public void mo29658j() {
    }

    public C12431g() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}", false);
    }

    public C12431g(String str, String str2) {
        this(str, str2, false);
    }

    public C12431g(String str, String str2, boolean z) {
        this.f42620u = false;
        this.f42621v = -1;
        this.f42622w = null;
        this.f42612m = -1;
        this.f42613n = -1;
        this.f42614o = false;
        this.f42615p = false;
        this.f42616q = false;
        this.f42623x = "TXCGPUFilter";
        this.f42617r = new LinkedList<>();
        this.f42618s = str;
        this.f42619t = str2;
        this.f42616q = z;
        if (true == z) {
            TXCLog.m29915i(this.f42623x, "set Oes fileter");
        }
        this.f42607h = ByteBuffer.allocateDirect(C12445k.f42672e.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f42609j = C12445k.f42672e;
        this.f42607h.put(this.f42609j).position(0);
        this.f42608i = ByteBuffer.allocateDirect(C12445k.f42668a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f42610k = C12445k.m29993a(EnumC12444j.NORMAL, false, true);
        this.f42608i.put(this.f42610k).position(0);
    }

    /* renamed from: c */
    public boolean mo29655c() {
        this.f42600a = C12441i.m30001a(this.f42618s, this.f42619t);
        if (this.f42600a == 0 || !mo28323a()) {
            this.f42606g = false;
        } else {
            this.f42606g = true;
        }
        mo29645d();
        return this.f42606g;
    }

    /* renamed from: a */
    public void mo28355a(boolean z) {
        this.f42614o = z;
    }

    /* renamed from: b */
    public void m30024b(boolean z) {
        this.f42615p = z;
        String str = this.f42623x;
        TXCLog.m29915i(str, "set Nearest model " + z);
    }

    /* renamed from: a */
    public void m30031a(AbstractC12439a aVar) {
        this.f42620u = aVar != null;
        this.f42611l = aVar;
    }

    /* renamed from: a */
    public boolean mo28323a() {
        this.f42601b = GLES20.glGetAttribLocation(this.f42600a, C16398a.f51281O);
        this.f42602c = GLES20.glGetUniformLocation(this.f42600a, "inputImageTexture");
        this.f42621v = GLES20.glGetUniformLocation(this.f42600a, "textureTransform");
        this.f42603d = GLES20.glGetAttribLocation(this.f42600a, "inputTextureCoordinate");
        return true;
    }

    /* renamed from: e */
    public void mo28353e() {
        GLES20.glDeleteProgram(this.f42600a);
        mo29295b();
        this.f42606g = false;
    }

    /* renamed from: b */
    public void mo29295b() {
        mo29693f();
        this.f42605f = -1;
        this.f42604e = -1;
    }

    /* renamed from: a */
    private static float[] m30029a(FloatBuffer floatBuffer) {
        if (floatBuffer.limit() <= 0) {
            return null;
        }
        float[] fArr = new float[floatBuffer.limit()];
        for (int i = 0; i < floatBuffer.limit(); i++) {
            fArr[i] = floatBuffer.get(i);
        }
        return fArr;
    }

    /* renamed from: f */
    public void mo29693f() {
        int i = this.f42612m;
        if (i != -1) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.f42612m = -1;
        }
        int i2 = this.f42613n;
        if (i2 != -1) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.f42613n = -1;
        }
    }

    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        if (this.f42605f != i2 || this.f42604e != i) {
            this.f42604e = i;
            this.f42605f = i2;
            if (this.f42614o) {
                if (this.f42612m != -1) {
                    mo29693f();
                }
                int[] iArr = new int[1];
                GLES20.glGenFramebuffers(1, iArr, 0);
                this.f42612m = iArr[0];
                this.f42613n = C12441i.m30009a(i, i2, 6408, 6408);
                GLES20.glBindFramebuffer(36160, this.f42612m);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f42613n, 0);
                GLES20.glBindFramebuffer(36160, 0);
            }
        }
    }

    /* renamed from: a */
    public void mo28326a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        float[] fArr;
        GLES20.glUseProgram(this.f42600a);
        m30019k();
        if (this.f42606g) {
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.f42601b, 2, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f42601b);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.f42603d, 2, 5126, false, 0, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(this.f42603d);
            int i2 = this.f42621v;
            if (i2 >= 0 && (fArr = this.f42622w) != null) {
                GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
            }
            if (i != -1) {
                GLES20.glActiveTexture(33984);
                if (true == this.f42616q) {
                    GLES20.glBindTexture(36197, i);
                } else {
                    GLES20.glBindTexture(3553, i);
                }
                GLES20.glUniform1i(this.f42602c, 0);
            }
            mo29659i();
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f42601b);
            GLES20.glDisableVertexAttribArray(this.f42603d);
            mo29658j();
            if (true == this.f42616q) {
                GLES20.glBindTexture(36197, 0);
            } else {
                GLES20.glBindTexture(3553, 0);
            }
        }
    }

    /* renamed from: a */
    public void mo30012a(float[] fArr) {
        this.f42622w = fArr;
    }

    /* renamed from: g */
    public void m30021g() {
        if (this.f42610k != null) {
            for (int i = 0; i < 8; i += 2) {
                float[] fArr = this.f42610k;
                fArr[i] = 1.0f - fArr[i];
            }
            m30028a(this.f42609j, this.f42610k);
        }
    }

    /* renamed from: h */
    public void m30020h() {
        if (this.f42610k != null) {
            for (int i = 1; i < 8; i += 2) {
                float[] fArr = this.f42610k;
                fArr[i] = 1.0f - fArr[i];
            }
            m30028a(this.f42609j, this.f42610k);
        }
    }

    /* renamed from: b */
    public int mo28354b(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (!this.f42606g) {
            return -1;
        }
        mo28326a(i, floatBuffer, floatBuffer2);
        AbstractC12439a aVar = this.f42611l;
        if (!(aVar instanceof AbstractC12439a)) {
            return 1;
        }
        aVar.mo27460a(i);
        return 1;
    }

    /* renamed from: b */
    public int m30027b(int i) {
        return mo28354b(i, this.f42607h, this.f42608i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public void m30019k() {
        while (!this.f42617r.isEmpty()) {
            this.f42617r.removeFirst().run();
        }
    }

    /* renamed from: a */
    public int mo28357a(int i, int i2, int i3) {
        if (!this.f42606g) {
            return -1;
        }
        GLES20.glBindFramebuffer(36160, i2);
        mo28326a(i, this.f42607h, this.f42608i);
        AbstractC12439a aVar = this.f42611l;
        if (aVar instanceof AbstractC12439a) {
            aVar.mo27460a(i3);
        }
        GLES20.glBindFramebuffer(36160, 0);
        return i3;
    }

    /* renamed from: a */
    public int mo29296a(int i) {
        return mo28357a(i, this.f42612m, this.f42613n);
    }

    /* renamed from: l */
    public int m30018l() {
        return this.f42613n;
    }

    /* renamed from: m */
    public int m30017m() {
        return this.f42612m;
    }

    /* renamed from: a */
    public void m30028a(float[] fArr, float[] fArr2) {
        this.f42609j = fArr;
        this.f42607h = ByteBuffer.allocateDirect(C12445k.f42672e.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f42607h.put(fArr).position(0);
        this.f42610k = fArr2;
        this.f42608i = ByteBuffer.allocateDirect(C12445k.f42668a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f42608i.put(fArr2).position(0);
    }

    /* renamed from: a */
    public float[] m30035a(int i, int i2, FloatBuffer floatBuffer, C12416a aVar, int i3) {
        float[] fArr;
        if (floatBuffer == null) {
            fArr = 4 == i3 ? C12445k.m29993a(EnumC12444j.NORMAL, false, false) : C12445k.m29993a(EnumC12444j.NORMAL, false, true);
        } else {
            fArr = m30029a(floatBuffer);
        }
        if (aVar != null) {
            float f = i * 1.0f;
            float f2 = aVar.f42521a / f;
            float f3 = ((i - aVar.f42521a) - aVar.f42523c) / f;
            float f4 = i2 * 1.0f;
            float f5 = aVar.f42522b / f4;
            float f6 = ((i2 - aVar.f42522b) - aVar.f42524d) / f4;
            for (int i4 = 0; i4 < fArr.length / 2; i4++) {
                int i5 = i4 * 2;
                if (fArr[i5] < 0.5f) {
                    fArr[i5] = fArr[i5] + f2;
                } else {
                    fArr[i5] = fArr[i5] - f3;
                }
                int i6 = i5 + 1;
                if (fArr[i6] < 0.5f) {
                    fArr[i6] = fArr[i6] + f5;
                } else {
                    fArr[i6] = fArr[i6] - f6;
                }
            }
        }
        return fArr;
    }

    /* renamed from: a */
    public void m30036a(int i, int i2, int i3, float[] fArr, float f, boolean z, boolean z2) {
        float[] fArr2;
        int i4;
        if (fArr == null) {
            fArr2 = C12445k.m29993a(EnumC12444j.NORMAL, false, true);
            i4 = i;
        } else {
            i4 = i;
            fArr2 = fArr;
        }
        float f2 = i4;
        int i5 = i2;
        float f3 = i5;
        float f4 = f2 / f3;
        if (f4 > f) {
            i4 = (int) (f3 * f);
        } else if (f4 < f) {
            i5 = (int) (f2 / f);
        }
        float f5 = (1.0f - (i4 / f2)) / 2.0f;
        float f6 = (1.0f - (i5 / f3)) / 2.0f;
        for (int i6 = 0; i6 < fArr2.length / 2; i6++) {
            int i7 = i6 * 2;
            if (fArr2[i7] < 0.5f) {
                fArr2[i7] = fArr2[i7] + f5;
            } else {
                fArr2[i7] = fArr2[i7] - f5;
            }
            int i8 = i7 + 1;
            if (fArr2[i8] < 0.5f) {
                fArr2[i8] = fArr2[i8] + f6;
            } else {
                fArr2[i8] = fArr2[i8] - f6;
            }
        }
        int i9 = i3 / 90;
        for (int i10 = 0; i10 < i9; i10++) {
            float f7 = fArr2[0];
            float f8 = fArr2[1];
            fArr2[0] = fArr2[2];
            fArr2[1] = fArr2[3];
            fArr2[2] = fArr2[6];
            fArr2[3] = fArr2[7];
            fArr2[6] = fArr2[4];
            fArr2[7] = fArr2[5];
            fArr2[4] = f7;
            fArr2[5] = f8;
        }
        if (i9 == 0 || i9 == 2) {
            if (z) {
                fArr2[0] = 1.0f - fArr2[0];
                fArr2[2] = 1.0f - fArr2[2];
                fArr2[4] = 1.0f - fArr2[4];
                fArr2[6] = 1.0f - fArr2[6];
            }
            if (z2) {
                fArr2[1] = 1.0f - fArr2[1];
                fArr2[3] = 1.0f - fArr2[3];
                fArr2[5] = 1.0f - fArr2[5];
                fArr2[7] = 1.0f - fArr2[7];
            }
        } else {
            if (z2) {
                fArr2[0] = 1.0f - fArr2[0];
                fArr2[2] = 1.0f - fArr2[2];
                fArr2[4] = 1.0f - fArr2[4];
                fArr2[6] = 1.0f - fArr2[6];
            }
            if (z) {
                fArr2[1] = 1.0f - fArr2[1];
                fArr2[3] = 1.0f - fArr2[3];
                fArr2[5] = 1.0f - fArr2[5];
                fArr2[7] = 1.0f - fArr2[7];
            }
        }
        m30028a((float[]) C12445k.f42672e.clone(), fArr2);
    }

    /* renamed from: a */
    public void m30033a(int i, FloatBuffer floatBuffer) {
        float[] fArr;
        if (floatBuffer == null) {
            fArr = C12445k.m29993a(EnumC12444j.NORMAL, false, true);
        } else {
            fArr = m30029a(floatBuffer);
        }
        int i2 = i / 90;
        for (int i3 = 0; i3 < i2; i3++) {
            float f = fArr[0];
            float f2 = fArr[1];
            fArr[0] = fArr[2];
            fArr[1] = fArr[3];
            fArr[2] = fArr[6];
            fArr[3] = fArr[7];
            fArr[6] = fArr[4];
            fArr[7] = fArr[5];
            fArr[4] = f;
            fArr[5] = f2;
        }
        m30028a((float[]) C12445k.f42672e.clone(), fArr);
    }

    /* renamed from: n */
    public boolean m30016n() {
        return this.f42606g;
    }

    /* renamed from: o */
    public int m30015o() {
        return this.f42604e;
    }

    /* renamed from: p */
    public int m30014p() {
        return this.f42605f;
    }

    /* renamed from: q */
    public int m30013q() {
        return this.f42600a;
    }

    /* renamed from: b */
    public void m30026b(final int i, final int i2) {
        m30030a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.1
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniform1i(i, i2);
            }
        });
    }

    /* renamed from: a */
    public void m30037a(final int i, final float f) {
        m30030a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.2
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniform1f(i, f);
            }
        });
    }

    /* renamed from: a */
    public void m30032a(final int i, final float[] fArr) {
        m30030a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.3
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniform2fv(i, 1, FloatBuffer.wrap(fArr));
            }
        });
    }

    /* renamed from: b */
    public void m30025b(final int i, final float[] fArr) {
        m30030a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.4
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniform3fv(i, 1, FloatBuffer.wrap(fArr));
            }
        });
    }

    /* renamed from: c */
    public void m30023c(final int i, final float[] fArr) {
        m30030a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.5
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniform4fv(i, 1, FloatBuffer.wrap(fArr));
            }
        });
    }

    /* renamed from: a */
    public void m30034a(final int i, final PointF pointF) {
        m30030a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.6
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniform2fv(i, 1, new float[]{pointF.x, pointF.y}, 0);
            }
        });
    }

    /* renamed from: d */
    public void m30022d(final int i, final float[] fArr) {
        m30030a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.7
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniformMatrix4fv(i, 1, false, fArr, 0);
            }
        });
    }

    /* renamed from: a */
    public void m30030a(Runnable runnable) {
        synchronized (this.f42617r) {
            this.f42617r.addLast(runnable);
        }
    }
}
