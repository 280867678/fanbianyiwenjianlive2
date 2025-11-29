package com.google.android.exoplayer2.p322ui.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.video.AbstractC4629u;
import com.google.android.exoplayer2.video.p324a0.AbstractC4597a;
import com.google.android.exoplayer2.video.p324a0.C4599c;
import com.google.android.exoplayer2.video.p324a0.C4600d;
import com.google.android.exoplayer2.video.p324a0.C4603e;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2465l0;
import p063c.p118i.p119a.p120a.p165p2.C2477q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.spherical.f */
/* loaded from: classes.dex */
public final class C4472f implements AbstractC4629u, AbstractC4597a {

    /* renamed from: i */
    private int f17296i;

    /* renamed from: j */
    private SurfaceTexture f17297j;

    /* renamed from: m */
    private byte[] f17300m;

    /* renamed from: a */
    private final AtomicBoolean f17288a = new AtomicBoolean();

    /* renamed from: b */
    private final AtomicBoolean f17289b = new AtomicBoolean(true);

    /* renamed from: c */
    private final C4470e f17290c = new C4470e();

    /* renamed from: d */
    private final C4599c f17291d = new C4599c();

    /* renamed from: e */
    private final C2465l0<Long> f17292e = new C2465l0<>();

    /* renamed from: f */
    private final C2465l0<C4600d> f17293f = new C2465l0<>();

    /* renamed from: g */
    private final float[] f17294g = new float[16];

    /* renamed from: h */
    private final float[] f17295h = new float[16];

    /* renamed from: k */
    private volatile int f17298k = 0;

    /* renamed from: l */
    private int f17299l = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m11262g(SurfaceTexture surfaceTexture) {
        this.f17288a.set(true);
    }

    /* renamed from: i */
    private void m11260i(byte[] bArr, int i, long j) {
        byte[] bArr2 = this.f17300m;
        int i2 = this.f17299l;
        this.f17300m = bArr;
        if (i == -1) {
            i = this.f17298k;
        }
        this.f17299l = i;
        if (i2 != i || !Arrays.equals(bArr2, this.f17300m)) {
            C4600d c4600d = null;
            byte[] bArr3 = this.f17300m;
            if (bArr3 != null) {
                c4600d = C4603e.m10926a(bArr3, this.f17299l);
            }
            if (c4600d == null || !C4470e.m11271c(c4600d)) {
                c4600d = C4600d.m10930b(this.f17299l);
            }
            this.f17293f.m17503a(j, c4600d);
        }
    }

    @Override // com.google.android.exoplayer2.video.p324a0.AbstractC4597a
    /* renamed from: a */
    public void mo10944a(long j, float[] fArr) {
        this.f17291d.m10932e(j, fArr);
    }

    @Override // com.google.android.exoplayer2.video.p324a0.AbstractC4597a
    /* renamed from: b */
    public void mo10943b() {
        this.f17292e.m17501c();
        this.f17291d.m10933d();
        this.f17289b.set(true);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4629u
    /* renamed from: c */
    public void mo10822c(long j, long j2, C2521v0 c2521v0, MediaFormat mediaFormat) {
        this.f17292e.m17503a(j2, Long.valueOf(j));
        m11260i(c2521v0.f10678v, c2521v0.f10679w, j2);
    }

    /* renamed from: d */
    public void m11265d(float[] fArr, boolean z) {
        GLES20.glClear(16384);
        C2477q.m17350b();
        if (this.f17288a.compareAndSet(true, false)) {
            ((SurfaceTexture) C2445f.m17560e(this.f17297j)).updateTexImage();
            C2477q.m17350b();
            if (this.f17289b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f17294g, 0);
            }
            long timestamp = this.f17297j.getTimestamp();
            Long m17497g = this.f17292e.m17497g(timestamp);
            if (m17497g != null) {
                this.f17291d.m10934c(this.f17294g, m17497g.longValue());
            }
            C4600d m17494j = this.f17293f.m17494j(timestamp);
            if (m17494j != null) {
                this.f17290c.m11270d(m17494j);
            }
        }
        Matrix.multiplyMM(this.f17295h, 0, fArr, 0, this.f17294g, 0);
        this.f17290c.m11273a(this.f17296i, this.f17295h, z);
    }

    /* renamed from: e */
    public SurfaceTexture m11264e() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        C2477q.m17350b();
        this.f17290c.m11272b();
        C2477q.m17350b();
        this.f17296i = C2477q.m17345g();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f17296i);
        this.f17297j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.google.android.exoplayer2.ui.spherical.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                C4472f.this.m11262g(surfaceTexture2);
            }
        });
        return this.f17297j;
    }

    /* renamed from: h */
    public void m11261h(int i) {
        this.f17298k = i;
    }
}
