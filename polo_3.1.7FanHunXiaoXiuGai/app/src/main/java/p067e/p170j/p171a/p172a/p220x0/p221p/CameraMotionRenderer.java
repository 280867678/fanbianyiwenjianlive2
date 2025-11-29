package p067e.p170j.p171a.p172a.p220x0.p221p;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import java.nio.ByteBuffer;
import p067e.p170j.p171a.p172a.BaseRenderer;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.x0.p.b */
/* loaded from: classes.dex */
public class CameraMotionRenderer extends BaseRenderer {

    /* renamed from: k */
    public final FormatHolder f16576k = new FormatHolder();

    /* renamed from: l */
    public final DecoderInputBuffer f16577l = new DecoderInputBuffer(1);

    /* renamed from: m */
    public final ParsableByteArray f16578m = new ParsableByteArray();

    /* renamed from: n */
    public long f16579n;
    @Nullable

    /* renamed from: o */
    public CameraMotionListener f16580o;

    /* renamed from: p */
    public long f16581p;

    public CameraMotionRenderer() {
        super(5);
    }

    @Override // p067e.p170j.p171a.p172a.RendererCapabilities
    /* renamed from: a */
    public int mo5976a(Format format) {
        return "application/x-camera-motion".equals(format.f3250h) ? 4 : 0;
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: q */
    public void mo5973q() {
        m5972t();
    }

    /* renamed from: t */
    public final void m5972t() {
        this.f16581p = 0L;
        CameraMotionListener aVar = this.f16580o;
        if (aVar != null) {
            aVar.mo5981a();
        }
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer, p067e.p170j.p171a.p172a.PlayerMessage.AbstractC4668b
    /* renamed from: a */
    public void mo5939a(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 7) {
            this.f16580o = (CameraMotionListener) obj;
        } else {
            super.mo5939a(i, obj);
        }
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo5974a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.f16579n = j;
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo5977a(long j, boolean z) throws ExoPlaybackException {
        m5972t();
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public void mo5978a(long j, long j2) throws ExoPlaybackException {
        float[] a;
        while (!mo8818e() && this.f16581p < 100000 + j) {
            this.f16577l.mo6962b();
            if (m8822a(this.f16576k, this.f16577l, false) == -4 && !this.f16577l.m8521d()) {
                this.f16577l.m8510f();
                DecoderInputBuffer eVar = this.f16577l;
                this.f16581p = eVar.f13669e;
                if (!(this.f16580o == null || (a = m5975a(eVar.f13668d)) == null)) {
                    CameraMotionListener aVar = this.f16580o;
                    C4643i0.m6265a(aVar);
                    aVar.mo5980a(this.f16581p - this.f16579n, a);
                }
            } else {
                return;
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public boolean mo5979a() {
        return mo8818e();
    }

    @Nullable
    /* renamed from: a */
    public final float[] m5975a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f16578m.m6124a(byteBuffer.array(), byteBuffer.limit());
        this.f16578m.m6115e(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.f16578m.m6107l());
        }
        return fArr;
    }
}
