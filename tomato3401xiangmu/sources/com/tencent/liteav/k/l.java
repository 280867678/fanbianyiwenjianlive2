package com.tencent.liteav.k;

import com.tencent.liteav.beauty.b.ah;
import com.tencent.liteav.beauty.d;

/* compiled from: TXCGPUWatermarkTextureFilter.java */
/* loaded from: classes3.dex */
public class l extends ah {
    private String x;

    public l(String str, String str2) {
        super(str, str2);
        this.x = "WatermarkTexture";
        ((ah) this).t = true;
        ((ah) this).u = 770;
    }

    public l() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    public void a(d.C0077d[] dVarArr) {
        if (((ah) this).r == null) {
            ((ah) this).r = new ah.a[dVarArr.length];
        }
        for (int i = 0; i < dVarArr.length; i++) {
            ah.a[] aVarArr = ((ah) this).r;
            if (aVarArr[i] == null) {
                aVarArr[i] = new ah.a();
            }
            ah.a[] aVarArr2 = ((ah) this).r;
            if (aVarArr2[i].d == null) {
                aVarArr2[i].d = new int[1];
            }
            a(dVarArr[i].f, dVarArr[i].g, dVarArr[i].f936b, dVarArr[i].c, dVarArr[i].d, i);
            ((ah) this).r[i].d[0] = dVarArr[i].e;
        }
    }
}
