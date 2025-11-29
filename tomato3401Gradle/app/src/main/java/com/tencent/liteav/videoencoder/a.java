package com.tencent.liteav.videoencoder;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import com.iceteck.silicompressorr.videocompression.MediaController;
import com.tencent.liteav.basic.e.b;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.basic.e.j;
import com.tencent.liteav.basic.e.k;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.basic.util.c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import javax.microedition.khronos.egl.EGL10;

/* compiled from: TXCHWVideoEncoder.java */
/* loaded from: classes3.dex */
public class a extends c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1532a = "a";
    private int H;
    private int I;
    private boolean J;
    private boolean o;
    private c s;
    private Object x;

    /* renamed from: b  reason: collision with root package name */
    private int f1533b = 0;
    private long c = 0;
    private long d = 0;
    private long e = 0;
    private long f = 0;
    private int g = 0;
    private boolean h = false;
    private boolean i = true;
    private long j = 0;
    private long k = 0;
    private long l = 0;
    private long m = 0;
    private long n = 0;
    private long p = 0;
    private long q = 0;
    private MediaCodec r = null;
    private Runnable t = new Runnable() { // from class: com.tencent.liteav.videoencoder.a.6
        @Override // java.lang.Runnable
        public void run() {
            a.this.c();
        }
    };
    private Runnable u = new Runnable() { // from class: com.tencent.liteav.videoencoder.a.7
        @Override // java.lang.Runnable
        public void run() {
            a.this.b(10);
        }
    };
    private Runnable v = new Runnable() { // from class: com.tencent.liteav.videoencoder.a.8
        @Override // java.lang.Runnable
        public void run() {
            a.this.b(1);
        }
    };
    private ArrayDeque<Long> w = new ArrayDeque<>(10);
    private Surface y = null;
    private boolean z = true;
    private boolean A = true;
    private boolean B = false;
    private ByteBuffer[] C = null;
    private byte[] D = null;
    private volatile long E = 0;
    private long F = 0;
    private long G = 0;
    private int K = 0;
    private int L = 0;
    private int M = 0;
    private int N = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i) {
    }

    public a() {
        this.s = null;
        this.s = new c("HWVideoEncoder");
    }

    @Override // com.tencent.liteav.videoencoder.c
    public int start(final TXSVideoEncoderParam tXSVideoEncoderParam) {
        super.start(tXSVideoEncoderParam);
        final boolean[] zArr = new boolean[1];
        if (Build.VERSION.SDK_INT < 18) {
            zArr[0] = false;
        } else {
            synchronized (this) {
                this.s.a(new Runnable() { // from class: com.tencent.liteav.videoencoder.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a aVar = a.this;
                        if (aVar.mInit) {
                            aVar.c();
                        }
                        zArr[0] = a.this.a(tXSVideoEncoderParam);
                    }
                });
            }
        }
        if (!zArr[0]) {
            callDelegate(10000004);
        }
        return zArr[0] ? 0 : 10000004;
    }

    @Override // com.tencent.liteav.videoencoder.c
    public void stop() {
        this.A = true;
        synchronized (this) {
            this.s.a(new Runnable() { // from class: com.tencent.liteav.videoencoder.a.2
                @Override // java.lang.Runnable
                public void run() {
                    a aVar = a.this;
                    if (aVar.mInit) {
                        aVar.c();
                    }
                }
            });
        }
    }

    @Override // com.tencent.liteav.videoencoder.c
    public void setFPS(final int i) {
        this.s.b(new Runnable() { // from class: com.tencent.liteav.videoencoder.a.3
            @Override // java.lang.Runnable
            public void run() {
                a.this.d(i);
            }
        });
    }

    @Override // com.tencent.liteav.videoencoder.c
    public void setBitrate(final int i) {
        this.f1533b = i;
        this.s.b(new Runnable() { // from class: com.tencent.liteav.videoencoder.a.4
            @Override // java.lang.Runnable
            public void run() {
                a.this.c(i);
            }
        });
    }

    @Override // com.tencent.liteav.videoencoder.c
    public long getRealFPS() {
        return this.d;
    }

    @Override // com.tencent.liteav.videoencoder.c
    public long getRealBitrate() {
        return this.c;
    }

    @Override // com.tencent.liteav.videoencoder.c
    public long pushVideoFrame(int i, int i2, int i3, long j) {
        if (this.A) {
            return 10000004L;
        }
        GLES20.glFinish();
        this.E = j;
        this.N = i;
        this.K++;
        if (this.J) {
            d();
        }
        this.s.b(this.u);
        return 0L;
    }

    @Override // com.tencent.liteav.videoencoder.c
    public long pushVideoFrameSync(int i, int i2, int i3, long j) {
        if (this.A) {
            return 10000004L;
        }
        GLES20.glFinish();
        this.E = j;
        this.N = i;
        this.K++;
        if (this.J) {
            d();
        }
        this.s.a(this.v);
        return 0L;
    }

    @Override // com.tencent.liteav.videoencoder.c
    public void signalEOSAndFlush() {
        if (!this.A) {
            this.s.a(new Runnable() { // from class: com.tencent.liteav.videoencoder.a.5
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.r != null) {
                        try {
                            a.this.r.signalEndOfInputStream();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        do {
                        } while (a.this.a(10) >= 0);
                        a.this.c();
                    }
                }
            });
        }
    }

    @TargetApi(16)
    private MediaFormat a(int i, int i2, int i3, int i4, int i5) {
        if (i == 0 || i2 == 0 || i3 == 0 || i4 == 0) {
            return null;
        }
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(MediaController.MIME_TYPE, i, i2);
        createVideoFormat.setInteger("bitrate", i3 * 1024);
        createVideoFormat.setInteger("frame-rate", i4);
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("i-frame-interval", i5);
        return createVideoFormat;
    }

    @TargetApi(16)
    private MediaFormat a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        MediaCodecInfo a2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaFormat a3 = a(i, i2, i3, i4, i5);
        if (a3 == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 21 || (a2 = a(MediaController.MIME_TYPE)) == null) {
            return a3;
        }
        MediaCodecInfo.CodecCapabilities capabilitiesForType = a2.getCapabilitiesForType(MediaController.MIME_TYPE);
        MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
        if (encoderCapabilities.isBitrateModeSupported(i6)) {
            a3.setInteger("bitrate-mode", i6);
        } else if (encoderCapabilities.isBitrateModeSupported(2)) {
            a3.setInteger("bitrate-mode", 2);
        }
        a3.setInteger("complexity", encoderCapabilities.getComplexityRange().clamp(5).intValue());
        if (Build.VERSION.SDK_INT >= 23) {
            int i8 = 0;
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                int i9 = codecProfileLevel.profile;
                if (i9 <= i7 && i9 > i8) {
                    a3.setInteger("profile", i9);
                    a3.setInteger("level", codecProfileLevel.level);
                    i8 = i9;
                }
            }
        }
        return a3;
    }

    @TargetApi(16)
    private static MediaCodecInfo a(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str)) {
                        return codecInfoAt;
                    }
                }
                continue;
            }
        }
        return null;
    }

    private void a(long j) {
        this.w.add(Long.valueOf(j));
    }

    private long a() {
        Long poll = this.w.poll();
        if (poll == null) {
            return 0L;
        }
        return poll.longValue();
    }

    private boolean a(Surface surface, int i, int i2) {
        if (surface == null) {
            return false;
        }
        if (this.B) {
            EGLContext eGLContext = (EGLContext) this.mGLContextExternal;
            if (eGLContext == null) {
                eGLContext = EGL14.EGL_NO_CONTEXT;
            }
            this.x = com.tencent.liteav.basic.e.c.a(null, eGLContext, surface, i, i2);
        } else {
            javax.microedition.khronos.egl.EGLContext eGLContext2 = (javax.microedition.khronos.egl.EGLContext) this.mGLContextExternal;
            if (eGLContext2 == null) {
                eGLContext2 = EGL10.EGL_NO_CONTEXT;
            }
            this.x = b.a(null, eGLContext2, surface, i, i2);
        }
        if (this.x == null) {
            return false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        this.mEncodeFilter = new g();
        this.mEncodeFilter.a(k.e, k.a(j.NORMAL, false, false));
        if (!this.mEncodeFilter.c()) {
            this.mEncodeFilter = null;
            return false;
        }
        GLES20.glViewport(0, 0, i, i2);
        return true;
    }

    private void b() {
        g gVar = this.mEncodeFilter;
        if (gVar != null) {
            gVar.e();
            this.mEncodeFilter = null;
        }
        Object obj = this.x;
        if (obj instanceof b) {
            ((b) obj).b();
            this.x = null;
        }
        Object obj2 = this.x;
        if (obj2 instanceof com.tencent.liteav.basic.e.c) {
            ((com.tencent.liteav.basic.e.c) obj2).b();
            this.x = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:12|(1:14)|15|(7:(1:(1:20))(1:21)|22|(1:24)|25|87|26|(2:28|29)(12:30|83|31|91|42|43|81|44|85|45|65|(2:77|78)(2:71|(2:73|74)(2:75|76))))|19|22|(0)|25|87|26|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0117, code lost:
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0118, code lost:
        r5 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b9 A[Catch: Exception -> 0x0117, TryCatch #3 {Exception -> 0x0117, blocks: (B:26:0x00a8, B:28:0x00b9, B:30:0x00bc), top: B:87:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bc A[Catch: Exception -> 0x0117, TRY_LEAVE, TryCatch #3 {Exception -> 0x0117, blocks: (B:26:0x00a8, B:28:0x00b9, B:30:0x00bc), top: B:87:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012d A[Catch: Exception -> 0x0135, TryCatch #4 {Exception -> 0x0135, blocks: (B:57:0x011e, B:59:0x0122, B:60:0x0127, B:62:0x012d, B:63:0x0132), top: B:88:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @TargetApi(18)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(TXSVideoEncoderParam tXSVideoEncoderParam) {
        int i;
        int i2;
        int i3;
        Surface surface;
        Exception e;
        MediaFormat a2;
        this.A = false;
        this.z = false;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.j = 0L;
        this.k = 0L;
        this.l = 0L;
        this.m = 0L;
        this.n = 0L;
        this.p = 0L;
        this.q = 0L;
        this.C = null;
        this.D = null;
        this.E = 0L;
        this.H = -1;
        this.mOutputWidth = tXSVideoEncoderParam.width;
        this.mOutputHeight = tXSVideoEncoderParam.height;
        this.I = tXSVideoEncoderParam.gop;
        this.J = tXSVideoEncoderParam.fullIFrame;
        this.o = tXSVideoEncoderParam.syncOutput;
        this.B = tXSVideoEncoderParam.enableEGL14;
        this.w.clear();
        if (tXSVideoEncoderParam == null || (i = tXSVideoEncoderParam.width) == 0 || (i2 = tXSVideoEncoderParam.height) == 0 || tXSVideoEncoderParam.fps == 0 || tXSVideoEncoderParam.gop == 0) {
            this.z = true;
            return false;
        }
        this.h = tXSVideoEncoderParam.annexb;
        this.i = tXSVideoEncoderParam.appendSpsPps;
        if (this.f1533b == 0) {
            this.f1533b = (int) (Math.sqrt((i * i * 1.0d) + (i2 * i2)) * 1.2d);
        }
        this.j = this.f1533b;
        this.g = tXSVideoEncoderParam.fps;
        int i4 = tXSVideoEncoderParam.encoderMode;
        char c = 2;
        if (i4 != 1) {
            if (i4 == 2) {
                i3 = 1;
            } else if (i4 == 3) {
                i3 = 0;
            }
            if (com.tencent.liteav.basic.f.b.a().c() == 1) {
                tXSVideoEncoderParam.encoderProfile = 1;
            }
            int i5 = tXSVideoEncoderParam.encoderProfile;
            a2 = a(tXSVideoEncoderParam.width, tXSVideoEncoderParam.height, this.f1533b, tXSVideoEncoderParam.fps, tXSVideoEncoderParam.gop, i3, 1);
            if (a2 != null) {
                this.z = true;
                return false;
            }
            this.r = MediaCodec.createEncoderByType(MediaController.MIME_TYPE);
            try {
                this.r.configure(a2, (Surface) null, (MediaCrypto) null, 1);
            } catch (Exception e2) {
                try {
                    if (!(e2 instanceof IllegalArgumentException) && (Build.VERSION.SDK_INT < 21 || !(e2 instanceof MediaCodec.CodecException))) {
                        throw e2;
                    }
                    this.r.configure(a(tXSVideoEncoderParam.width, tXSVideoEncoderParam.height, this.f1533b, tXSVideoEncoderParam.fps, tXSVideoEncoderParam.gop), (Surface) null, (MediaCrypto) null, 1);
                    e2.printStackTrace();
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                    if (c >= 5) {
                    }
                    this.r = null;
                    if (this.y != null) {
                    }
                    this.y = null;
                    if (this.r != null) {
                    }
                    this.z = true;
                    return false;
                }
            }
            try {
                this.y = this.r.createInputSurface();
                try {
                    this.r.start();
                } catch (Exception e4) {
                    e = e4;
                    c = 4;
                }
                try {
                    this.C = this.r.getOutputBuffers();
                } catch (Exception e5) {
                    e = e5;
                    c = 5;
                    e.printStackTrace();
                    if (c >= 5) {
                        try {
                            if (this.r != null) {
                                this.r.stop();
                            }
                        } catch (Exception unused) {
                        }
                    }
                    this.r = null;
                    if (this.y != null) {
                        this.y.release();
                    }
                    this.y = null;
                    if (this.r != null) {
                    }
                    this.z = true;
                    return false;
                }
            } catch (Exception e6) {
                e = e6;
                c = 3;
            }
            if (this.r != null || this.C == null || (surface = this.y) == null) {
                this.z = true;
                return false;
            } else if (!a(surface, tXSVideoEncoderParam.width, tXSVideoEncoderParam.height)) {
                this.z = true;
                return false;
            } else {
                this.mInit = true;
                return true;
            }
        }
        i3 = 2;
        if (com.tencent.liteav.basic.f.b.a().c() == 1) {
        }
        int i52 = tXSVideoEncoderParam.encoderProfile;
        a2 = a(tXSVideoEncoderParam.width, tXSVideoEncoderParam.height, this.f1533b, tXSVideoEncoderParam.fps, tXSVideoEncoderParam.gop, i3, 1);
        if (a2 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(8:20|(10:24|(2:32|(9:(2:38|(2:40|(1:49)(2:142|48))(2:141|50))|51|53|(2:55|(3:57|(1:59)|60))(2:61|(3:63|(1:65)(1:66)|67)(24:68|(3:70|(1:72)(1:73)|74)(3:75|(1:77)(1:78)|79)|80|(2:82|(1:84))|85|(1:87)|88|(1:90)|91|(1:93)|94|(1:96)|97|(3:99|(1:101)(1:102)|103)(1:104)|105|(1:107)(1:108)|109|(3:111|(1:113)|114)(3:115|(1:117)(1:118)|119)|120|(3:122|(1:124)(1:125)|126)(1:127)|137|128|(1:130)|133))|23|137|128|(0)|133))|52|53|(0)(0)|23|137|128|(0)|133)|22|23|137|128|(0)|133) */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0263, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0264, code lost:
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x025b A[Catch: IllegalStateException -> 0x0263, TRY_LEAVE, TryCatch #0 {IllegalStateException -> 0x0263, blocks: (B:128:0x0257, B:130:0x025b), top: B:137:0x0257 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int a(int i) {
        int i2;
        boolean z;
        a aVar;
        byte[] bArr;
        byte[] bArr2;
        int i3;
        long j;
        long j2;
        long j3;
        long j4;
        int i4 = -1;
        if (this.r == null) {
            return -1;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        try {
            int dequeueOutputBuffer = this.r.dequeueOutputBuffer(bufferInfo, i * 1000);
            if (dequeueOutputBuffer == -1) {
                return 0;
            }
            if (dequeueOutputBuffer == -3) {
                this.C = this.r.getOutputBuffers();
                return 1;
            } else if (dequeueOutputBuffer == -2) {
                callDelegate(this.r.getOutputFormat());
                return 1;
            } else if (dequeueOutputBuffer < 0) {
                return -1;
            } else {
                ByteBuffer byteBuffer = this.C[dequeueOutputBuffer];
                if (byteBuffer != null) {
                    byte[] bArr3 = new byte[bufferInfo.size];
                    byteBuffer.position(bufferInfo.offset);
                    byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    byteBuffer.get(bArr3, 0, bufferInfo.size);
                    int length = bArr3.length;
                    if (bufferInfo.size > 5 && bArr3[0] == 0 && bArr3[1] == 0 && bArr3[2] == 0) {
                        int i5 = 3;
                        if (bArr3[3] == 0 && bArr3[4] == 0 && bArr3[5] == 0) {
                            while (true) {
                                if (i5 < bArr3.length - 4) {
                                    if (bArr3[i5] == 0 && bArr3[i5 + 1] == 0 && bArr3[i5 + 2] == 0 && bArr3[i5 + 3] == 1) {
                                        length -= i5;
                                        break;
                                    }
                                    i5++;
                                } else {
                                    i5 = 0;
                                    break;
                                }
                            }
                            bArr = new byte[length];
                            System.arraycopy(bArr3, i5, bArr, 0, length);
                            if (bufferInfo.size == 0) {
                                int i6 = bufferInfo.flags;
                                if ((i6 & 2) == 2) {
                                    if (this.h) {
                                        this.D = (byte[]) bArr.clone();
                                    } else {
                                        this.D = a((byte[]) bArr.clone());
                                    }
                                    aVar = this;
                                    i2 = dequeueOutputBuffer;
                                    i4 = 1;
                                } else {
                                    if ((i6 & 1) == 1) {
                                        this.H = -1;
                                        if (this.h) {
                                            byte[] bArr4 = this.D;
                                            byte[] bArr5 = new byte[bArr4.length + bArr.length];
                                            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length);
                                            System.arraycopy(bArr, 0, bArr5, this.D.length, bArr.length);
                                            bArr2 = bArr5;
                                        } else {
                                            byte[] a2 = a(bArr);
                                            byte[] bArr6 = this.D;
                                            bArr2 = new byte[bArr6.length + a2.length];
                                            System.arraycopy(bArr6, 0, bArr2, 0, bArr6.length);
                                            System.arraycopy(a2, 0, bArr2, this.D.length, a2.length);
                                        }
                                        i3 = 0;
                                    } else {
                                        bArr2 = !this.h ? a(bArr) : bArr;
                                        i3 = 1;
                                    }
                                    if (!this.J) {
                                        int i7 = this.H + 1;
                                        this.H = i7;
                                        if (i7 == this.g * this.I) {
                                            d();
                                        }
                                    }
                                    long a3 = a();
                                    long j5 = bufferInfo.presentationTimeUs / 1000;
                                    if (this.G == 0) {
                                        this.G = a3;
                                    }
                                    if (this.F == 0) {
                                        this.F = j5;
                                    }
                                    long j6 = j5 + (this.G - this.F);
                                    long j7 = this.n;
                                    if (a3 <= j7) {
                                        a3 = j7 + 1;
                                    }
                                    if (a3 > j6) {
                                        a3 = j6;
                                    }
                                    this.n = a3;
                                    long timeTick = TXCTimeUtil.getTimeTick();
                                    if (i3 == 0) {
                                        if (timeTick > this.e + 1000) {
                                            this.c = (long) (((this.p * 8000.0d) / (timeTick - j3)) / 1024.0d);
                                            j4 = 0;
                                            this.p = 0L;
                                            this.e = timeTick;
                                        } else {
                                            j4 = 0;
                                        }
                                        this.k++;
                                        this.l = j4;
                                    } else {
                                        this.l++;
                                    }
                                    this.p += bArr2.length;
                                    if (timeTick > 2000 + this.f) {
                                        this.d = (long) ((this.q * 1000.0d) / (timeTick - j));
                                        j2 = 0;
                                        this.q = 0L;
                                        this.f = timeTick;
                                    } else {
                                        j2 = 0;
                                    }
                                    this.q++;
                                    byteBuffer.position(bufferInfo.offset);
                                    if (this.i) {
                                        long j8 = this.k;
                                        long j9 = this.l;
                                        long j10 = this.m;
                                        if (i3 != 0) {
                                            j2 = j9 - 1;
                                        }
                                        i2 = dequeueOutputBuffer;
                                        callDelegate(bArr2, i3, j8, j9, j10, j2, j6, j6, 0, byteBuffer, bufferInfo);
                                    } else {
                                        i2 = dequeueOutputBuffer;
                                        long j11 = this.k;
                                        long j12 = this.l;
                                        callDelegate(bArr3, i3, j11, j12, this.m, i3 == 0 ? j2 : j12 - 1, j6, j6, 0, byteBuffer, bufferInfo);
                                    }
                                    aVar = this;
                                    aVar.m++;
                                    aVar.M++;
                                    if ((bufferInfo.flags & 4) != 0) {
                                        d dVar = aVar.mListener;
                                        if (dVar != null) {
                                            z = false;
                                            dVar.onEncodeNAL(null, 0);
                                        } else {
                                            z = false;
                                        }
                                        i4 = -2;
                                    } else {
                                        z = false;
                                        i4 = 1;
                                    }
                                    if (aVar.r != null) {
                                        aVar.r.releaseOutputBuffer(i2, z);
                                    }
                                    return i4;
                                }
                            } else if ((bufferInfo.flags & 4) != 0) {
                                d dVar2 = this.mListener;
                                if (dVar2 != null) {
                                    dVar2.onEncodeNAL(null, 0);
                                }
                                aVar = this;
                                i2 = dequeueOutputBuffer;
                                i4 = -2;
                            }
                            z = false;
                            if (aVar.r != null) {
                            }
                            return i4;
                        }
                    }
                    bArr = bArr3;
                    if (bufferInfo.size == 0) {
                    }
                    z = false;
                    if (aVar.r != null) {
                    }
                    return i4;
                }
                aVar = this;
                i2 = dequeueOutputBuffer;
                z = false;
                if (aVar.r != null) {
                }
                return i4;
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            return -1;
        }
    }

    private byte[] a(byte[] bArr) {
        int i;
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 20];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < length) {
            if (bArr[i4] != 0 || bArr[i4 + 1] != 0 || bArr[i4 + 2] != 1) {
                if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 0 && bArr[i4 + 3] == 1) {
                    i3 = a(i4, i2, bArr2, bArr, i3);
                    i4 += 4;
                }
                if (i4 != length - 4 && (bArr[i4 + 1] != 0 || bArr[i4 + 2] != 0 || bArr[i4 + 3] != 1)) {
                    i = length;
                    break;
                }
                i4++;
            } else {
                i3 = a(i4, i2, bArr2, bArr, i3);
                i4 += 3;
            }
            i2 = i4;
            if (i4 != length - 4) {
            }
            i4++;
        }
        i = i4;
        int a2 = a(i, i2, bArr2, bArr, i3);
        byte[] bArr3 = new byte[a2];
        System.arraycopy(bArr2, 0, bArr3, 0, a2);
        return bArr3;
    }

    private int a(int i, int i2, byte[] bArr, byte[] bArr2, int i3) {
        if (i2 <= 0 || i <= i2) {
            return i3;
        }
        int i4 = i - i2;
        try {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[4]);
            wrap.asIntBuffer().put(i4);
            wrap.order(ByteOrder.BIG_ENDIAN);
            System.arraycopy(wrap.array(), 0, bArr, i3, 4);
            System.arraycopy(bArr2, i2, bArr, i3 + 4, i4);
            return i3 + i4 + 4;
        } catch (Exception e) {
            e.printStackTrace();
            TXCLog.e(f1532a, "setNalData exception");
            return i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(18)
    public void b(int i) {
        int a2;
        if (!this.z && this.x != null) {
            a(this.E);
            this.mEncodeFilter.b(this.N);
            Object obj = this.x;
            if (obj instanceof com.tencent.liteav.basic.e.c) {
                ((com.tencent.liteav.basic.e.c) obj).a(this.E * 1000000);
                ((com.tencent.liteav.basic.e.c) this.x).c();
            }
            Object obj2 = this.x;
            if (obj2 instanceof b) {
                ((b) obj2).a();
            }
            do {
                a2 = a(i);
            } while (a2 > 0);
            if (a2 == -1 || a2 == -2) {
                if (a2 == -1) {
                    callDelegate(10000005);
                }
                this.z = true;
                c();
                return;
            }
            this.L++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0019 -> B:14:0x0028). Please submit an issue!!! */
    public void c() {
        if (this.mInit) {
            this.z = true;
            this.A = true;
            b();
            try {
                try {
                    try {
                        this.r.stop();
                        this.r.release();
                    } catch (IllegalStateException e) {
                        e.printStackTrace();
                        this.r.release();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.r = null;
                this.N = -1;
                this.c = 0L;
                this.d = 0L;
                this.e = 0L;
                this.f = 0L;
                this.g = 0;
                this.j = 0L;
                this.k = 0L;
                this.l = 0L;
                this.m = 0L;
                this.n = 0L;
                this.p = 0L;
                this.q = 0L;
                this.mGLContextExternal = null;
                this.C = null;
                this.D = null;
                this.E = 0L;
                this.mOutputWidth = 0;
                this.mOutputHeight = 0;
                this.mInit = false;
                this.mListener = null;
                this.w.clear();
            } catch (Throwable th) {
                try {
                    this.r.release();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        long j = this.j;
        int i2 = this.f1533b;
        if (j != i2) {
            this.j = i2;
            if (Build.VERSION.SDK_INT >= 19 && this.r != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("video-bitrate", this.f1533b * 1024);
                this.r.setParameters(bundle);
            }
        }
    }

    private void d() {
        if (Build.VERSION.SDK_INT >= 19 && this.r != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.r.setParameters(bundle);
        }
    }
}
