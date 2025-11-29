package com.tencent.liteav.p380k;

import com.tencent.liteav.beauty.C12542d;
import com.tencent.liteav.beauty.p369b.C12501ah;

/* renamed from: com.tencent.liteav.k.l */
/* loaded from: classes4.dex */
public class C12800l extends C12501ah {

    /* renamed from: x */
    private String f44532x;

    public C12800l(String str, String str2) {
        super(str, str2);
        this.f44532x = "WatermarkTexture";
        this.f42980t = true;
        this.f42981u = 770;
    }

    public C12800l() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    /* renamed from: a */
    public void m28324a(C12542d.C12547d[] dVarArr) {
        if (this.f42978r == null) {
            this.f42978r = new C12501ah.C12502a[dVarArr.length];
        }
        for (int i = 0; i < dVarArr.length; i++) {
            if (this.f42978r[i] == null) {
                this.f42978r[i] = new C12501ah.C12502a();
            }
            if (this.f42978r[i].f42988d == null) {
                this.f42978r[i].f42988d = new int[1];
            }
            m29733a(dVarArr[i].f43249f, dVarArr[i].f43250g, dVarArr[i].f43245b, dVarArr[i].f43246c, dVarArr[i].f43247d, i);
            this.f42978r[i].f42988d[0] = dVarArr[i].f43248e;
        }
    }
}
