package com.google.android.exoplayer2.p323ui.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.video.AbstractC4607u;
import com.google.android.exoplayer2.video.p325a0.AbstractC4575a;
import com.google.android.exoplayer2.video.p325a0.C4577c;
import com.google.android.exoplayer2.video.p325a0.C4578d;
import com.google.android.exoplayer2.video.p325a0.C4581e;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2447l0;
import p063c.p118i.p119a.p120a.p165p2.C2459q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.spherical.f */
/* loaded from: classes.dex */
public final class C4450f implements AbstractC4607u, AbstractC4575a {

    /* renamed from: i */
    private int f17283i;

    /* renamed from: j */
    private SurfaceTexture f17284j;

    /* renamed from: m */
    private byte[] f17287m;

    /* renamed from: a */
    private final AtomicBoolean f17275a = new AtomicBoolean();

    /* renamed from: b */
    private final AtomicBoolean f17276b = new AtomicBoolean(true);

    /* renamed from: c */
    private final C4448e f17277c = new C4448e();

    /* renamed from: d */
    private final C4577c f17278d = new C4577c();

    /* renamed from: e */
    private final C2447l0<Long> f17279e = new C2447l0<>();

    /* renamed from: f */
    private final C2447l0<C4578d> f17280f = new C2447l0<>();

    /* renamed from: g */
    private final float[] f17281g = new float[16];

    /* renamed from: h */
    private final float[] f17282h = new float[16];

    /* renamed from: k */
    private volatile int f17285k = 0;

    /* renamed from: l */
    private int f17286l = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void mo15692g(SurfaceTexture surfaceTexture) {
        this.f17275a.set(true);
    }

    /* renamed from: i */
    private void m19407i(byte[] bArr, int i, long j) {
        byte[] bArr2 = this.f17287m;
        int i2 = this.f17286l;
        this.f17287m = bArr;
        if (i == -1) {
            i = this.f17285k;
        }
        this.f17286l = i;
        if (i2 != i || !Arrays.equals(bArr2, this.f17287m)) {
            C4578d c4578d = null;
            byte[] bArr3 = this.f17287m;
            if (bArr3 != null) {
                c4578d = C4581e.m19856a(bArr3, this.f17286l);
            }
            if (c4578d == null || !C4448e.m19398c(c4578d)) {
                c4578d = C4578d.m19852b(this.f17286l);
            }
            this.f17280f.mo8945a(j, c4578d);
        }
    }

    @Override // com.google.android.exoplayer2.video.p325a0.AbstractC4575a
    /* renamed from: a */
    public void mo15687a(long j, float[] fArr) {
        this.f17278d.mo15894e(j, fArr);
    }

    @Override // com.google.android.exoplayer2.video.p325a0.AbstractC4575a
    /* renamed from: b */
    public void mo15688b() {
        this.f17279e.mo8946c();
        this.f17278d.mo15893d();
        this.f17276b.set(true);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4607u
    /* renamed from: c */
    public void mo15689c(long j, long j2, C2503v0 c2503v0, MediaFormat mediaFormat) {
        this.f17279e.mo8945a(j2, Long.valueOf(j));
        m19407i(c2503v0.f10672v, c2503v0.f10673w, j2);
    }

    /* renamed from: d */
    public void mo15690d(float[] fArr, boolean z) {
        GLES20.glClear(16384);
        C2459q.m11999b();
        if (this.f17275a.compareAndSet(true, false)) {
            ((SurfaceTexture) C2427f.m11766e(this.f17284j)).updateTexImage();
            C2459q.m11999b();
            if (this.f17276b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f17281g, 0);
            }
            long timestamp = this.f17284j.getTimestamp();
            Long mo8947g = this.f17279e.mo8947g(timestamp);
            if (mo8947g != null) {
                this.f17278d.mo15892c(this.f17281g, mo8947g.longValue());
            }
            C4578d mo8949j = this.f17280f.mo8949j(timestamp);
            if (mo8949j != null) {
                this.f17277c.mo15686d(mo8949j);
            }
        }
        Matrix.multiplyMM(this.f17282h, 0, fArr, 0, this.f17281g, 0);
        this.f17277c.mo15684a(this.f17283i, this.f17282h, z);
    }

    /* renamed from: e */
    public SurfaceTexture mo15691e() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        C2459q.m11999b();
        this.f17277c.mo15685b();
        C2459q.m11999b();
        this.f17283i = C2459q.m12004g();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f17283i);
        this.f17284j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.google.android.exoplayer2.ui.spherical.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                C4450f.this.mo15692g(surfaceTexture2);
            }
        });
        return this.f17284j;
    }

    /* renamed from: h */
    public void mo15693h(int i) {
        this.f17285k = i;
    }
}
