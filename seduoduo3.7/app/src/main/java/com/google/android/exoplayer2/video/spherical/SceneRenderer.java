package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.TimedValueQueue;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import com.google.android.exoplayer2.video.spherical.SceneRenderer;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class SceneRenderer implements VideoFrameMetadataListener, CameraMotionListener {

    /* renamed from: i */
    public int f19822i;

    /* renamed from: j */
    public SurfaceTexture f19823j;
    @Nullable

    /* renamed from: m */
    public byte[] f19826m;

    /* renamed from: a */
    public final AtomicBoolean f19814a = new AtomicBoolean();

    /* renamed from: b */
    public final AtomicBoolean f19815b = new AtomicBoolean(true);

    /* renamed from: c */
    public final ProjectionRenderer f19816c = new ProjectionRenderer();

    /* renamed from: d */
    public final FrameRotationQueue f19817d = new FrameRotationQueue();

    /* renamed from: e */
    public final TimedValueQueue<Long> f19818e = new TimedValueQueue<>();

    /* renamed from: f */
    public final TimedValueQueue<Projection> f19819f = new TimedValueQueue<>();

    /* renamed from: g */
    public final float[] f19820g = new float[16];

    /* renamed from: h */
    public final float[] f19821h = new float[16];

    /* renamed from: k */
    public volatile int f19824k = 0;

    /* renamed from: l */
    public int f19825l = -1;

    /* renamed from: a */
    public void m25029a(int i) {
        this.f19824k = i;
    }

    /* renamed from: b */
    public SurfaceTexture m25023b() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        GlUtil.m25630a();
        this.f19816c.m25038a();
        GlUtil.m25630a();
        this.f19822i = GlUtil.m25622b();
        this.f19823j = new SurfaceTexture(this.f19822i);
        this.f19823j.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: c.b.a.a.q.a.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                SceneRenderer.this.m25026a(surfaceTexture);
            }
        });
        return this.f19823j;
    }

    /* renamed from: a */
    public /* synthetic */ void m25026a(SurfaceTexture surfaceTexture) {
        this.f19814a.set(true);
    }

    /* renamed from: a */
    public void m25024a(float[] fArr, boolean z) {
        GLES20.glClear(SKWinNTUtils.MEM_DECOMMIT);
        GlUtil.m25630a();
        if (this.f19814a.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = this.f19823j;
            Assertions.m25717a(surfaceTexture);
            surfaceTexture.updateTexImage();
            GlUtil.m25630a();
            if (this.f19815b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f19820g, 0);
            }
            long timestamp = this.f19823j.getTimestamp();
            Long b = this.f19818e.m25389b(timestamp);
            if (b != null) {
                this.f19817d.m25058a(this.f19820g, b.longValue());
            }
            Projection c = this.f19819f.m25386c(timestamp);
            if (c != null) {
                this.f19816c.m25035b(c);
            }
        }
        Matrix.multiplyMM(this.f19821h, 0, fArr, 0, this.f19820g, 0);
        this.f19816c.m25037a(this.f19822i, this.f19821h, z);
    }

    @Override // com.google.android.exoplayer2.video.VideoFrameMetadataListener
    /* renamed from: a */
    public void mo25028a(long j, long j2, Format format, @Nullable MediaFormat mediaFormat) {
        this.f19818e.m25392a(j2, (long) Long.valueOf(j));
        m25025a(format.f13942v, format.f13943w, j2);
    }

    @Override // com.google.android.exoplayer2.video.spherical.CameraMotionListener
    /* renamed from: a */
    public void mo25027a(long j, float[] fArr) {
        this.f19817d.m25059a(j, fArr);
    }

    @Override // com.google.android.exoplayer2.video.spherical.CameraMotionListener
    /* renamed from: a */
    public void mo25030a() {
        this.f19818e.m25395a();
        this.f19817d.m25060a();
        this.f19815b.set(true);
    }

    /* renamed from: a */
    public final void m25025a(@Nullable byte[] bArr, int i, long j) {
        byte[] bArr2 = this.f19826m;
        int i2 = this.f19825l;
        this.f19826m = bArr;
        if (i == -1) {
            i = this.f19824k;
        }
        this.f19825l = i;
        if (i2 != this.f19825l || !Arrays.equals(bArr2, this.f19826m)) {
            Projection projection = null;
            byte[] bArr3 = this.f19826m;
            if (bArr3 != null) {
                projection = ProjectionDecoder.m25043a(bArr3, this.f19825l);
            }
            if (projection == null || !ProjectionRenderer.m25036a(projection)) {
                projection = Projection.m25049a(this.f19825l);
            }
            this.f19819f.m25392a(j, (long) projection);
        }
    }
}
