package com.tencent.liteav;

import android.opengl.GLES20;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.beauty.b.ac;

/* compiled from: TXCGPUIllusionFilter.java */
/* loaded from: classes3.dex */
public class e extends ac {
    private int[] r = null;
    private int[] s = null;
    private g t;

    public e() {
        super("precision mediump float;  \nvarying vec2 textureCoordinate;  \nuniform sampler2D inputImageTexture;  \nuniform sampler2D inputImageTexture2;  \nvoid main() {   \n\tgl_FragColor = vec4(mix(texture2D(inputImageTexture2, textureCoordinate).rgb, texture2D(inputImageTexture, textureCoordinate).rgb, vec3(0.06,0.21,0.6)),1.0);   \n}  \n");
    }

    @Override // com.tencent.liteav.beauty.b.ac, com.tencent.liteav.basic.e.g
    public boolean a() {
        this.f824b = GLES20.glGetAttribLocation(this.f823a, "position");
        this.c = GLES20.glGetUniformLocation(this.f823a, "inputImageTexture");
        this.d = GLES20.glGetAttribLocation(this.f823a, "inputTextureCoordinate");
        ((ac) this).v = GLES20.glGetUniformLocation(q(), "inputImageTexture2");
        return true;
    }

    @Override // com.tencent.liteav.basic.e.g
    public int a(int i) {
        if (this.t == null) {
            this.t = new g();
            this.t.a(true);
            this.t.c();
            this.t.a(this.e, this.f);
            g gVar = this.t;
            gVar.a(i, gVar.m(), this.t.l());
        }
        int c = c(i, this.t.l());
        g gVar2 = this.t;
        gVar2.a(c, gVar2.m(), this.t.l());
        return c;
    }

    @Override // com.tencent.liteav.beauty.b.ac, com.tencent.liteav.basic.e.g
    public void b() {
        super.b();
        g gVar = this.t;
        if (gVar != null) {
            gVar.e();
            this.t = null;
        }
        int[] iArr = this.s;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.s = null;
        }
        int[] iArr2 = this.r;
        if (iArr2 != null) {
            GLES20.glDeleteTextures(1, iArr2, 0);
            this.r = null;
        }
    }
}
