package tencent.p027a7;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.text.TextUtils;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import tencent.p027a7.Projection;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimedValueQueue;
import tencent.p805z6.VideoFrameMetadataListener;

/* renamed from: tencent.a7.j */
/* loaded from: classes.dex */
public final class SceneRenderer implements VideoFrameMetadataListener, CameraMotionListener {

    /* renamed from: i */
    public int f5409i;

    /* renamed from: j */
    public SurfaceTexture f5410j;

    /* renamed from: m */
    public byte[] f5413m;

    /* renamed from: a */
    public final AtomicBoolean f5401a = new AtomicBoolean();

    /* renamed from: b */
    public final AtomicBoolean f5402b = new AtomicBoolean(true);

    /* renamed from: c */
    public final ProjectionRenderer f5403c = new ProjectionRenderer();

    /* renamed from: d */
    public final FrameRotationQueue f5404d = new FrameRotationQueue();

    /* renamed from: e */
    public final TimedValueQueue<Long> f5405e = new TimedValueQueue<>();

    /* renamed from: f */
    public final TimedValueQueue<Projection> f5406f = new TimedValueQueue<>();

    /* renamed from: g */
    public final float[] f5407g = new float[16];

    /* renamed from: h */
    public final float[] f5408h = new float[16];

    /* renamed from: k */
    public volatile int f5411k = 0;

    /* renamed from: l */
    public int f5412l = -1;

