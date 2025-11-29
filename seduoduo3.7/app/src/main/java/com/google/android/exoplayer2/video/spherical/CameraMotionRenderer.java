package com.google.android.exoplayer2.video.spherical;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import p013c.p017b.p018a.p019a.RendererCapabilities;

/* loaded from: classes.dex */
public final class CameraMotionRenderer extends BaseRenderer {

    /* renamed from: m */
    public final DecoderInputBuffer f19769m = new DecoderInputBuffer(1);

    /* renamed from: n */
    public final ParsableByteArray f19770n = new ParsableByteArray();

    /* renamed from: o */
    public long f19771o;
    @Nullable

    /* renamed from: p */
    public CameraMotionListener f19772p;

    /* renamed from: q */
    public long f19773q;

    public CameraMotionRenderer() {
        super(6);
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public int mo25067a(Format format) {
        if ("application/x-camera-motion".equals(format.f13932l)) {
            return RendererCapabilities.m36055a(4);
        }
        return RendererCapabilities.m36055a(0);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public boolean mo25064b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public boolean mo25063c() {
        return mo30248f();
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: t */
    public void mo25062t() {
        m25061x();
    }

    /* renamed from: x */
    public final void m25061x() {
        CameraMotionListener cameraMotionListener = this.f19772p;
        if (cameraMotionListener != null) {
            cameraMotionListener.mo25030a();
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    /* renamed from: a */
    public void mo25070a(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 7) {
            this.f19772p = (CameraMotionListener) obj;
        } else {
            super.mo25070a(i, obj);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25065a(Format[] formatArr, long j, long j2) {
        this.f19771o = j2;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25068a(long j, boolean z) {
        this.f19773q = Long.MIN_VALUE;
        m25061x();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo25069a(long j, long j2) {
        while (!mo30248f() && this.f19773q < 100000 + j) {
            this.f19769m.mo26949c();
            if (m30785a(m30780p(), this.f19769m, 0) == -4 && !this.f19769m.m29593f()) {
                DecoderInputBuffer decoderInputBuffer = this.f19769m;
                this.f19773q = decoderInputBuffer.f14853e;
                if (this.f19772p != null && !decoderInputBuffer.m29595e()) {
                    this.f19769m.m29581h();
                    ByteBuffer byteBuffer = this.f19769m.f14851c;
                    Util.m25335a(byteBuffer);
                    float[] a = m25066a(byteBuffer);
                    if (a != null) {
                        CameraMotionListener cameraMotionListener = this.f19772p;
                        Util.m25335a(cameraMotionListener);
                        cameraMotionListener.mo25027a(this.f19773q - this.f19771o, a);
                    }
                }
            } else {
                return;
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public final float[] m25066a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f19770n.m25510a(byteBuffer.array(), byteBuffer.limit());
        this.f19770n.m25499f(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.f19770n.m25491m());
        }
        return fArr;
    }
}
