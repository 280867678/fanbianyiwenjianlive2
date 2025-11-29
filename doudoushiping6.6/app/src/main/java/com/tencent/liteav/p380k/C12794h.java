package com.tencent.liteav.p380k;

import android.opengl.GLES20;
import com.one.cucumber.constants.C8899c;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.p380k.C12802n;

/* renamed from: com.tencent.liteav.k.h */
/* loaded from: classes4.dex */
public class C12794h extends C12431g {

    /* renamed from: r */
    private int f44510r = -1;

    /* renamed from: s */
    private int f44511s = -1;

    /* renamed from: t */
    private int f44512t = -1;

    /* renamed from: u */
    private int f44513u = -1;

    /* renamed from: v */
    private int f44514v = -1;

    /* renamed from: w */
    private int f44515w = -1;

    /* renamed from: x */
    private int f44516x = -1;

    /* renamed from: y */
    private int f44517y = -1;

    public C12794h() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "precision mediump float; \nvarying highp vec2 textureCoordinate; \nuniform sampler2D inputImageTexture; \n \nuniform float a; \nuniform float b; \nuniform float c; \nuniform float d; \nuniform float mode; \nuniform float width; \nuniform float stride; \nuniform float alpha; \n \nvoid main() \n{ \n\tgl_FragColor = texture2D(inputImageTexture, textureCoordinate); \n    if(b == 0.0){ \n\t\t//float mx = textureCoordinate.x > (stride - c) ? mod(textureCoordinate.x + c, stride) - c : textureCoordinate.x; \n\t\t//if((mode < 0.5 && mx > -1.0*c && mx <= width - c) || (mode > 0.5 && (mx > width - c || mx < -1.0 *c))){ \n\t\tfloat mx = mod(textureCoordinate.x + c, stride); \n\t\tif((mode < 0.5 && mx <= width) || (mode > 0.5 && (mx > width))){ \n\t\t\tgl_FragColor.rgb = gl_FragColor.rgb*alpha; \n\t\t} \n\t} \n} \n");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        super.mo28335a(i, i2);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        if (!super.mo28323a()) {
            return false;
        }
        this.f44511s = GLES20.glGetUniformLocation(this.f42600a, "b");
        this.f44512t = GLES20.glGetUniformLocation(this.f42600a, C8899c.C8901b.f28958c);
        this.f44514v = GLES20.glGetUniformLocation(this.f42600a, "mode");
        this.f44515w = GLES20.glGetUniformLocation(this.f42600a, "width");
        this.f44516x = GLES20.glGetUniformLocation(this.f42600a, "stride");
        this.f44517y = GLES20.glGetUniformLocation(this.f42600a, "alpha");
        return true;
    }

    /* renamed from: a */
    public void m28334a(C12802n.C12813i iVar) {
        m28336a(iVar.f44599a, iVar.f44600b, iVar.f44601c, iVar.f44602d, iVar.f44603e);
    }

    /* renamed from: a */
    private void m28336a(float f, float f2, float f3, float f4, float f5) {
        m30037a(this.f44514v, f);
        m30037a(this.f44517y, f2);
        m30037a(this.f44512t, f3 * (-1.0f));
        m30037a(this.f44515w, f4);
        m30037a(this.f44516x, f5);
    }
}
