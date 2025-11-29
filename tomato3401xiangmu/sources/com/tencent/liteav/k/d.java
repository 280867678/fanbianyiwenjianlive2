package com.tencent.liteav.k;

import android.opengl.GLES20;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.k.n;
import java.nio.FloatBuffer;

/* compiled from: TXCGPUGhostFilter.java */
/* loaded from: classes3.dex */
public class d extends g {
    private int s = -1;
    private int t = -1;
    private int u = -1;
    private float v = 0.0f;
    private g r = new g("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "precision lowp float;  \nvarying vec2 textureCoordinate;  \n\tuniform sampler2D inputImageTexture;  \n\tuniform float shift;  \n\tuniform float alpha;  \n\tvoid main() { vec4 colorShift = texture2D(inputImageTexture, textureCoordinate + vec2(shift, 0.0));  \n\tvec4 color = texture2D(inputImageTexture, textureCoordinate + vec2(shift * 0.1, 0.0));  \n\tgl_FragColor = vec4(mix(colorShift.rgb, color.rgb, alpha), color.a);  \n}  \n");

    public d() {
        super("attribute vec4 position;  \nattribute vec4 inputTextureCoordinate;\nuniform vec2 step;  \nvarying vec2 textureCoordinate;  \nvarying vec2 oneBackCoord;  \nvarying vec2 twoBackCoord;  \nvarying vec2 threeBackCoord;  \nvarying vec2 fourBackCoord;  \nvarying vec2 oneForwardCoord;  \nvarying vec2 twoForwardCoord;  \nvarying vec2 threeForwardCoord;  \nvarying vec2 fourForwardCoord;  \nvoid main() {  \n\tgl_Position = position;  \n\tvec2 coord = inputTextureCoordinate.xy;  \n\ttextureCoordinate = coord;  \n\toneBackCoord = coord.xy - step;  \n\ttwoBackCoord = coord.xy - 2.0 * step;  \n\tthreeBackCoord = coord.xy - 3.0 * step;  \n\tfourBackCoord = coord.xy - 4.0 * step;  \n\toneForwardCoord = coord.xy + step;  \n\ttwoForwardCoord = coord.xy + 2.0 * step;  \n\tthreeForwardCoord = coord.xy + 3.0 * step;  \n\tfourForwardCoord = coord.xy + 4.0 * step;  \n}  \n", "precision mediump float;  \nuniform sampler2D inputImageTexture;  \nvarying vec2 textureCoordinate;  \nvarying vec2 oneBackCoord;  \nvarying vec2 twoBackCoord;  \nvarying vec2 threeBackCoord;  \nvarying vec2 fourBackCoord;  \nvarying vec2 oneForwardCoord;  \nvarying vec2 twoForwardCoord;  \nvarying vec2 threeForwardCoord;  \nvarying vec2 fourForwardCoord;  \nvoid main() {   \n\tlowp vec4 fragmentColor = texture2D(inputImageTexture, textureCoordinate) * 0.18;  \n\tfragmentColor += texture2D(inputImageTexture, oneBackCoord) * 0.15;  \n\tfragmentColor += texture2D(inputImageTexture, twoBackCoord) * 0.12;  \n\tfragmentColor += texture2D(inputImageTexture, threeBackCoord) * 0.09;  \n\tfragmentColor += texture2D(inputImageTexture, fourBackCoord) * 0.05;  \n\tfragmentColor += texture2D(inputImageTexture, oneForwardCoord) * 0.15;  \n\tfragmentColor += texture2D(inputImageTexture, twoForwardCoord) * 0.12;  \n\tfragmentColor += texture2D(inputImageTexture, threeForwardCoord) * 0.09;  \n\tfragmentColor += texture2D(inputImageTexture, fourForwardCoord) * 0.05;  \n\tgl_FragColor = fragmentColor;  \n}  \n");
        this.o = true;
    }

    @Override // com.tencent.liteav.basic.e.g
    public boolean a() {
        if (!super.a()) {
            return false;
        }
        this.u = GLES20.glGetUniformLocation(this.f823a, "step");
        if (!this.r.c()) {
            e();
            return false;
        }
        this.s = GLES20.glGetUniformLocation(this.r.q(), "shift");
        this.t = GLES20.glGetUniformLocation(this.r.q(), "alpha");
        return true;
    }

    @Override // com.tencent.liteav.basic.e.g
    public void a(int i, int i2) {
        super.a(i, i2);
        g gVar = this.r;
        if (gVar != null) {
            gVar.a(i, i2);
        }
        if (i != 0) {
            float f = this.v;
            if (f != 0.0d) {
                a(this.u, new float[]{f / this.e, 0.0f});
            }
        }
    }

    @Override // com.tencent.liteav.basic.e.g
    public void e() {
        super.e();
        this.r.e();
    }

    @Override // com.tencent.liteav.basic.e.g
    public void a(boolean z) {
        this.r.a(z);
    }

    @Override // com.tencent.liteav.basic.e.g
    public int a(int i, int i2, int i3) {
        if (!this.g) {
            return -1;
        }
        GLES20.glBindFramebuffer(36160, this.m);
        a(i, this.h, this.i);
        g.a aVar = this.l;
        if (aVar instanceof g.a) {
            aVar.a(i3);
        }
        if (i2 != this.m) {
            return this.r.a(this.n, i2, i3);
        }
        return this.r.a(this.n);
    }

    @Override // com.tencent.liteav.basic.e.g
    public int b(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (!this.g) {
            return -1;
        }
        GLES20.glBindFramebuffer(36160, this.m);
        a(i, floatBuffer, floatBuffer2);
        g.a aVar = this.l;
        if (aVar instanceof g.a) {
            aVar.a(i);
        }
        this.r.b(this.n);
        return 1;
    }

    public void a(n.e eVar) {
        a(eVar.f1256b, eVar.f1255a, eVar.c);
    }

    private void a(float f, float f2, float f3) {
        this.v = f;
        int i = this.e;
        if (i != 0) {
            a(this.u, new float[]{f / i, 0.0f});
        }
        this.r.a(this.t, f3);
        this.r.a(this.s, f2);
    }
}
