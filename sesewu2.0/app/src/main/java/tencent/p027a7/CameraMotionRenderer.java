package tencent.p027a7;

import java.nio.ByteBuffer;
import tencent.p679v4.BaseRenderer;
import tencent.p679v4.Format;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;
import tencent.p803z4.DecoderInputBuffer;

/* renamed from: tencent.a7.e */
/* loaded from: classes.dex */
public final class CameraMotionRenderer extends BaseRenderer {

    /* renamed from: l */
    public final DecoderInputBuffer f5356l = new DecoderInputBuffer(1);

    /* renamed from: m */
    public final ParsableByteArray f5357m = new ParsableByteArray();

    /* renamed from: n */
    public long f5358n;

    /* renamed from: o */
    public CameraMotionListener f5359o;

    /* renamed from: p */
    public long f5360p;

    public CameraMotionRenderer() {
        super(6);
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: B */
    public void mo176B() {
        CameraMotionListener dVar = this.f5359o;
        if (dVar != null) {
            dVar.mo2585c();
        }
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: D */
    public void mo174D(long j, boolean z) {
        this.f5360p = Long.MIN_VALUE;
        CameraMotionListener dVar = this.f5359o;
        if (dVar != null) {
            dVar.mo2585c();
        }
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: H */
    public void mo2803H(Format[] y0VarArr, long j, long j2) {
        this.f5358n = j2;
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: a */
    public boolean mo1457a() {
        return mo2744i();
    }

    @Override // tencent.p679v4.RendererCapabilities
    /* renamed from: c */
    public int mo2716c(Format y0Var) {
        return "application/x-camera-motion".equals(y0Var.f22205l) ? 4 : 0;
    }

    @Override // tencent.p679v4.Renderer, tencent.p679v4.RendererCapabilities
    /* renamed from: f */
    public String mo143f() {
        return "CameraMotionRenderer";
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: g */
    public boolean mo141g() {
        return true;
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: l */
    public void mo2742l(long j, long j2) {
        float[] fArr;
        while (!mo2744i() && this.f5360p < 100000 + j) {
            this.f5356l.mo375n();
            if (m2802I(m2804A(), this.f5356l, 0) == -4 && !this.f5356l.m377l()) {
                DecoderInputBuffer fVar = this.f5356l;
                this.f5360p = fVar.f26957e;
                if (this.f5359o != null && !fVar.m378k()) {
                    this.f5356l.m372q();
                    ByteBuffer byteBuffer = this.f5356l.f26955c;
                    int i = C6958m0.f26345a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        this.f5357m.m734C(byteBuffer.array(), byteBuffer.limit());
                        this.f5357m.m732E(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i2 = 0; i2 < 3; i2++) {
                            fArr2[i2] = Float.intBitsToFloat(this.f5357m.m723h());
                        }
                        fArr = fArr2;
                    }
                    if (fArr != null) {
                        this.f5359o.mo2586b(this.f5360p - this.f5358n, fArr);
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // tencent.p679v4.BaseRenderer, tencent.p679v4.PlayerMessage.AbstractC5758b
    /* renamed from: m */
    public void mo135m(int i, Object obj) {
        if (i == 7) {
            this.f5359o = (CameraMotionListener) obj;
        }
    }
}