    /* renamed from: a */
    public SurfaceTexture m9908a() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        C5817h0.m2448j();
        ProjectionRenderer iVar = this.f5403c;
        Objects.requireNonNull(iVar);
        int x = C5817h0.m2414x(TextUtils.join("\n", ProjectionRenderer.f5381j), TextUtils.join("\n", ProjectionRenderer.f5382k));
        iVar.f5391d = x;
        iVar.f5392e = GLES20.glGetUniformLocation(x, "uMvpMatrix");
        iVar.f5393f = GLES20.glGetUniformLocation(iVar.f5391d, "uTexMatrix");
        iVar.f5394g = GLES20.glGetAttribLocation(iVar.f5391d, "aPosition");
        iVar.f5395h = GLES20.glGetAttribLocation(iVar.f5391d, "aTexCoords");
        iVar.f5396i = GLES20.glGetUniformLocation(iVar.f5391d, "uTexture");
        C5817h0.m2448j();
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(iArr));
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        C5817h0.m2448j();
        this.f5409i = iArr[0];
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f5409i);
        this.f5410j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: tencent.a7.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                SceneRenderer.this.f5401a.set(true);
            }
        });
        return this.f5410j;
    }

    @Override // tencent.p027a7.CameraMotionListener
    /* renamed from: b */
    public void mo2586b(long j, float[] fArr) {
        this.f5404d.f5363c.m664a(j, fArr);
    }

    @Override // tencent.p027a7.CameraMotionListener
    /* renamed from: c */
    public void mo2585c() {
        this.f5405e.m663b();
        FrameRotationQueue fVar = this.f5404d;
        fVar.f5363c.m663b();
        fVar.f5364d = false;
        this.f5402b.set(true);
    }

    @Override // tencent.p805z6.VideoFrameMetadataListener
    /* renamed from: d */
    public void mo126d(long j, long j2, Format y0Var, MediaFormat mediaFormat) {
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        ArrayList<Projection.C0852a> arrayList;
        int f3;
        this.f5405e.m664a(j2, Long.valueOf(j));
        byte[] bArr = y0Var.f22215v;
        int i4 = y0Var.f22216w;
        byte[] bArr2 = this.f5413m;
        int i5 = this.f5412l;
        this.f5413m = bArr;
        if (i4 == -1) {
            i4 = this.f5411k;
        }
        this.f5412l = i4;
        if (i5 != i4 || !Arrays.equals(bArr2, this.f5413m)) {
            byte[] bArr3 = this.f5413m;
            Projection hVar = null;
            if (bArr3 != null) {
                int i6 = this.f5412l;
                ParsableByteArray b0Var = new ParsableByteArray(bArr3);
                try {
                    b0Var.m731F(4);
                    f3 = b0Var.m725f();
                    b0Var.m732E(0);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                if (f3 == 1886547818) {
                    b0Var.m731F(8);
                    int i7 = b0Var.f26284b;
                    int i8 = b0Var.f26285c;
                    while (i7 < i8) {
                        int f4 = b0Var.m725f() + i7;
                        if (f4 <= i7 || f4 > i8) {
                            break;
                        }
                        int f5 = b0Var.m725f();
                        if (f5 != 2037673328 && f5 != 1836279920) {
                            b0Var.m732E(f4);
                            i7 = f4;
                        }
                        b0Var.m733D(f4);
                        arrayList = C5817h0.m2487U(b0Var);
                        break;
                    }
                    arrayList = null;
                } else {
                    arrayList = C5817h0.m2487U(b0Var);
                }
                if (arrayList != null) {
                    int size = arrayList.size();
                    if (size == 1) {
                        hVar = new Projection(arrayList.get(0), i6);
                    } else if (size == 2) {
                        hVar = new Projection(arrayList.get(0), arrayList.get(1), i6);
                    }
                }
            }
            if (hVar == null || !ProjectionRenderer.m9909a(hVar)) {
                int i9 = this.f5412l;
                C5817h0.m2460f(true);
                C5817h0.m2460f(true);
                C5817h0.m2460f(true);
                C5817h0.m2460f(true);
                C5817h0.m2460f(true);
                float radians = (float) Math.toRadians(180.0f);
                float radians2 = (float) Math.toRadians(360.0f);
                float f6 = radians / 36;
                float f7 = radians2 / 72;
                float[] fArr = new float[15984];
                float[] fArr2 = new float[10656];
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                for (int i13 = 36; i10 < i13; i13 = 36) {
                    float f8 = radians / 2.0f;
                    float f9 = (i10 * f6) - f8;
                    int i14 = i10 + 1;
                    float f10 = (i14 * f6) - f8;
                    int i15 = 0;
                    while (i15 < 73) {
                        i14 = i14;
                        int i16 = 2;
                        int i17 = 0;
                        while (i17 < i16) {
                            if (i17 == 0) {
                                f = f10;
                                f2 = f9;
                            } else {
                                f2 = f10;
                                f = f2;
                            }
                            float f11 = i15 * f7;
                            f9 = f9;
                            int i18 = i11 + 1;
                            f7 = f7;
                            double d = 50.0f;
                            int i19 = i15;
                            double d2 = (f11 + 3.1415927f) - (radians2 / 2.0f);
                            i9 = i9;
                            float f12 = radians;
                            double d3 = f2;
                            float f13 = f6;
                            fArr[i11] = -((float) (Math.cos(d3) * Math.sin(d2) * d));
                            int i20 = i18 + 1;
                            int i21 = i17;
                            fArr[i18] = (float) (Math.sin(d3) * d);
                            int i22 = i20 + 1;
                            fArr[i20] = (float) (Math.cos(d3) * Math.cos(d2) * d);
                            int i23 = i12 + 1;
                            fArr2[i12] = f11 / radians2;
                            int i24 = i23 + 1;
                            fArr2[i23] = ((i10 + i21) * f13) / f12;
                            if (i19 == 0 && i21 == 0) {
                                i2 = i21;
                                i3 = i19;
                            } else {
                                i3 = i19;
                                i2 = i21;
                                if (!(i3 == 72 && i2 == 1)) {
                                    i = 2;
                                    i12 = i24;
                                    i11 = i22;
                                    i17 = i2 + 1;
                                    i15 = i3;
                                    i16 = i;
                                    f10 = f;
                                    radians = f12;
                                    f6 = f13;
                                }
                            }
                            System.arraycopy(fArr, i22 - 3, fArr, i22, 3);
                            i22 += 3;
                            i = 2;
                            System.arraycopy(fArr2, i24 - 2, fArr2, i24, 2);
                            i24 += 2;
                            i12 = i24;
                            i11 = i22;
                            i17 = i2 + 1;
                            i15 = i3;
                            i16 = i;
                            f10 = f;
                            radians = f12;
                            f6 = f13;
                        }
                        i9 = i9;
                        f10 = f10;
                        i15++;
                    }
                    i10 = i14;
                }
                hVar = new Projection(new Projection.C0852a(new Projection.C0853b(0, fArr, fArr2, 1)), i9);
            }
            this.f5406f.m664a(j2, hVar);
        }
    }
}
