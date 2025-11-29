package com.tencent.liteav.videoencoder;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12417b;
import com.tencent.liteav.basic.p363e.C12418c;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12445k;
import com.tencent.liteav.basic.p363e.EnumC12444j;
import com.tencent.liteav.basic.util.C12463c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import javax.microedition.khronos.egl.EGL10;

/* renamed from: com.tencent.liteav.videoencoder.a */
/* loaded from: classes5.dex */
public class C13016a extends C13033c {

    /* renamed from: a */
    private static final String f45542a = "a";

    /* renamed from: H */
    private int f45550H;

    /* renamed from: I */
    private int f45551I;

    /* renamed from: J */
    private boolean f45552J;

    /* renamed from: o */
    private boolean f45570o;

    /* renamed from: s */
    private C12463c f45574s;

    /* renamed from: x */
    private Object f45579x;

    /* renamed from: b */
    private int f45557b = 0;

    /* renamed from: c */
    private long f45558c = 0;

    /* renamed from: d */
    private long f45559d = 0;

    /* renamed from: e */
    private long f45560e = 0;

    /* renamed from: f */
    private long f45561f = 0;

    /* renamed from: g */
    private int f45562g = 0;

    /* renamed from: h */
    private boolean f45563h = false;

    /* renamed from: i */
    private boolean f45564i = true;

    /* renamed from: j */
    private long f45565j = 0;

    /* renamed from: k */
    private long f45566k = 0;

    /* renamed from: l */
    private long f45567l = 0;

    /* renamed from: m */
    private long f45568m = 0;

    /* renamed from: n */
    private long f45569n = 0;

    /* renamed from: p */
    private long f45571p = 0;

    /* renamed from: q */
    private long f45572q = 0;

    /* renamed from: r */
    private MediaCodec f45573r = null;

    /* renamed from: t */
    private Runnable f45575t = new Runnable() { // from class: com.tencent.liteav.videoencoder.a.6
        @Override // java.lang.Runnable
        public void run() {
            C13016a.this.m27442c();
        }
    };

    /* renamed from: u */
    private Runnable f45576u = new Runnable() { // from class: com.tencent.liteav.videoencoder.a.7
        @Override // java.lang.Runnable
        public void run() {
            C13016a.this.m27445b(10);
        }
    };

    /* renamed from: v */
    private Runnable f45577v = new Runnable() { // from class: com.tencent.liteav.videoencoder.a.8
        @Override // java.lang.Runnable
        public void run() {
            C13016a.this.m27445b(1);
        }
    };

    /* renamed from: w */
    private ArrayDeque<Long> f45578w = new ArrayDeque<>(10);

    /* renamed from: y */
    private Surface f45580y = null;

    /* renamed from: z */
    private boolean f45581z = true;

    /* renamed from: A */
    private boolean f45543A = true;

    /* renamed from: B */
    private boolean f45544B = false;

    /* renamed from: C */
    private ByteBuffer[] f45545C = null;

    /* renamed from: D */
    private byte[] f45546D = null;

    /* renamed from: E */
    private volatile long f45547E = 0;

    /* renamed from: F */
    private long f45548F = 0;

    /* renamed from: G */
    private long f45549G = 0;

    /* renamed from: K */
    private int f45553K = 0;

    /* renamed from: L */
    private int f45554L = 0;

    /* renamed from: M */
    private int f45555M = 0;

    /* renamed from: N */
    private int f45556N = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m27438d(int i) {
    }

