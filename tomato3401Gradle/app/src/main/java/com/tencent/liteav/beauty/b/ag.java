package com.tencent.liteav.beauty.b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.b.ah;
import com.tencent.liteav.k.l;
import java.nio.Buffer;

/* compiled from: TXCGPUWatermarkAlphaTextureFilter.java */
/* loaded from: classes3.dex */
public class ag extends l {
    private static String x = "varying lowp vec2 textureCoordinate;\n   \n  uniform sampler2D inputImageTexture;\n  uniform mediump float alphaBlend;\n  \n  void main()\n  {\n      mediump vec4 color = texture2D(inputImageTexture, textureCoordinate);\n       if (0.0 == color.a){\n            gl_FragColor = color;\n       }else{\n            gl_FragColor = vec4(color.rgb, alphaBlend);\n       } \n  }\n";
    private static String z = "AlphaTexture";
    private int y = -1;
    private boolean A = false;

    public ag() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    @Override // com.tencent.liteav.basic.e.g
    public boolean a() {
        if (!super.a()) {
            TXCLog.e(z, "onInit failed!");
            return false;
        }
        this.y = GLES20.glGetUniformLocation(this.f823a, "alphaBlend");
        a(1.0f);
        return true;
    }

    public void a(float f) {
        a(this.y, f);
    }

    public void c(boolean z2) {
        this.A = z2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.beauty.b.ah, com.tencent.liteav.basic.e.g
    public void j() {
        if (((ah) this).t && ((ah) this).r != null) {
            GLES20.glEnable(3042);
            if (true == this.A) {
                GLES20.glBlendFunc(773, 772);
            } else {
                GLES20.glBlendFunc(770, 771);
            }
            GLES20.glActiveTexture(33984);
            int i = 0;
            while (true) {
                ah.a[] aVarArr = ((ah) this).r;
                if (i < aVarArr.length) {
                    if (aVarArr[i] != null) {
                        GLES20.glBindTexture(3553, aVarArr[i].d[0]);
                        GLES20.glUniform1i(this.c, 0);
                        GLES20.glVertexAttribPointer(this.f824b, 2, 5126, false, 8, (Buffer) ((ah) this).r[i].f909a);
                        GLES20.glEnableVertexAttribArray(this.f824b);
                        GLES20.glVertexAttribPointer(this.d, 4, 5126, false, 16, (Buffer) ((ah) this).r[i].f910b);
                        GLES20.glEnableVertexAttribArray(this.d);
                        GLES20.glDrawElements(4, ah.v.length, 5123, ((ah) this).w);
                        GLES20.glDisableVertexAttribArray(this.f824b);
                        GLES20.glDisableVertexAttribArray(this.d);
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
