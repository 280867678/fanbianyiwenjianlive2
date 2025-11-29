package tencent.p805z6;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import tencent.p494p5.C4275g;
import tencent.p494p5.MediaCodecAdapter;
import tencent.p494p5.MediaCodecDecoderException;
import tencent.p494p5.MediaCodecInfo;
import tencent.p494p5.MediaCodecRenderer;
import tencent.p494p5.MediaCodecSelector;
import tencent.p494p5.MediaCodecUtil;
import tencent.p583s1.outline;
import tencent.p679v4.ExoPlaybackException;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p679v4.RendererConfiguration;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tencent.p803z4.DecoderCounters;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p803z4.DecoderReuseEvaluation;
import tencent.p805z6.VideoFrameReleaseHelper;
import tencent.p805z6.VideoRendererEventListener;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: tencent.z6.s */
/* loaded from: classes.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer {

    /* renamed from: A1 */
    public static final int[] f27309A1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: B1 */
    public static boolean f27310B1;

    /* renamed from: C1 */
    public static boolean f27311C1;

    /* renamed from: R0 */
    public final Context f27312R0;

    /* renamed from: S0 */
    public final VideoFrameReleaseHelper f27313S0;

    /* renamed from: T0 */
    public final VideoRendererEventListener.C7192a f27314T0;

    /* renamed from: U0 */
    public final long f27315U0;

    /* renamed from: V0 */
    public final int f27316V0;

    /* renamed from: X0 */
    public C7185a f27318X0;

    /* renamed from: Y0 */
    public boolean f27319Y0;

    /* renamed from: Z0 */
    public boolean f27320Z0;

    /* renamed from: a1 */
    public Surface f27321a1;

    /* renamed from: b1 */
    public DummySurface f27322b1;

    /* renamed from: c1 */
    public boolean f27323c1;

    /* renamed from: e1 */
    public boolean f27325e1;

    /* renamed from: f1 */
    public boolean f27326f1;

    /* renamed from: g1 */
    public boolean f27327g1;

    /* renamed from: h1 */
    public long f27328h1;

    /* renamed from: j1 */
    public long f27330j1;

    /* renamed from: k1 */
    public int f27331k1;

    /* renamed from: l1 */
    public int f27332l1;

    /* renamed from: m1 */
    public int f27333m1;

    /* renamed from: n1 */
    public long f27334n1;

    /* renamed from: o1 */
    public long f27335o1;

    /* renamed from: p1 */
    public long f27336p1;

    /* renamed from: q1 */
    public int f27337q1;

    /* renamed from: t1 */
    public int f27340t1;

    /* renamed from: w1 */
    public boolean f27343w1;

    /* renamed from: y1 */
    public C7186b f27345y1;

    /* renamed from: z1 */
    public VideoFrameMetadataListener f27346z1;

    /* renamed from: W0 */
    public final boolean f27317W0 = "NVIDIA".equals(C6958m0.f26347c);

    /* renamed from: i1 */
    public long f27329i1 = -9223372036854775807L;

    /* renamed from: r1 */
    public int f27338r1 = -1;

    /* renamed from: s1 */
    public int f27339s1 = -1;

    /* renamed from: u1 */
    public float f27341u1 = -1.0f;

    /* renamed from: d1 */
    public int f27324d1 = 1;

    /* renamed from: x1 */
    public int f27344x1 = 0;

    /* renamed from: v1 */
    public VideoSize f27342v1 = null;

    /* compiled from: MediaCodecVideoRenderer.java */
    /* renamed from: tencent.z6.s$a */
    /* loaded from: classes.dex */
    public static final class C7185a {

        /* renamed from: a */
        public final int f27347a;

        /* renamed from: b */
        public final int f27348b;

        /* renamed from: c */
        public final int f27349c;

        public C7185a(int i, int i2, int i3) {
            this.f27347a = i;
            this.f27348b = i2;
            this.f27349c = i3;
        }
    }

    /* compiled from: MediaCodecVideoRenderer.java */
    /* renamed from: tencent.z6.s$b */
    /* loaded from: classes.dex */
    public final class C7186b implements MediaCodecAdapter.AbstractC4286c, Handler.Callback {

        /* renamed from: a */
        public final Handler f27350a;

        public C7186b(MediaCodecAdapter rVar) {
            Handler m = C6958m0.m616m(this);
            this.f27350a = m;
            rVar.mo4964b(this, m);
        }

        /* renamed from: a */
        public final void m129a(long j) {
            MediaCodecVideoRenderer sVar = MediaCodecVideoRenderer.this;
            if (this == sVar.f27345y1) {
                if (j == RecyclerView.FOREVER_NS) {
                    sVar.f17030H0 = true;
                    return;
                }
                try {
                    sVar.m158N0(j);
                } catch (ExoPlaybackException e) {
                    MediaCodecVideoRenderer.this.f17034L0 = e;
                }
            }
        }

        /* renamed from: b */
        public void m128b(MediaCodecAdapter rVar, long j, long j2) {
            if (C6958m0.f26345a < 30) {
                this.f27350a.sendMessageAtFrontOfQueue(Message.obtain(this.f27350a, 0, (int) (j >> 32), (int) j));
                return;
            }
            m129a(j);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m129a((C6958m0.m629X(message.arg1) << 32) | C6958m0.m629X(message.arg2));
            return true;
        }
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector vVar, long j, boolean z, Handler handler, VideoRendererEventListener yVar, int i) {
        super(2, MediaCodecAdapter.AbstractC4285b.f17010a, vVar, z, 30.0f);
        this.f27315U0 = j;
        this.f27316V0 = i;
        Context applicationContext = context.getApplicationContext();
        this.f27312R0 = applicationContext;
        this.f27313S0 = new VideoFrameReleaseHelper(applicationContext);
        this.f27314T0 = new VideoRendererEventListener.C7192a(handler, yVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: F0 */
    public static int m169F0(MediaCodecInfo tVar, String str, int i, int i2) {
        char c;
        int i3;
        if (!(i == -1 || i2 == -1)) {
            str.hashCode();
            int i4 = 4;
            switch (str.hashCode()) {
                case -1851077871:
                    if (str.equals("video/dolby-vision")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1664118616:
                    if (str.equals("video/3gpp")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1662541442:
                    if (str.equals("video/hevc")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1187890754:
                    if (str.equals("video/mp4v-es")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1599127256:
                    if (str.equals("video/x-vnd.on2.vp8")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 4:
                    String str2 = C6958m0.f26348d;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(C6958m0.f26347c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !tVar.f17016f)))) {
                        i3 = C6958m0.m622g(i2, 16) * C6958m0.m622g(i, 16) * 16 * 16;
                        i4 = 2;
                        break;
                    }
                    break;
                case 1:
                case 3:
                case 5:
                    i3 = i * i2;
                    i4 = 2;
                    break;
                case 2:
                case 6:
                    i3 = i * i2;
                    break;
                default:
                    return -1;
            }
            return (i3 * 3) / (i4 * 2);
        }
        return -1;
    }

    /* renamed from: G0 */
    public static List<MediaCodecInfo> m167G0(MediaCodecSelector vVar, Format y0Var, boolean z, boolean z2) {
        Pair<Integer, Integer> c;
        String str = y0Var.f22205l;
        if (str == null) {
            return Collections.emptyList();
        }
        List<MediaCodecInfo> a = vVar.mo4982a(str, z, z2);
        Pattern pattern = MediaCodecUtil.f17093a;
        ArrayList arrayList = new ArrayList(a);
        MediaCodecUtil.m4972j(arrayList, new C4275g(y0Var));
        if ("video/dolby-vision".equals(str) && (c = MediaCodecUtil.m4979c(y0Var)) != null) {
            int intValue = ((Integer) c.first).intValue();
            if (intValue == 16 || intValue == 256) {
                arrayList.addAll(vVar.mo4982a("video/hevc", z, z2));
            } else if (intValue == 512) {
                arrayList.addAll(vVar.mo4982a("video/avc", z, z2));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: H0 */
    public static int m166H0(MediaCodecInfo tVar, Format y0Var) {
        if (y0Var.f22206m == -1) {
            return m169F0(tVar, y0Var.f22205l, y0Var.f22210q, y0Var.f22211r);
        }
        int size = y0Var.f22207n.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += y0Var.f22207n.get(i2).length;
        }
        return y0Var.f22206m + i;
    }

    /* renamed from: I0 */
    public static boolean m165I0(long j) {
        return j < -30000;
    }

    @Override // tencent.p494p5.MediaCodecRenderer, tencent.p679v4.BaseRenderer
    /* renamed from: B */
    public void mo176B() {
        this.f27342v1 = null;
        m173D0();
        this.f27323c1 = false;
        VideoFrameReleaseHelper wVar = this.f27313S0;
        VideoFrameReleaseHelper.AbstractC7187a aVar = wVar.f27352b;
        if (aVar != null) {
            aVar.mo119b();
            VideoFrameReleaseHelper.Choreographer$FrameCallbackC7191d dVar = wVar.f27353c;
            Objects.requireNonNull(dVar);
            dVar.f27372b.sendEmptyMessage(2);
        }
        this.f27345y1 = null;
        try {
            super.mo176B();
            final VideoRendererEventListener.C7192a aVar2 = this.f27314T0;
            final DecoderCounters dVar2 = this.f17035M0;
            Objects.requireNonNull(aVar2);
            synchronized (dVar2) {
            }
            Handler handler = aVar2.f27376a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tencent.z6.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.C7192a aVar3 = VideoRendererEventListener.C7192a.this;
                        DecoderCounters dVar3 = dVar2;
                        Objects.requireNonNull(aVar3);
                        synchronized (dVar3) {
                        }
                        VideoRendererEventListener yVar = aVar3.f27377b;
                        int i = C6958m0.f26345a;
                        yVar.onVideoDisabled(dVar3);
                    }
                });
            }
        } catch (Throwable th) {
            final VideoRendererEventListener.C7192a aVar3 = this.f27314T0;
            final DecoderCounters dVar3 = this.f17035M0;
            Objects.requireNonNull(aVar3);
            synchronized (dVar3) {
                Handler handler2 = aVar3.f27376a;
                if (handler2 != null) {
                    handler2.post(new Runnable() { // from class: tencent.z6.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            VideoRendererEventListener.C7192a aVar32 = VideoRendererEventListener.C7192a.this;
                            DecoderCounters dVar32 = dVar3;
                            Objects.requireNonNull(aVar32);
                            synchronized (dVar32) {
                            }
                            VideoRendererEventListener yVar = aVar32.f27377b;
                            int i = C6958m0.f26345a;
                            yVar.onVideoDisabled(dVar32);
                        }
                    });
                }
                throw th;
            }
        }
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: C */
    public void mo175C(boolean z, boolean z2) {
        this.f17035M0 = new DecoderCounters();
        RendererConfiguration u1Var = this.f21879c;
        Objects.requireNonNull(u1Var);
        boolean z3 = u1Var.f22053a;
        C5817h0.m2426r(!z3 || this.f27344x1 != 0);
        if (this.f27343w1 != z3) {
            this.f27343w1 = z3;
            m4989o0();
        }
        final VideoRendererEventListener.C7192a aVar = this.f27314T0;
        final DecoderCounters dVar = this.f17035M0;
        Handler handler = aVar.f27376a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: tencent.z6.e
                @Override // java.lang.Runnable
                public final void run() {
                    VideoRendererEventListener.C7192a aVar2 = VideoRendererEventListener.C7192a.this;
                    DecoderCounters dVar2 = dVar;
                    VideoRendererEventListener yVar = aVar2.f27377b;
                    int i = C6958m0.f26345a;
                    yVar.onVideoEnabled(dVar2);
                }
            });
        }
        VideoFrameReleaseHelper wVar = this.f27313S0;
        if (wVar.f27352b != null) {
            VideoFrameReleaseHelper.Choreographer$FrameCallbackC7191d dVar2 = wVar.f27353c;
            Objects.requireNonNull(dVar2);
            dVar2.f27372b.sendEmptyMessage(1);
            wVar.f27352b.mo120a(new C7170a(wVar));
        }
        this.f27326f1 = z2;
        this.f27327g1 = false;
    }

    @Override // tencent.p494p5.MediaCodecRenderer, tencent.p679v4.BaseRenderer
    /* renamed from: D */
    public void mo174D(long j, boolean z) {
        super.mo174D(j, z);
        m173D0();
        this.f27313S0.m124b();
        this.f27334n1 = -9223372036854775807L;
        this.f27328h1 = -9223372036854775807L;
        this.f27332l1 = 0;
        if (z) {
            m155Q0();
        } else {
            this.f27329i1 = -9223372036854775807L;
        }
    }

    /* renamed from: D0 */
    public final void m173D0() {
        MediaCodecAdapter rVar;
        this.f27325e1 = false;
        if (C6958m0.f26345a >= 23 && this.f27343w1 && (rVar = this.f17043S) != null) {
            this.f27345y1 = new C7186b(rVar);
        }
    }

    @Override // tencent.p679v4.BaseRenderer
    @TargetApi(17)
    /* renamed from: E */
    public void mo172E() {
        try {
            m5003M();
            m4989o0();
            m4985u0(null);
        } finally {
            DummySurface oVar = this.f27322b1;
            if (oVar != null) {
                if (this.f27321a1 == oVar) {
                    this.f27321a1 = null;
                }
                oVar.release();
                this.f27322b1 = null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x07e3, code lost:
        if (r1.equals("NX573J") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x0848, code lost:
        if (r1.equals("AFTN") == false) goto L471;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008c A[FALL_THROUGH] */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m171E0(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 3076
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p805z6.MediaCodecVideoRenderer.m171E0(java.lang.String):boolean");
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: F */
    public void mo170F() {
        this.f27331k1 = 0;
        this.f27330j1 = SystemClock.elapsedRealtime();
        this.f27335o1 = SystemClock.elapsedRealtime() * 1000;
        this.f27336p1 = 0L;
        this.f27337q1 = 0;
        VideoFrameReleaseHelper wVar = this.f27313S0;
        wVar.f27354d = true;
        wVar.m124b();
        wVar.m121e(false);
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: G */
    public void mo168G() {
        this.f27329i1 = -9223372036854775807L;
        m164J0();
        final int i = this.f27337q1;
        if (i != 0) {
            final VideoRendererEventListener.C7192a aVar = this.f27314T0;
            final long j = this.f27336p1;
            Handler handler = aVar.f27376a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tencent.z6.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.C7192a aVar2 = VideoRendererEventListener.C7192a.this;
                        long j2 = j;
                        int i2 = i;
                        VideoRendererEventListener yVar = aVar2.f27377b;
                        int i3 = C6958m0.f26345a;
                        yVar.onVideoFrameProcessingOffset(j2, i2);
                    }
                });
            }
            this.f27336p1 = 0L;
            this.f27337q1 = 0;
        }
        VideoFrameReleaseHelper wVar = this.f27313S0;
        wVar.f27354d = false;
        wVar.m125a();
    }

    /* renamed from: J0 */
    public final void m164J0() {
        if (this.f27331k1 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            final long j = elapsedRealtime - this.f27330j1;
            final VideoRendererEventListener.C7192a aVar = this.f27314T0;
            final int i = this.f27331k1;
            Handler handler = aVar.f27376a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tencent.z6.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.C7192a aVar2 = VideoRendererEventListener.C7192a.this;
                        int i2 = i;
                        long j2 = j;
                        VideoRendererEventListener yVar = aVar2.f27377b;
                        int i3 = C6958m0.f26345a;
                        yVar.onDroppedFrames(i2, j2);
                    }
                });
            }
            this.f27331k1 = 0;
            this.f27330j1 = elapsedRealtime;
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: K */
    public DecoderReuseEvaluation mo163K(MediaCodecInfo tVar, Format y0Var, Format y0Var2) {
        DecoderReuseEvaluation c = tVar.m5014c(y0Var, y0Var2);
        int i = c.f26965e;
        int i2 = y0Var2.f22210q;
        C7185a aVar = this.f27318X0;
        if (i2 > aVar.f27347a || y0Var2.f22211r > aVar.f27348b) {
            i |= 256;
        }
        if (m166H0(tVar, y0Var2) > this.f27318X0.f27349c) {
            i |= 64;
        }
        int i3 = i;
        return new DecoderReuseEvaluation(tVar.f17011a, y0Var, y0Var2, i3 != 0 ? 0 : c.f26964d, i3);
    }

    /* renamed from: K0 */
    public void m162K0() {
        this.f27327g1 = true;
        if (!this.f27325e1) {
            this.f27325e1 = true;
            VideoRendererEventListener.C7192a aVar = this.f27314T0;
            Surface surface = this.f27321a1;
            if (aVar.f27376a != null) {
                aVar.f27376a.post(new RunnableC7175f(aVar, surface, SystemClock.elapsedRealtime()));
            }
            this.f27323c1 = true;
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: L */
    public MediaCodecDecoderException mo161L(Throwable th, MediaCodecInfo tVar) {
        return new MediaCodecVideoDecoderException(th, tVar, this.f27321a1);
    }

    /* renamed from: L0 */
    public final void m160L0() {
        int i = this.f27338r1;
        if (i != -1 || this.f27339s1 != -1) {
            VideoSize zVar = this.f27342v1;
            if (zVar == null || zVar.f27379a != i || zVar.f27380b != this.f27339s1 || zVar.f27381c != this.f27340t1 || zVar.f27382d != this.f27341u1) {
                VideoSize zVar2 = new VideoSize(i, this.f27339s1, this.f27340t1, this.f27341u1);
                this.f27342v1 = zVar2;
                VideoRendererEventListener.C7192a aVar = this.f27314T0;
                Handler handler = aVar.f27376a;
                if (handler != null) {
                    handler.post(new RunnableC7178i(aVar, zVar2));
                }
            }
        }
    }

    /* renamed from: M0 */
    public final void m159M0(long j, long j2, Format y0Var) {
        VideoFrameMetadataListener vVar = this.f27346z1;
        if (vVar != null) {
            vVar.mo126d(j, j2, y0Var, this.f17045U);
        }
    }

    /* renamed from: N0 */
    public void m158N0(long j) {
        m5005C0(j);
        m160L0();
        this.f17035M0.f26947e++;
        m162K0();
        super.mo138i0(j);
        if (!this.f27343w1) {
            this.f27333m1--;
        }
    }

    /* renamed from: O0 */
    public void m157O0(MediaCodecAdapter rVar, int i) {
        m160L0();
        C5817h0.m2466d("releaseOutputBuffer");
        rVar.mo4963c(i, true);
        C5817h0.m2519E();
        this.f27335o1 = SystemClock.elapsedRealtime() * 1000;
        this.f17035M0.f26947e++;
        this.f27332l1 = 0;
        m162K0();
    }

    /* renamed from: P0 */
    public void m156P0(MediaCodecAdapter rVar, int i, long j) {
        m160L0();
        C5817h0.m2466d("releaseOutputBuffer");
        rVar.mo4954l(i, j);
        C5817h0.m2519E();
        this.f27335o1 = SystemClock.elapsedRealtime() * 1000;
        this.f17035M0.f26947e++;
        this.f27332l1 = 0;
        m162K0();
    }

    /* renamed from: Q0 */
    public final void m155Q0() {
        this.f27329i1 = this.f27315U0 > 0 ? SystemClock.elapsedRealtime() + this.f27315U0 : -9223372036854775807L;
    }

    /* renamed from: R0 */
    public final boolean m154R0(MediaCodecInfo tVar) {
        return C6958m0.f26345a >= 23 && !this.f27343w1 && !m171E0(tVar.f17011a) && (!tVar.f17016f || DummySurface.m185b(this.f27312R0));
    }

    /* renamed from: S0 */
    public void m153S0(MediaCodecAdapter rVar, int i) {
        C5817h0.m2466d("skipVideoBuffer");
        rVar.mo4963c(i, false);
        C5817h0.m2519E();
        this.f17035M0.f26948f++;
    }

    /* renamed from: T0 */
    public void m152T0(int i) {
        DecoderCounters dVar = this.f17035M0;
        dVar.f26949g += i;
        this.f27331k1 += i;
        int i2 = this.f27332l1 + i;
        this.f27332l1 = i2;
        dVar.f26950h = Math.max(i2, dVar.f26950h);
        int i3 = this.f27316V0;
        if (i3 > 0 && this.f27331k1 >= i3) {
            m164J0();
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: U */
    public boolean mo151U() {
        return this.f27343w1 && C6958m0.f26345a < 23;
    }

    /* renamed from: U0 */
    public void m150U0(long j) {
        DecoderCounters dVar = this.f17035M0;
        dVar.f26952j += j;
        dVar.f26953k++;
        this.f27336p1 += j;
        this.f27337q1++;
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: V */
    public float mo149V(float f, Format y0Var, Format[] y0VarArr) {
        float f2 = -1.0f;
        for (Format y0Var2 : y0VarArr) {
            float f3 = y0Var2.f22212s;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: W */
    public List<MediaCodecInfo> mo148W(MediaCodecSelector vVar, Format y0Var, boolean z) {
        return m167G0(vVar, y0Var, z, this.f27343w1);
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    @TargetApi(17)
    /* renamed from: Y */
    public MediaCodecAdapter.C4284a mo147Y(MediaCodecInfo tVar, Format y0Var, MediaCrypto mediaCrypto, float f) {
        C7185a aVar;
        boolean z;
        Pair<Integer, Integer> c;
        String str;
        String str2;
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int F0;
        DummySurface oVar = this.f27322b1;
        if (!(oVar == null || oVar.f27285a == tVar.f17016f)) {
            oVar.release();
            this.f27322b1 = null;
        }
        String str3 = tVar.f17013c;
        Format[] y0VarArr = this.f21883g;
        Objects.requireNonNull(y0VarArr);
        int i = y0Var.f22210q;
        int i2 = y0Var.f22211r;
        int H0 = m166H0(tVar, y0Var);
        if (y0VarArr.length == 1) {
            if (!(H0 == -1 || (F0 = m169F0(tVar, y0Var.f22205l, y0Var.f22210q, y0Var.f22211r)) == -1)) {
                H0 = Math.min((int) (H0 * 1.5f), F0);
            }
            aVar = new C7185a(i, i2, H0);
        } else {
            int length = y0VarArr.length;
            boolean z2 = false;
            for (int i3 = 0; i3 < length; i3++) {
                Format y0Var2 = y0VarArr[i3];
                if (y0Var.f22217x != null && y0Var2.f22217x == null) {
                    Format.C5784b a = y0Var2.m2584a();
                    a.f22246w = y0Var.f22217x;
                    y0Var2 = a.m2579a();
                }
                if (tVar.m5014c(y0Var, y0Var2).f26964d != 0) {
                    int i4 = y0Var2.f22210q;
                    z2 |= i4 == -1 || y0Var2.f22211r == -1;
                    i = Math.max(i, i4);
                    i2 = Math.max(i2, y0Var2.f22211r);
                    H0 = Math.max(H0, m166H0(tVar, y0Var2));
                }
            }
            if (z2) {
                String str4 = "x";
                String str5 = "MediaCodecVideoRenderer";
                Log.w(str5, outline.m3607q(66, "Resolutions unknown. Codec max resolution: ", i, str4, i2));
                int i5 = y0Var.f22211r;
                int i6 = y0Var.f22210q;
                boolean z3 = i5 > i6;
                int i7 = z3 ? i5 : i6;
                if (z3) {
                    i5 = i6;
                }
                float f2 = i5 / i7;
                int[] iArr = f27309A1;
                int length2 = iArr.length;
                int i8 = 0;
                while (i8 < length2) {
                    length2 = length2;
                    int i9 = iArr[i8];
                    iArr = iArr;
                    int i10 = (int) (i9 * f2);
                    if (i9 <= i7 || i10 <= i5) {
                        break;
                    }
                    i5 = i5;
                    f2 = f2;
                    if (C6958m0.f26345a >= 21) {
                        int i11 = z3 ? i10 : i9;
                        if (!z3) {
                            i9 = i10;
                        }
                        MediaCodecInfo.CodecCapabilities codecCapabilities = tVar.f17014d;
                        point = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? null : tencent.p494p5.MediaCodecInfo.m5016a(videoCapabilities, i11, i9);
                        str = str5;
                        str2 = str4;
                        if (tVar.m5010g(point.x, point.y, y0Var.f22212s)) {
                            break;
                        }
                        i8++;
                        str4 = str2;
                        str5 = str;
                    } else {
                        str = str5;
                        str2 = str4;
                        try {
                            int g = C6958m0.m622g(i9, 16) * 16;
                            int g2 = C6958m0.m622g(i10, 16) * 16;
                            if (g * g2 <= MediaCodecUtil.m4973i()) {
                                int i12 = z3 ? g2 : g;
                                if (!z3) {
                                    g = g2;
                                }
                                point = new Point(i12, g);
                            } else {
                                i8++;
                                str4 = str2;
                                str5 = str;
                            }
                        } catch (MediaCodecUtil.C4290c unused) {
                        }
                    }
                }
                str = str5;
                str2 = str4;
                point = null;
                if (point != null) {
                    i = Math.max(i, point.x);
                    i2 = Math.max(i2, point.y);
                    H0 = Math.max(H0, m169F0(tVar, y0Var.f22205l, i, i2));
                    Log.w(str, outline.m3607q(57, "Codec max resolution adjusted to: ", i, str2, i2));
                }
            }
            aVar = new C7185a(i, i2, H0);
        }
        this.f27318X0 = aVar;
        boolean z4 = this.f27317W0;
        int i13 = this.f27343w1 ? this.f27344x1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str3);
        mediaFormat.setInteger("width", y0Var.f22210q);
        mediaFormat.setInteger("height", y0Var.f22211r);
        C5817h0.m2456g0(mediaFormat, y0Var.f22207n);
        float f3 = y0Var.f22212s;
        if (f3 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f3);
        }
        C5817h0.m2489T(mediaFormat, "rotation-degrees", y0Var.f22213t);
        ColorInfo mVar = y0Var.f22217x;
        if (mVar != null) {
            C5817h0.m2489T(mediaFormat, "color-transfer", mVar.f27279c);
            C5817h0.m2489T(mediaFormat, "color-standard", mVar.f27277a);
            C5817h0.m2489T(mediaFormat, "color-range", mVar.f27278b);
            byte[] bArr = mVar.f27280d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(y0Var.f22205l) && (c = MediaCodecUtil.m4979c(y0Var)) != null) {
            C5817h0.m2489T(mediaFormat, "profile", ((Integer) c.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.f27347a);
        mediaFormat.setInteger("max-height", aVar.f27348b);
        C5817h0.m2489T(mediaFormat, "max-input-size", aVar.f27349c);
        if (C6958m0.f26345a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z4) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i13 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i13);
        }
        if (this.f27321a1 == null) {
            if (m154R0(tVar)) {
                if (this.f27322b1 == null) {
                    this.f27322b1 = DummySurface.m184c(this.f27312R0, tVar.f17016f);
                }
                this.f27321a1 = this.f27322b1;
            } else {
                throw new IllegalStateException();
            }
        }
        return new MediaCodecAdapter.C4284a(tVar, mediaFormat, y0Var, this.f27321a1, mediaCrypto, 0);
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    @TargetApi(29)
    /* renamed from: Z */
    public void mo146Z(DecoderInputBuffer fVar) {
        if (this.f27320Z0) {
            ByteBuffer byteBuffer = fVar.f26958f;
            Objects.requireNonNull(byteBuffer);
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && b3 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    MediaCodecAdapter rVar = this.f17043S;
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    rVar.mo4956j(bundle);
                }
            }
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: d0 */
    public void mo145d0(final Exception exc) {
        tencent.p774y6.Log.m585b("MediaCodecVideoRenderer", "Video codec error", exc);
        final VideoRendererEventListener.C7192a aVar = this.f27314T0;
        Handler handler = aVar.f27376a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: tencent.z6.d
                @Override // java.lang.Runnable
                public final void run() {
                    VideoRendererEventListener.C7192a aVar2 = VideoRendererEventListener.C7192a.this;
                    Exception exc2 = exc;
                    VideoRendererEventListener yVar = aVar2.f27377b;
                    int i = C6958m0.f26345a;
                    yVar.onVideoCodecError(exc2);
                }
            });
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: e0 */
    public void mo144e0(final String str, final long j, final long j2) {
        final VideoRendererEventListener.C7192a aVar = this.f27314T0;
        Handler handler = aVar.f27376a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: tencent.z6.h
                @Override // java.lang.Runnable
                public final void run() {
                    VideoRendererEventListener.C7192a aVar2 = VideoRendererEventListener.C7192a.this;
                    String str2 = str;
                    long j3 = j;
                    long j4 = j2;
                    VideoRendererEventListener yVar = aVar2.f27377b;
                    int i = C6958m0.f26345a;
                    yVar.onVideoDecoderInitialized(str2, j3, j4);
                }
            });
        }
        this.f27319Y0 = m171E0(str);
        tencent.p494p5.MediaCodecInfo tVar = this.f17050Z;
        Objects.requireNonNull(tVar);
        boolean z = false;
        if (C6958m0.f26345a >= 29 && "video/x-vnd.on2.vp9".equals(tVar.f17012b)) {
            MediaCodecInfo.CodecProfileLevel[] d = tVar.m5013d();
            int length = d.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (d[i].profile == 16384) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
        }
        this.f27320Z0 = z;
        if (C6958m0.f26345a >= 23 && this.f27343w1) {
            MediaCodecAdapter rVar = this.f17043S;
            Objects.requireNonNull(rVar);
            this.f27345y1 = new C7186b(rVar);
        }
    }

    @Override // tencent.p679v4.Renderer, tencent.p679v4.RendererCapabilities
    /* renamed from: f */
    public String mo143f() {
        return "MediaCodecVideoRenderer";
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: f0 */
    public void mo142f0(final String str) {
        final VideoRendererEventListener.C7192a aVar = this.f27314T0;
        Handler handler = aVar.f27376a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: tencent.z6.c
                @Override // java.lang.Runnable
                public final void run() {
                    VideoRendererEventListener.C7192a aVar2 = VideoRendererEventListener.C7192a.this;
                    String str2 = str;
                    VideoRendererEventListener yVar = aVar2.f27377b;
                    int i = C6958m0.f26345a;
                    yVar.onVideoDecoderReleased(str2);
                }
            });
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer, tencent.p679v4.Renderer
    /* renamed from: g */
    public boolean mo141g() {
        DummySurface oVar;
        if (super.mo141g() && (this.f27325e1 || (((oVar = this.f27322b1) != null && this.f27321a1 == oVar) || this.f17043S == null || this.f27343w1))) {
            this.f27329i1 = -9223372036854775807L;
            return true;
        } else if (this.f27329i1 == -9223372036854775807L) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.f27329i1) {
                return true;
            }
            this.f27329i1 = -9223372036854775807L;
            return false;
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: g0 */
    public DecoderReuseEvaluation mo140g0(FormatHolder z0Var) {
        final DecoderReuseEvaluation g0 = super.mo140g0(z0Var);
        final VideoRendererEventListener.C7192a aVar = this.f27314T0;
        final Format y0Var = z0Var.f22260b;
        Handler handler = aVar.f27376a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: tencent.z6.j
                @Override // java.lang.Runnable
                public final void run() {
                    VideoRendererEventListener.C7192a aVar2 = VideoRendererEventListener.C7192a.this;
                    Format y0Var2 = y0Var;
                    DecoderReuseEvaluation gVar = g0;
                    VideoRendererEventListener yVar = aVar2.f27377b;
                    int i = C6958m0.f26345a;
                    yVar.onVideoInputFormatChanged(y0Var2);
                    aVar2.f27377b.onVideoInputFormatChanged(y0Var2, gVar);
                }
            });
        }
        return g0;
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: h0 */
    public void mo139h0(Format y0Var, MediaFormat mediaFormat) {
        int i;
        int i2;
        MediaCodecAdapter rVar = this.f17043S;
        if (rVar != null) {
            rVar.mo4961e(this.f27324d1);
        }
        if (this.f27343w1) {
            this.f27338r1 = y0Var.f22210q;
            this.f27339s1 = y0Var.f22211r;
        } else {
            Objects.requireNonNull(mediaFormat);
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            if (z) {
                i = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
            } else {
                i = mediaFormat.getInteger("width");
            }
            this.f27338r1 = i;
            if (z) {
                i2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
            } else {
                i2 = mediaFormat.getInteger("height");
            }
            this.f27339s1 = i2;
        }
        float f = y0Var.f22214u;
        this.f27341u1 = f;
        if (C6958m0.f26345a >= 21) {
            int i3 = y0Var.f22213t;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.f27338r1;
                this.f27338r1 = this.f27339s1;
                this.f27339s1 = i4;
                this.f27341u1 = 1.0f / f;
            }
        } else {
            this.f27340t1 = y0Var.f22213t;
        }
        VideoFrameReleaseHelper wVar = this.f27313S0;
        wVar.f27356f = y0Var.f22212s;
        FixedFrameRateEstimator pVar = wVar.f27351a;
        pVar.f27293a.m178c();
        pVar.f27294b.m178c();
        pVar.f27295c = false;
        pVar.f27296d = -9223372036854775807L;
        pVar.f27297e = 0;
        wVar.m122d();
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: i0 */
    public void mo138i0(long j) {
        super.mo138i0(j);
        if (!this.f27343w1) {
            this.f27333m1--;
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: j0 */
    public void mo137j0() {
        m173D0();
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: k0 */
    public void mo136k0(DecoderInputBuffer fVar) {
        boolean z = this.f27343w1;
        if (!z) {
            this.f27333m1++;
        }
        if (C6958m0.f26345a < 23 && z) {
            m158N0(fVar.f26957e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [android.view.Surface] */
    @Override // tencent.p679v4.BaseRenderer, tencent.p679v4.PlayerMessage.AbstractC5758b
    /* renamed from: m */
    public void mo135m(int i, Object obj) {
        VideoRendererEventListener.C7192a aVar;
        Handler handler;
        VideoRendererEventListener.C7192a aVar2;
        Handler handler2;
        int intValue;
        if (i == 1) {
            DummySurface oVar = obj instanceof Surface ? (Surface) obj : null;
            if (oVar == null) {
                DummySurface oVar2 = this.f27322b1;
                if (oVar2 != null) {
                    oVar = oVar2;
                } else {
                    tencent.p494p5.MediaCodecInfo tVar = this.f17050Z;
                    if (tVar != null && m154R0(tVar)) {
                        oVar = DummySurface.m184c(this.f27312R0, tVar.f17016f);
                        this.f27322b1 = oVar;
                    }
                }
            }
            if (this.f27321a1 != oVar) {
                this.f27321a1 = oVar;
                VideoFrameReleaseHelper wVar = this.f27313S0;
                Objects.requireNonNull(wVar);
                DummySurface oVar3 = oVar instanceof DummySurface ? null : oVar;
                if (wVar.f27355e != oVar3) {
                    wVar.m125a();
                    wVar.f27355e = oVar3;
                    wVar.m121e(true);
                }
                this.f27323c1 = false;
                int i2 = this.f21881e;
                MediaCodecAdapter rVar = this.f17043S;
                if (rVar != null) {
                    if (C6958m0.f26345a < 23 || oVar == null || this.f27319Y0) {
                        m4989o0();
                        m4993b0();
                    } else {
                        rVar.mo4958h(oVar);
                    }
                }
                if (oVar == null || oVar == this.f27322b1) {
                    this.f27342v1 = null;
                    m173D0();
                    return;
                }
                VideoSize zVar = this.f27342v1;
                if (!(zVar == null || (handler2 = (aVar2 = this.f27314T0).f27376a) == null)) {
                    handler2.post(new RunnableC7178i(aVar2, zVar));
                }
                m173D0();
                if (i2 == 2) {
                    m155Q0();
                }
            } else if (oVar != null && oVar != this.f27322b1) {
                VideoSize zVar2 = this.f27342v1;
                if (!(zVar2 == null || (handler = (aVar = this.f27314T0).f27376a) == null)) {
                    handler.post(new RunnableC7178i(aVar, zVar2));
                }
                if (this.f27323c1) {
                    VideoRendererEventListener.C7192a aVar3 = this.f27314T0;
                    Surface surface = this.f27321a1;
                    if (aVar3.f27376a != null) {
                        aVar3.f27376a.post(new RunnableC7175f(aVar3, surface, SystemClock.elapsedRealtime()));
                    }
                }
            }
        } else if (i == 4) {
            int intValue2 = ((Integer) obj).intValue();
            this.f27324d1 = intValue2;
            MediaCodecAdapter rVar2 = this.f17043S;
            if (rVar2 != null) {
                rVar2.mo4961e(intValue2);
            }
        } else if (i == 6) {
            this.f27346z1 = (VideoFrameMetadataListener) obj;
        } else if (i == 102 && this.f27344x1 != (intValue = ((Integer) obj).intValue())) {
            this.f27344x1 = intValue;
            if (this.f27343w1) {
                m4989o0();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
        if ((r8 == 0 ? false : r11.f27304g[(int) ((r8 - 1) % 15)]) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x013a, code lost:
        if ((m165I0(r5) && r23 > 100000) != false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0162  */
    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo134m0(long r28, long r30, tencent.p494p5.MediaCodecAdapter r32, java.nio.ByteBuffer r33, int r34, int r35, int r36, long r37, boolean r39, boolean r40, tencent.p679v4.Format r41) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p805z6.MediaCodecVideoRenderer.mo134m0(long, long, tencent.p5.r, java.nio.ByteBuffer, int, int, int, long, boolean, boolean, tencent.v4.y0):boolean");
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: q0 */
    public void mo133q0() {
        super.mo133q0();
        this.f27333m1 = 0;
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: w0 */
    public boolean mo132w0(tencent.p494p5.MediaCodecInfo tVar) {
        return this.f27321a1 != null || m154R0(tVar);
    }

    @Override // tencent.p494p5.MediaCodecRenderer, tencent.p679v4.Renderer
    /* renamed from: x */
    public void mo131x(float f, float f2) {
        this.f17041Q = f;
        this.f17042R = f2;
        m5007A0(this.f17044T);
        VideoFrameReleaseHelper wVar = this.f27313S0;
        wVar.f27359i = f;
        wVar.m124b();
        wVar.m121e(false);
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: y0 */
    public int mo130y0(MediaCodecSelector vVar, Format y0Var) {
        int i = 0;
        if (!MimeTypes.m565m(y0Var.f22205l)) {
            return 0;
        }
        boolean z = y0Var.f22208o != null;
        List<tencent.p494p5.MediaCodecInfo> G0 = m167G0(vVar, y0Var, z, false);
        if (z && G0.isEmpty()) {
            G0 = m167G0(vVar, y0Var, false, false);
        }
        if (G0.isEmpty()) {
            return 1;
        }
        if (!MediaCodecRenderer.m4983z0(y0Var)) {
            return 2;
        }
        tencent.p494p5.MediaCodecInfo tVar = G0.get(0);
        boolean e = tVar.m5012e(y0Var);
        int i2 = tVar.m5011f(y0Var) ? 16 : 8;
        if (e) {
            List<tencent.p494p5.MediaCodecInfo> G02 = m167G0(vVar, y0Var, z, true);
            if (!G02.isEmpty()) {
                tencent.p494p5.MediaCodecInfo tVar2 = G02.get(0);
                if (tVar2.m5012e(y0Var) && tVar2.m5011f(y0Var)) {
                    i = 32;
                }
            }
        }
        return (e ? 4 : 3) | i2 | i;
    }
}
