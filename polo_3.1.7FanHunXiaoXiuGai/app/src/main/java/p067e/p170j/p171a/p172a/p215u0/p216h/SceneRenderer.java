package p067e.p170j.p171a.p172a.p215u0.p216h;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.TimedValueQueue;
import p067e.p170j.p171a.p172a.p220x0.VideoFrameMetadataListener;
import p067e.p170j.p171a.p172a.p220x0.p221p.CameraMotionListener;
import p067e.p170j.p171a.p172a.p220x0.p221p.FrameRotationQueue;
import p067e.p170j.p171a.p172a.p220x0.p221p.Projection;
import p067e.p170j.p171a.p172a.p220x0.p221p.ProjectionDecoder;

/* renamed from: e.j.a.a.u0.h.f */
/* loaded from: classes.dex */
public class SceneRenderer implements VideoFrameMetadataListener, CameraMotionListener {

    /* renamed from: i */
    public int f16189i;

    /* renamed from: j */
    public SurfaceTexture f16190j;
    @Nullable

    /* renamed from: m */
    public byte[] f16193m;

    /* renamed from: a */
    public final AtomicBoolean f16181a = new AtomicBoolean();

    /* renamed from: b */
    public final AtomicBoolean f16182b = new AtomicBoolean(true);

    /* renamed from: c */
    public final ProjectionRenderer f16183c = new ProjectionRenderer();

    /* renamed from: d */
    public final FrameRotationQueue f16184d = new FrameRotationQueue();

    /* renamed from: e */
    public final TimedValueQueue<Long> f16185e = new TimedValueQueue<>();

    /* renamed from: f */
    public final TimedValueQueue<Projection> f16186f = new TimedValueQueue<>();

    /* renamed from: g */
    public final float[] f16187g = new float[16];

    /* renamed from: h */
    public final float[] f16188h = new float[16];

    /* renamed from: k */
    public volatile int f16191k = 0;

    /* renamed from: l */
    public int f16192l = -1;

    /* renamed from: a */
    public void m6596a(int i) {
        this.f16191k = i;
    }

    /* renamed from: b */
    public SurfaceTexture m6592b() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        GlUtil.m6608a();
        this.f16183c.m6604a();
        GlUtil.m6608a();
        this.f16189i = GlUtil.m6605b();
        this.f16190j = new SurfaceTexture(this.f16189i);
        this.f16190j.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: e.j.a.a.u0.h.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                SceneRenderer.this.m6595a(surfaceTexture);
            }
        });
        return this.f16190j;
    }

    /* renamed from: a */
    public /* synthetic */ void m6595a(SurfaceTexture surfaceTexture) {
        this.f16181a.set(true);
    }

    /* renamed from: a */
    public void m6593a(float[] fArr, int i) {
        GLES20.glClear(16384);
        GlUtil.m6608a();
        if (this.f16181a.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = this.f16190j;
            Assertions.m6345a(surfaceTexture);
            surfaceTexture.updateTexImage();
            GlUtil.m6608a();
            if (this.f16182b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f16187g, 0);
            }
            long timestamp = this.f16190j.getTimestamp();
            Long b = this.f16185e.m6333b(timestamp);
            if (b != null) {
                this.f16184d.m5969a(this.f16187g, b.longValue());
            }
            Projection c = this.f16186f.m6331c(timestamp);
            if (c != null) {
                this.f16183c.m6602a(c);
            }
        }
        Matrix.multiplyMM(this.f16188h, 0, fArr, 0, this.f16187g, 0);
        this.f16183c.m6603a(this.f16189i, this.f16188h, i);
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoFrameMetadataListener
    /* renamed from: a */
    public void mo6015a(long j, long j2, Format format) {
        this.f16185e.m6336a(j2, (long) Long.valueOf(j));
        m6594a(format.f3261s, format.f3260r, j2);
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.p221p.CameraMotionListener
    /* renamed from: a */
    public void mo5980a(long j, float[] fArr) {
        this.f16184d.m5970a(j, fArr);
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.p221p.CameraMotionListener
    /* renamed from: a */
    public void mo5981a() {
        this.f16185e.m6339a();
        this.f16184d.m5971a();
        this.f16182b.set(true);
    }

    /* renamed from: a */
    public final void m6594a(@Nullable byte[] bArr, int i, long j) {
        byte[] bArr2 = this.f16193m;
        int i2 = this.f16192l;
        this.f16193m = bArr;
        if (i == -1) {
            i = this.f16191k;
        }
        this.f16192l = i;
        if (i2 != this.f16192l || !Arrays.equals(bArr2, this.f16193m)) {
            Projection dVar = null;
            byte[] bArr3 = this.f16193m;
            if (bArr3 != null) {
                dVar = ProjectionDecoder.m5959a(bArr3, this.f16192l);
            }
            if (dVar == null || !ProjectionRenderer.m6601b(dVar)) {
                dVar = Projection.m5965a(this.f16192l);
            }
            this.f16186f.m6336a(j, (long) dVar);
        }
    }
}
