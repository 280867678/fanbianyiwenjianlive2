package com.tencent.liteav.p380k;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.p380k.C12802n;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.k.d */
/* loaded from: classes4.dex */
public class C12790d extends C12431g {

    /* renamed from: s */
    private int f44478s = -1;

    /* renamed from: t */
    private int f44479t = -1;

    /* renamed from: u */
    private int f44480u = -1;

    /* renamed from: v */
    private float f44481v = 0.0f;

    /* renamed from: r */
    private C12431g f44477r = new C12431g("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "precision lowp float;  \nvarying vec2 textureCoordinate;  \n\tuniform sampler2D inputImageTexture;  \n\tuniform float shift;  \n\tuniform float alpha;  \n\tvoid main() { vec4 colorShift = texture2D(inputImageTexture, textureCoordinate + vec2(shift, 0.0));  \n\tvec4 color = texture2D(inputImageTexture, textureCoordinate + vec2(shift * 0.1, 0.0));  \n\tgl_FragColor = vec4(mix(colorShift.rgb, color.rgb, alpha), color.a);  \n}  \n");

    public C12790d() {
        super("attribute vec4 position;  \nattribute vec4 inputTextureCoordinate;\nuniform vec2 step;  \nvarying vec2 textureCoordinate;  \nvarying vec2 oneBackCoord;  \nvarying vec2 twoBackCoord;  \nvarying vec2 threeBackCoord;  \nvarying vec2 fourBackCoord;  \nvarying vec2 oneForwardCoord;  \nvarying vec2 twoForwardCoord;  \nvarying vec2 threeForwardCoord;  \nvarying vec2 fourForwardCoord;  \nvoid main() {  \n\tgl_Position = position;  \n\tvec2 coord = inputTextureCoordinate.xy;  \n\ttextureCoordinate = coord;  \n\toneBackCoord = coord.xy - step;  \n\ttwoBackCoord = coord.xy - 2.0 * step;  \n\tthreeBackCoord = coord.xy - 3.0 * step;  \n\tfourBackCoord = coord.xy - 4.0 * step;  \n\toneForwardCoord = coord.xy + step;  \n\ttwoForwardCoord = coord.xy + 2.0 * step;  \n\tthreeForwardCoord = coord.xy + 3.0 * step;  \n\tfourForwardCoord = coord.xy + 4.0 * step;  \n}  \n", "precision mediump float;  \nuniform sampler2D inputImageTexture;  \nvarying vec2 textureCoordinate;  \nvarying vec2 oneBackCoord;  \nvarying vec2 twoBackCoord;  \nvarying vec2 threeBackCoord;  \nvarying vec2 fourBackCoord;  \nvarying vec2 oneForwardCoord;  \nvarying vec2 twoForwardCoord;  \nvarying vec2 threeForwardCoord;  \nvarying vec2 fourForwardCoord;  \nvoid main() {   \n\tlowp vec4 fragmentColor = texture2D(inputImageTexture, textureCoordinate) * 0.18;  \n\tfragmentColor += texture2D(inputImageTexture, oneBackCoord) * 0.15;  \n\tfragmentColor += texture2D(inputImageTexture, twoBackCoord) * 0.12;  \n\tfragmentColor += texture2D(inputImageTexture, threeBackCoord) * 0.09;  \n\tfragmentColor += texture2D(inputImageTexture, fourBackCoord) * 0.05;  \n\tfragmentColor += texture2D(inputImageTexture, oneForwardCoord) * 0.15;  \n\tfragmentColor += texture2D(inputImageTexture, twoForwardCoord) * 0.12;  \n\tfragmentColor += texture2D(inputImageTexture, threeForwardCoord) * 0.09;  \n\tfragmentColor += texture2D(inputImageTexture, fourForwardCoord) * 0.05;  \n\tgl_FragColor = fragmentColor;  \n}  \n");
        this.f42614o = true;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        if (!super.mo28323a()) {
            return false;
        }
        this.f44480u = GLES20.glGetUniformLocation(this.f42600a, "step");
        if (!this.f44477r.mo29655c()) {
            mo28353e();
            return false;
        }
        this.f44478s = GLES20.glGetUniformLocation(this.f44477r.m30013q(), "shift");
        this.f44479t = GLES20.glGetUniformLocation(this.f44477r.m30013q(), "alpha");
        return true;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        super.mo28335a(i, i2);
        C12431g gVar = this.f44477r;
        if (gVar != null) {
            gVar.mo28335a(i, i2);
        }
        if (i != 0) {
            float f = this.f44481v;
            if (f != 0.0d) {
                m30032a(this.f44480u, new float[]{f / this.f42604e, 0.0f});
            }
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: e */
    public void mo28353e() {
        super.mo28353e();
        this.f44477r.mo28353e();
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28355a(boolean z) {
        this.f44477r.mo28355a(z);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public int mo28357a(int i, int i2, int i3) {
        if (!this.f42606g) {
            return -1;
        }
        GLES20.glBindFramebuffer(36160, this.f42612m);
        mo28326a(i, this.f42607h, this.f42608i);
        if (this.f42611l instanceof C12431g.AbstractC12439a) {
            this.f42611l.mo27460a(i3);
        }
        if (i2 != this.f42612m) {
            return this.f44477r.mo28357a(this.f42613n, i2, i3);
        }
        return this.f44477r.mo29296a(this.f42613n);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: b */
    public int mo28354b(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (!this.f42606g) {
            return -1;
        }
        GLES20.glBindFramebuffer(36160, this.f42612m);
        mo28326a(i, floatBuffer, floatBuffer2);
        if (this.f42611l instanceof C12431g.AbstractC12439a) {
            this.f42611l.mo27460a(i);
        }
        this.f44477r.m30027b(this.f42613n);
        return 1;
    }

    /* renamed from: a */
    public void m28356a(C12802n.C12809e eVar) {
        m28358a(eVar.f44593b, eVar.f44592a, eVar.f44594c);
    }

    /* renamed from: a */
    private void m28358a(float f, float f2, float f3) {
        this.f44481v = f;
        if (this.f42604e != 0) {
            m30032a(this.f44480u, new float[]{f / this.f42604e, 0.0f});
        }
        this.f44477r.m30037a(this.f44479t, f3);
        this.f44477r.m30037a(this.f44478s, f2);
    }
}
