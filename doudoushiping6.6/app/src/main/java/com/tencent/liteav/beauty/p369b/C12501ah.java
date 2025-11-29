package com.tencent.liteav.beauty.p369b;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.beauty.C12542d;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.List;

/* renamed from: com.tencent.liteav.beauty.b.ah */
/* loaded from: classes5.dex */
public class C12501ah extends C12431g {

    /* renamed from: B */
    private String f42977B;

    /* renamed from: r */
    protected C12502a[] f42978r;

    /* renamed from: s */
    protected List<C12542d.C12547d> f42979s;

    /* renamed from: t */
    protected boolean f42980t;

    /* renamed from: u */
    protected int f42981u;

    /* renamed from: w */
    protected ShortBuffer f42982w;

    /* renamed from: x */
    private C12502a f42983x;

    /* renamed from: y */
    private int f42984y;

    /* renamed from: v */
    protected static final short[] f42975v = {1, 2, 0, 2, 0, 3};

    /* renamed from: z */
    private static final float[] f42976z = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};

    /* renamed from: A */
    private static final float[] f42974A = {0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: com.tencent.liteav.beauty.b.ah$a */
    /* loaded from: classes5.dex */
    public class C12502a {

        /* renamed from: c */
        public Bitmap f42987c;

        /* renamed from: a */
        public FloatBuffer f42985a = null;

        /* renamed from: b */
        public FloatBuffer f42986b = null;

        /* renamed from: d */
        public int[] f42988d = null;

        public C12502a() {
        }
    }

    public C12501ah(String str, String str2) {
        super(str, str2);
        this.f42978r = null;
        this.f42983x = null;
        this.f42979s = null;
        this.f42980t = false;
        this.f42981u = 1;
        this.f42984y = 1;
        this.f42982w = null;
        this.f42977B = "GPUWatermark";
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(f42975v.length * 2);
        allocateDirect.order(ByteOrder.nativeOrder());
        this.f42982w = allocateDirect.asShortBuffer();
        this.f42982w.put(f42975v);
        this.f42982w.position(0);
        this.f42614o = true;
    }

    public C12501ah() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: e */
    public void mo28353e() {
        super.mo28353e();
        this.f42980t = false;
        m29727r();
    }

    /* renamed from: d */
    public void m29728d(boolean z) {
        this.f42980t = z;
    }

    /* renamed from: a */
    public void m29731a(Bitmap bitmap, float f, float f2, float f3, int i) {
        if (bitmap == null) {
            C12502a[] aVarArr = this.f42978r;
            if (aVarArr != null && aVarArr[i] != null) {
                String str = this.f42977B;
                Log.i(str, "release " + i + " water mark!");
                if (this.f42978r[i].f42988d != null) {
                    GLES20.glDeleteTextures(1, this.f42978r[i].f42988d, 0);
                }
                C12502a[] aVarArr2 = this.f42978r;
                aVarArr2[i].f42988d = null;
                aVarArr2[i].f42987c = null;
                aVarArr2[i] = null;
                return;
            }
            return;
        }
        C12502a[] aVarArr3 = this.f42978r;
        if (aVarArr3[i] == null || i >= aVarArr3.length) {
            Log.e(this.f42977B, "index is too large for mSzWaterMark!");
            return;
        }
        m29733a(bitmap.getWidth(), bitmap.getHeight(), f, f2, f3, i);
        if (this.f42978r[i].f42988d == null) {
            C12502a[] aVarArr4 = this.f42978r;
            aVarArr4[i].f42988d = new int[1];
            GLES20.glGenTextures(1, aVarArr4[i].f42988d, 0);
            GLES20.glBindTexture(3553, this.f42978r[i].f42988d[0]);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
        }
        if (this.f42978r[i].f42987c == null || !this.f42978r[i].f42987c.equals(bitmap)) {
            GLES20.glBindTexture(3553, this.f42978r[i].f42988d[0]);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
        }
        this.f42978r[i].f42987c = bitmap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m29733a(int i, int i2, float f, float f2, float f3, int i3) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(f42976z.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        this.f42978r[i3].f42985a = allocateDirect.asFloatBuffer();
        float[] fArr = new float[f42976z.length];
        fArr[0] = (f * 2.0f) - 1.0f;
        fArr[1] = 1.0f - (f2 * 2.0f);
        fArr[2] = fArr[0];
        fArr[3] = fArr[1] - (((((i2 / i) * f3) * this.f42604e) / this.f42605f) * 2.0f);
        fArr[4] = fArr[0] + (f3 * 2.0f);
        fArr[5] = fArr[3];
        fArr[6] = fArr[4];
        fArr[7] = fArr[1];
        for (int i4 = 1; i4 <= 7; i4 += 2) {
            fArr[i4] = fArr[i4] * (-1.0f);
        }
        this.f42978r[i3].f42985a.put(fArr);
        this.f42978r[i3].f42985a.position(0);
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(f42974A.length * 4);
        allocateDirect2.order(ByteOrder.nativeOrder());
        this.f42978r[i3].f42986b = allocateDirect2.asFloatBuffer();
        this.f42978r[i3].f42986b.put(f42974A);
        this.f42978r[i3].f42986b.position(0);
    }

    /* renamed from: a */
    public void m29732a(Bitmap bitmap, float f, float f2, float f3) {
        if (this.f42978r == null) {
            this.f42978r = new C12502a[1];
        }
        C12502a[] aVarArr = this.f42978r;
        if (aVarArr[0] == null) {
            aVarArr[0] = new C12502a();
        }
        m29731a(bitmap, f, f2, f3, 0);
        this.f42983x = this.f42978r[0];
    }

    /* renamed from: a */
    public void m29730a(List<C12542d.C12547d> list) {
        List<C12542d.C12547d> list2 = this.f42979s;
        if (list2 == null || !m29729a(list2, list)) {
            this.f42979s = list;
            C12502a[] aVarArr = this.f42978r;
            if (aVarArr != null && aVarArr.length > 1) {
                int i = this.f42984y;
                while (true) {
                    C12502a[] aVarArr2 = this.f42978r;
                    if (i >= aVarArr2.length) {
                        break;
                    }
                    if (aVarArr2[i].f42988d != null) {
                        GLES20.glDeleteTextures(1, this.f42978r[i].f42988d, 0);
                    }
                    i++;
                }
            }
            this.f42978r = new C12502a[list.size() + this.f42984y];
            this.f42978r[0] = this.f42983x;
            for (int i2 = 0; i2 < list.size(); i2++) {
                C12542d.C12547d dVar = list.get(i2);
                if (dVar != null) {
                    this.f42978r[this.f42984y + i2] = new C12502a();
                    m29731a(dVar.f43244a, dVar.f43245b, dVar.f43246c, dVar.f43247d, i2 + this.f42984y);
                }
            }
            return;
        }
        Log.i(this.f42977B, "Same markList");
    }

    /* renamed from: a */
    private boolean m29729a(List<C12542d.C12547d> list, List<C12542d.C12547d> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            C12542d.C12547d dVar = list.get(i);
            C12542d.C12547d dVar2 = list2.get(i);
            if (!(dVar.f43244a.equals(dVar2.f43244a) && dVar.f43245b == dVar2.f43245b && dVar.f43246c == dVar2.f43246c && dVar.f43247d == dVar2.f43247d)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    private void m29727r() {
        if (this.f42978r != null) {
            int i = 0;
            while (true) {
                C12502a[] aVarArr = this.f42978r;
                if (i >= aVarArr.length) {
                    break;
                }
                if (aVarArr[i] != null) {
                    if (aVarArr[i].f42988d != null) {
                        GLES20.glDeleteTextures(1, this.f42978r[i].f42988d, 0);
                    }
                    C12502a[] aVarArr2 = this.f42978r;
                    aVarArr2[i].f42988d = null;
                    aVarArr2[i].f42987c = null;
                    aVarArr2[i] = null;
                }
                i++;
            }
        }
        this.f42978r = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: j */
    public void mo29658j() {
        super.mo29658j();
        if (this.f42980t) {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(this.f42981u, 771);
            GLES20.glActiveTexture(33984);
            int i = 0;
            while (true) {
                C12502a[] aVarArr = this.f42978r;
                if (i < aVarArr.length) {
                    if (aVarArr[i] != null) {
                        GLES20.glBindTexture(3553, aVarArr[i].f42988d[0]);
                        GLES20.glUniform1i(this.f42602c, 0);
                        GLES20.glVertexAttribPointer(this.f42601b, 2, 5126, false, 8, (Buffer) this.f42978r[i].f42985a);
                        GLES20.glEnableVertexAttribArray(this.f42601b);
                        GLES20.glVertexAttribPointer(this.f42603d, 4, 5126, false, 16, (Buffer) this.f42978r[i].f42986b);
                        GLES20.glEnableVertexAttribArray(this.f42603d);
                        GLES20.glDrawElements(4, f42975v.length, 5123, this.f42982w);
                        GLES20.glDisableVertexAttribArray(this.f42601b);
                        GLES20.glDisableVertexAttribArray(this.f42603d);
                    }
                    i++;
                } else {
                    GLES20.glDisable(3042);
                    return;
                }
            }
        }
    }
}
