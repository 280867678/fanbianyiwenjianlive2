package com.tencent.liteav;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.beauty.p369b.C12495ac;
import com.umeng.socialize.net.dplus.C16398a;

/* renamed from: com.tencent.liteav.e */
/* loaded from: classes5.dex */
public class C12592e extends C12495ac {

    /* renamed from: r */
    private int[] f43463r = null;

    /* renamed from: s */
    private int[] f43464s = null;

    /* renamed from: t */
    private C12431g f43465t;

    public C12592e() {
        super("precision mediump float;  \nvarying vec2 textureCoordinate;  \nuniform sampler2D inputImageTexture;  \nuniform sampler2D inputImageTexture2;  \nvoid main() {   \n\tgl_FragColor = vec4(mix(texture2D(inputImageTexture2, textureCoordinate).rgb, texture2D(inputImageTexture, textureCoordinate).rgb, vec3(0.06,0.21,0.6)),1.0);   \n}  \n");
    }

    @Override // com.tencent.liteav.beauty.p369b.C12495ac, com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        this.f42601b = GLES20.glGetAttribLocation(this.f42600a, C16398a.f51281O);
        this.f42602c = GLES20.glGetUniformLocation(this.f42600a, "inputImageTexture");
        this.f42603d = GLES20.glGetAttribLocation(this.f42600a, "inputTextureCoordinate");
        this.f42949v = GLES20.glGetUniformLocation(m30013q(), "inputImageTexture2");
        return true;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public int mo29296a(int i) {
        if (this.f43465t == null) {
            this.f43465t = new C12431g();
            this.f43465t.mo28355a(true);
            this.f43465t.mo29655c();
            this.f43465t.mo28335a(this.f42604e, this.f42605f);
            C12431g gVar = this.f43465t;
            gVar.mo28357a(i, gVar.m30017m(), this.f43465t.m30018l());
        }
        int c = m29743c(i, this.f43465t.m30018l());
        C12431g gVar2 = this.f43465t;
        gVar2.mo28357a(c, gVar2.m30017m(), this.f43465t.m30018l());
        return c;
    }

    @Override // com.tencent.liteav.beauty.p369b.C12495ac, com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: b */
    public void mo29295b() {
        super.mo29295b();
        C12431g gVar = this.f43465t;
        if (gVar != null) {
            gVar.mo28353e();
            this.f43465t = null;
        }
        int[] iArr = this.f43464s;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.f43464s = null;
        }
        int[] iArr2 = this.f43463r;
        if (iArr2 != null) {
            GLES20.glDeleteTextures(1, iArr2, 0);
            this.f43463r = null;
        }
    }
}
