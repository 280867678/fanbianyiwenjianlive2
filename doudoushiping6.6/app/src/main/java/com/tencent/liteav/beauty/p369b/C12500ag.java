package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p380k.C12800l;
import java.nio.Buffer;

/* renamed from: com.tencent.liteav.beauty.b.ag */
/* loaded from: classes5.dex */
public class C12500ag extends C12800l {

    /* renamed from: x */
    private static String f42970x = "varying lowp vec2 textureCoordinate;\n   \n  uniform sampler2D inputImageTexture;\n  uniform mediump float alphaBlend;\n  \n  void main()\n  {\n      mediump vec4 color = texture2D(inputImageTexture, textureCoordinate);\n       if (0.0 == color.a){\n            gl_FragColor = color;\n       }else{\n            gl_FragColor = vec4(color.rgb, alphaBlend);\n       } \n  }\n";

    /* renamed from: z */
    private static String f42971z = "AlphaTexture";

    /* renamed from: y */
    private int f42973y = -1;

    /* renamed from: A */
    private boolean f42972A = false;

    public C12500ag() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        if (!super.mo28323a()) {
            TXCLog.m29916e(f42971z, "onInit failed!");
            return false;
        }
        this.f42973y = GLES20.glGetUniformLocation(this.f42600a, "alphaBlend");
        m29735a(1.0f);
        return true;
    }

    /* renamed from: a */
    public void m29735a(float f) {
        m30037a(this.f42973y, f);
    }

    /* renamed from: c */
    public void m29734c(boolean z) {
        this.f42972A = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.beauty.p369b.C12501ah, com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: j */
    public void mo29658j() {
        if (this.f42980t && this.f42978r != null) {
            GLES20.glEnable(3042);
            if (true == this.f42972A) {
                GLES20.glBlendFunc(773, 772);
            } else {
                GLES20.glBlendFunc(770, 771);
            }
            GLES20.glActiveTexture(33984);
            for (int i = 0; i < this.f42978r.length; i++) {
                if (this.f42978r[i] != null) {
                    GLES20.glBindTexture(3553, this.f42978r[i].f42988d[0]);
                    GLES20.glUniform1i(this.f42602c, 0);
                    GLES20.glVertexAttribPointer(this.f42601b, 2, 5126, false, 8, (Buffer) this.f42978r[i].f42985a);
                    GLES20.glEnableVertexAttribArray(this.f42601b);
                    GLES20.glVertexAttribPointer(this.f42603d, 4, 5126, false, 16, (Buffer) this.f42978r[i].f42986b);
                    GLES20.glEnableVertexAttribArray(this.f42603d);
                    GLES20.glDrawElements(4, f42975v.length, 5123, this.f42982w);
                    GLES20.glDisableVertexAttribArray(this.f42601b);
                    GLES20.glDisableVertexAttribArray(this.f42603d);
                }
            }
            GLES20.glDisable(3042);
        }
    }
}
