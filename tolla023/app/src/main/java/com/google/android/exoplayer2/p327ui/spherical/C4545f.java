package com.google.android.exoplayer2.p327ui.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.video.AbstractC4702u;
import com.google.android.exoplayer2.video.p329a0.AbstractC4670a;
import com.google.android.exoplayer2.video.p329a0.C4672c;
import com.google.android.exoplayer2.video.p329a0.C4673d;
import com.google.android.exoplayer2.video.p329a0.C4676e;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2489l0;
import p063c.p120j.p121a.p122a.p167p2.C2501q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.spherical.f */
/* loaded from: classes.dex */
public final class C4545f implements AbstractC4702u, AbstractC4670a {

    /* renamed from: i */
    private int f17469i;

    /* renamed from: j */
    private SurfaceTexture f17470j;

    /* renamed from: m */
    private byte[] f17473m;

    /* renamed from: a */
    private final AtomicBoolean f17461a = new AtomicBoolean();

    /* renamed from: b */
    private final AtomicBoolean f17462b = new AtomicBoolean(true);

    /* renamed from: c */
    private final C4543e f17463c = new C4543e();

    /* renamed from: d */
    private final C4672c f17464d = new C4672c();

    /* renamed from: e */
    private final C2489l0<Long> f17465e = new C2489l0<>();

    /* renamed from: f */
    private final C2489l0<C4673d> f17466f = new C2489l0<>();

    /* renamed from: g */
    private final float[] f17467g = new float[16];

    /* renamed from: h */
    private final float[] f17468h = new float[16];

    /* renamed from: k */
    private volatile int f17471k = 0;

    /* renamed from: l */
    private int f17472l = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m12172g(SurfaceTexture surfaceTexture) {
        this.f17461a.set(true);
    }

    /* renamed from: i */
    private void m12170i(byte[] bArr, int i, long j) {
        byte[] bArr2 = this.f17473m;
        int i2 = this.f17472l;
        this.f17473m = bArr;
        if (i == -1) {
            i = this.f17471k;
        }
        this.f17472l = i;
        if (i2 != i || !Arrays.equals(bArr2, this.f17473m)) {
            C4673d c4673d = null;
            byte[] bArr3 = this.f17473m;
            if (bArr3 != null) {
                c4673d = C4676e.m11836a(bArr3, this.f17472l);
            }
            if (c4673d == null || !C4543e.m12181c(c4673d)) {
                c4673d = C4673d.m11840b(this.f17472l);
            }
            this.f17466f.m18510a(j, c4673d);
        }
    }

    @Override // com.google.android.exoplayer2.video.p329a0.AbstractC4670a
    /* renamed from: a */
    public void mo11854a(long j, float[] fArr) {
        this.f17464d.m11842e(j, fArr);
    }

    @Override // com.google.android.exoplayer2.video.p329a0.AbstractC4670a
    /* renamed from: b */
    public void mo11853b() {
        this.f17465e.m18508c();
        this.f17464d.m11843d();
        this.f17462b.set(true);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4702u
    /* renamed from: c */
    public void mo11732c(long j, long j2, C2545v0 c2545v0, MediaFormat mediaFormat) {
        this.f17465e.m18510a(j2, Long.valueOf(j));
        m12170i(c2545v0.f10706v, c2545v0.f10707w, j2);
    }

    /* renamed from: d */
    public void m12175d(float[] fArr, boolean z) {
        GLES20.glClear(16384);
        C2501q.m18357b();
        if (this.f17461a.compareAndSet(true, false)) {
            ((SurfaceTexture) C2469f.m18567e(this.f17470j)).updateTexImage();
            C2501q.m18357b();
            if (this.f17462b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f17467g, 0);
            }
            long timestamp = this.f17470j.getTimestamp();
            Long m18504g = this.f17465e.m18504g(timestamp);
            if (m18504g != null) {
                this.f17464d.m11844c(this.f17467g, m18504g.longValue());
            }
            C4673d m18501j = this.f17466f.m18501j(timestamp);
            if (m18501j != null) {
                this.f17463c.m12180d(m18501j);
            }
        }
        Matrix.multiplyMM(this.f17468h, 0, fArr, 0, this.f17467g, 0);
        this.f17463c.m12183a(this.f17469i, this.f17468h, z);
    }

    /* renamed from: e */
    public SurfaceTexture m12174e() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        C2501q.m18357b();
        this.f17463c.m12182b();
        C2501q.m18357b();
        this.f17469i = C2501q.m18352g();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f17469i);
        this.f17470j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.google.android.exoplayer2.ui.spherical.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                C4545f.this.m12172g(surfaceTexture2);
            }
        });
        return this.f17470j;
    }

    /* renamed from: h */
    public void m12171h(int i) {
        this.f17471k = i;
    }
}
