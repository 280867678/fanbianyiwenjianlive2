package e.j.a.a.u0.h;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e.j.a.a.w0.e;
import e.j.a.a.w0.e0;
import e.j.a.a.x0.k;
import e.j.a.a.x0.p.a;
import e.j.a.a.x0.p.c;
import e.j.a.a.x0.p.d;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: SceneRenderer.java */
/* loaded from: classes.dex */
public class f implements k, a {

    /* renamed from: i  reason: collision with root package name */
    public int f10663i;
    public SurfaceTexture j;
    @Nullable
    public byte[] m;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f10655a = new AtomicBoolean();

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f10656b = new AtomicBoolean(true);

    /* renamed from: c  reason: collision with root package name */
    public final e f10657c = new e();

    /* renamed from: d  reason: collision with root package name */
    public final c f10658d = new c();

    /* renamed from: e  reason: collision with root package name */
    public final e0<Long> f10659e = new e0<>();

    /* renamed from: f  reason: collision with root package name */
    public final e0<d> f10660f = new e0<>();

    /* renamed from: g  reason: collision with root package name */
    public final float[] f10661g = new float[16];

    /* renamed from: h  reason: collision with root package name */
    public final float[] f10662h = new float[16];
    public volatile int k = 0;
    public int l = -1;

    public void a(int i2) {
        this.k = i2;
    }

    public SurfaceTexture b() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        d.a();
        this.f10657c.a();
        d.a();
        this.f10663i = d.b();
        this.j = new SurfaceTexture(this.f10663i);
        this.j.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: e.j.a.a.u0.h.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                f.this.a(surfaceTexture);
            }
        });
        return this.j;
    }

    public /* synthetic */ void a(SurfaceTexture surfaceTexture) {
        this.f10655a.set(true);
    }

    public void a(float[] fArr, int i2) {
        GLES20.glClear(16384);
        d.a();
        if (this.f10655a.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = this.j;
            e.a(surfaceTexture);
            surfaceTexture.updateTexImage();
            d.a();
            if (this.f10656b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f10661g, 0);
            }
            long timestamp = this.j.getTimestamp();
            Long b2 = this.f10659e.b(timestamp);
            if (b2 != null) {
                this.f10658d.a(this.f10661g, b2.longValue());
            }
            d c2 = this.f10660f.c(timestamp);
            if (c2 != null) {
                this.f10657c.a(c2);
            }
        }
        Matrix.multiplyMM(this.f10662h, 0, fArr, 0, this.f10661g, 0);
        this.f10657c.a(this.f10663i, this.f10662h, i2);
    }

    @Override // e.j.a.a.x0.k
    public void a(long j, long j2, Format format) {
        this.f10659e.a(j2, (long) Long.valueOf(j));
        a(format.s, format.r, j2);
    }

    @Override // e.j.a.a.x0.p.a
    public void a(long j, float[] fArr) {
        this.f10658d.a(j, fArr);
    }

    @Override // e.j.a.a.x0.p.a
    public void a() {
        this.f10659e.a();
        this.f10658d.a();
        this.f10656b.set(true);
    }

    public final void a(@Nullable byte[] bArr, int i2, long j) {
        byte[] bArr2 = this.m;
        int i3 = this.l;
        this.m = bArr;
        if (i2 == -1) {
            i2 = this.k;
        }
        this.l = i2;
        if (i3 != this.l || !Arrays.equals(bArr2, this.m)) {
            d dVar = null;
            byte[] bArr3 = this.m;
            if (bArr3 != null) {
                dVar = e.j.a.a.x0.p.e.a(bArr3, this.l);
            }
            if (dVar == null || !e.b(dVar)) {
                dVar = d.a(this.l);
            }
            this.f10660f.a(j, (long) dVar);
        }
    }
}