    public C13016a() {
        this.f45574s = null;
        this.f45574s = new C12463c("HWVideoEncoder");
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public int start(final TXSVideoEncoderParam tXSVideoEncoderParam) {
        super.start(tXSVideoEncoderParam);
        final boolean[] zArr = new boolean[1];
        if (Build.VERSION.SDK_INT < 18) {
            zArr[0] = false;
        } else {
            synchronized (this) {
                this.f45574s.m29868a(new Runnable() { // from class: com.tencent.liteav.videoencoder.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C13016a.this.mInit) {
                            C13016a.this.m27442c();
                        }
                        zArr[0] = C13016a.this.m27452a(tXSVideoEncoderParam);
                    }
                });
            }
        }
        if (!zArr[0]) {
            callDelegate(10000004);
        }
        return zArr[0] ? 0 : 10000004;
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public void stop() {
        this.f45543A = true;
        synchronized (this) {
            this.f45574s.m29868a(new Runnable() { // from class: com.tencent.liteav.videoencoder.a.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C13016a.this.mInit) {
                        C13016a.this.m27442c();
                    }
                }
            });
        }
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public void setFPS(final int i) {
        this.f45574s.m29866b(new Runnable() { // from class: com.tencent.liteav.videoencoder.a.3
            @Override // java.lang.Runnable
            public void run() {
                C13016a.this.m27438d(i);
            }
        });
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public void setBitrate(final int i) {
        this.f45557b = i;
        this.f45574s.m29866b(new Runnable() { // from class: com.tencent.liteav.videoencoder.a.4
            @Override // java.lang.Runnable
            public void run() {
                C13016a.this.m27441c(i);
            }
        });
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public long getRealFPS() {
        return this.f45559d;
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public long getRealBitrate() {
        return this.f45558c;
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public long pushVideoFrame(int i, int i2, int i3, long j) {
        if (this.f45543A) {
            return 10000004L;
        }
        GLES20.glFinish();
        this.f45547E = j;
        this.f45556N = i;
        this.f45553K++;
        if (this.f45552J) {
            m27439d();
        }
        this.f45574s.m29866b(this.f45576u);
        return 0L;
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public long pushVideoFrameSync(int i, int i2, int i3, long j) {
        if (this.f45543A) {
            return 10000004L;
        }
        GLES20.glFinish();
        this.f45547E = j;
        this.f45556N = i;
        this.f45553K++;
        if (this.f45552J) {
            m27439d();
        }
        this.f45574s.m29868a(this.f45577v);
        return 0L;
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public void signalEOSAndFlush() {
        if (!this.f45543A) {
            this.f45574s.m29868a(new Runnable() { // from class: com.tencent.liteav.videoencoder.a.5
                @Override // java.lang.Runnable
                public void run() {
                    if (C13016a.this.f45573r != null) {
                        try {
                            C13016a.this.f45573r.signalEndOfInputStream();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        do {
                        } while (C13016a.this.m27458a(10) >= 0);
                        C13016a.this.m27442c();
                    }
                }
            });
        }
    }

    @TargetApi(16)
    /* renamed from: a */
    private MediaFormat m27457a(int i, int i2, int i3, int i4, int i5) {
        if (i == 0 || i2 == 0 || i3 == 0 || i4 == 0) {
            return null;
        }
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
        createVideoFormat.setInteger("bitrate", i3 * 1024);
        createVideoFormat.setInteger("frame-rate", i4);
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("i-frame-interval", i5);
        return createVideoFormat;
    }

    @TargetApi(16)
    /* renamed from: a */
    private MediaFormat m27456a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        MediaCodecInfo a;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaFormat a2 = m27457a(i, i2, i3, i4, i5);
        if (a2 == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 21 || (a = m27448a("video/avc")) == null) {
            return a2;
        }
        MediaCodecInfo.CodecCapabilities capabilitiesForType = a.getCapabilitiesForType("video/avc");
        MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
        if (encoderCapabilities.isBitrateModeSupported(i6)) {
            a2.setInteger("bitrate-mode", i6);
        } else if (encoderCapabilities.isBitrateModeSupported(2)) {
            a2.setInteger("bitrate-mode", 2);
        }
        a2.setInteger("complexity", encoderCapabilities.getComplexityRange().clamp(5).intValue());
        if (Build.VERSION.SDK_INT >= 23) {
            int i8 = 0;
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                if (codecProfileLevel.profile <= i7 && codecProfileLevel.profile > i8) {
                    i8 = codecProfileLevel.profile;
                    a2.setInteger("profile", codecProfileLevel.profile);
                    a2.setInteger("level", codecProfileLevel.level);
                }
            }
        }
        return a2;
    }

    @TargetApi(16)
    /* renamed from: a */
    private static MediaCodecInfo m27448a(String str) {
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

    /* renamed from: a */
    private void m27454a(long j) {
        this.f45578w.add(Long.valueOf(j));
    }

    /* renamed from: a */
    private long m27459a() {
        Long poll = this.f45578w.poll();
        if (poll == null) {
            return 0L;
        }
        return poll.longValue();
    }

    /* renamed from: a */
    private boolean m27453a(Surface surface, int i, int i2) {
        if (surface == null) {
            return false;
        }
        if (this.f45544B) {
            EGLContext eGLContext = (EGLContext) this.mGLContextExternal;
            if (eGLContext == null) {
                eGLContext = EGL14.EGL_NO_CONTEXT;
            }
            this.f45579x = C12418c.m30077a(null, eGLContext, surface, i, i2);
        } else {
            javax.microedition.khronos.egl.EGLContext eGLContext2 = (javax.microedition.khronos.egl.EGLContext) this.mGLContextExternal;
            if (eGLContext2 == null) {
                eGLContext2 = EGL10.EGL_NO_CONTEXT;
            }
            this.f45579x = C12417b.m30084a(null, eGLContext2, surface, i, i2);
        }
        if (this.f45579x == null) {
            return false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        this.mEncodeFilter = new C12431g();
        this.mEncodeFilter.m30028a(C12445k.f42672e, C12445k.m29993a(EnumC12444j.NORMAL, false, false));
        if (!this.mEncodeFilter.mo29655c()) {
            this.mEncodeFilter = null;
            return false;
        }
        GLES20.glViewport(0, 0, i, i2);
        return true;
    }

    /* renamed from: b */
    private void m27446b() {
        if (this.mEncodeFilter != null) {
            this.mEncodeFilter.mo28353e();
            this.mEncodeFilter = null;
        }
        Object obj = this.f45579x;
        if (obj instanceof C12417b) {
            ((C12417b) obj).m30083b();
            this.f45579x = null;
        }
        Object obj2 = this.f45579x;
        if (obj2 instanceof C12418c) {
            ((C12418c) obj2).m30076b();
            this.f45579x = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:12|(1:14)|15|(7:(1:(1:20))(1:21)|22|(1:24)|25|89|26|(2:28|29)(12:30|85|31|81|42|43|83|44|87|45|65|(2:77|78)(2:71|(2:73|74)(2:75|76))))|19|22|(0)|25|89|26|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0124, code lost:
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0125, code lost:
        r5 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c7 A[Catch: Exception -> 0x0124, TryCatch #4 {Exception -> 0x0124, blocks: (B:26:0x00b6, B:28:0x00c7, B:30:0x00ca), top: B:89:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca A[Catch: Exception -> 0x0124, TRY_LEAVE, TryCatch #4 {Exception -> 0x0124, blocks: (B:26:0x00b6, B:28:0x00c7, B:30:0x00ca), top: B:89:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013a A[Catch: Exception -> 0x0142, TryCatch #5 {Exception -> 0x0142, blocks: (B:57:0x012b, B:59:0x012f, B:60:0x0134, B:62:0x013a, B:63:0x013f), top: B:90:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @android.annotation.TargetApi(18)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m27452a(com.tencent.liteav.videoencoder.TXSVideoEncoderParam r15) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoencoder.C13016a.m27452a(com.tencent.liteav.videoencoder.TXSVideoEncoderParam):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(8:20|(10:24|(2:32|(9:(2:38|(2:40|(1:49)(2:142|48))(2:141|50))|51|53|(2:55|(3:57|(1:59)|60))(2:61|(3:63|(1:65)(1:66)|67)(24:68|(3:70|(1:72)(1:73)|74)(3:75|(1:77)(1:78)|79)|80|(2:82|(1:84))|85|(1:87)|88|(1:90)|91|(1:93)|94|(1:96)|97|(3:99|(1:101)(1:102)|103)(1:104)|105|(1:107)(1:108)|109|(3:111|(1:113)|114)(3:115|(1:117)(1:118)|119)|120|(3:122|(1:124)(1:125)|126)(1:127)|137|128|(1:130)|133))|23|137|128|(0)|133))|52|53|(0)(0)|23|137|128|(0)|133)|22|23|137|128|(0)|133) */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0274, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0275, code lost:
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x026c A[Catch: IllegalStateException -> 0x0274, TRY_LEAVE, TryCatch #0 {IllegalStateException -> 0x0274, blocks: (B:128:0x0268, B:130:0x026c), top: B:137:0x0268 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00be  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m27458a(int r30) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoencoder.C13016a.m27458a(int):int");
    }

    /* renamed from: a */
    private byte[] m27447a(byte[] bArr) {
        int i;
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 20];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < length) {
            if (bArr[i4] != 0 || bArr[i4 + 1] != 0 || bArr[i4 + 2] != 1) {
                if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 0 && bArr[i4 + 3] == 1) {
                    i3 = m27455a(i4, i2, bArr2, bArr, i3);
                    i4 += 4;
                }
                if (i4 != length - 4 && (bArr[i4 + 1] != 0 || bArr[i4 + 2] != 0 || bArr[i4 + 3] != 1)) {
                    i = length;
                    break;
                }
                i4++;
            } else {
                i3 = m27455a(i4, i2, bArr2, bArr, i3);
                i4 += 3;
            }
            i2 = i4;
            if (i4 != length - 4) {
            }
            i4++;
        }
        i = i4;
        int a = m27455a(i, i2, bArr2, bArr, i3);
        byte[] bArr3 = new byte[a];
        System.arraycopy(bArr2, 0, bArr3, 0, a);
        return bArr3;
    }

    /* renamed from: a */
    private int m27455a(int i, int i2, byte[] bArr, byte[] bArr2, int i3) {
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
            TXCLog.m29916e(f45542a, "setNalData exception");
            return i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(18)
    /* renamed from: b */
    public void m27445b(int i) {
        int a;
        if (!this.f45581z && this.f45579x != null) {
            m27454a(this.f45547E);
            this.mEncodeFilter.m30027b(this.f45556N);
            Object obj = this.f45579x;
            if (obj instanceof C12418c) {
                ((C12418c) obj).m30079a(this.f45547E * 1000000);
                ((C12418c) this.f45579x).m30075c();
            }
            Object obj2 = this.f45579x;
            if (obj2 instanceof C12417b) {
                ((C12417b) obj2).m30086a();
            }
            do {
                a = m27458a(i);
            } while (a > 0);
            if (a == -1 || a == -2) {
                if (a == -1) {
                    callDelegate(10000005);
                }
                this.f45581z = true;
                m27442c();
                return;
            }
            this.f45554L++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0019 -> B:14:0x0028). Please submit an issue!!! */
    /* renamed from: c */
    public void m27442c() {
        if (this.mInit) {
            this.f45581z = true;
            this.f45543A = true;
            m27446b();
            try {
                try {
                    try {
                        this.f45573r.stop();
                        this.f45573r.release();
                    } catch (IllegalStateException e) {
                        e.printStackTrace();
                        this.f45573r.release();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.f45573r = null;
                this.f45556N = -1;
                this.f45558c = 0L;
                this.f45559d = 0L;
                this.f45560e = 0L;
                this.f45561f = 0L;
                this.f45562g = 0;
                this.f45565j = 0L;
                this.f45566k = 0L;
                this.f45567l = 0L;
                this.f45568m = 0L;
                this.f45569n = 0L;
                this.f45571p = 0L;
                this.f45572q = 0L;
                this.mGLContextExternal = null;
                this.f45545C = null;
                this.f45546D = null;
                this.f45547E = 0L;
                this.mOutputWidth = 0;
                this.mOutputHeight = 0;
                this.mInit = false;
                this.mListener = null;
                this.f45578w.clear();
            } catch (Throwable th) {
                try {
                    this.f45573r.release();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m27441c(int i) {
        long j = this.f45565j;
        int i2 = this.f45557b;
        if (j != i2) {
            this.f45565j = i2;
            if (Build.VERSION.SDK_INT >= 19 && this.f45573r != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("video-bitrate", this.f45557b * 1024);
                this.f45573r.setParameters(bundle);
            }
        }
    }

    /* renamed from: d */
    private void m27439d() {
        if (Build.VERSION.SDK_INT >= 19 && this.f45573r != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.f45573r.setParameters(bundle);
        }
    }
}
