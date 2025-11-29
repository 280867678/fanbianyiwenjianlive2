package tencent.p741x4;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import tencent.p494p5.C4275g;
import tencent.p494p5.MediaCodecAdapter;
import tencent.p494p5.MediaCodecInfo;
import tencent.p494p5.MediaCodecRenderer;
import tencent.p494p5.MediaCodecSelector;
import tencent.p494p5.MediaCodecUtil;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p679v4.PlaybackParameters;
import tencent.p679v4.Renderer;
import tencent.p679v4.RendererConfiguration;
import tencent.p741x4.AudioRendererEventListener;
import tencent.p741x4.AudioSink;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;
import tencent.p774y6.MediaClock;
import tencent.p774y6.MimeTypes;
import tencent.p803z4.DecoderCounters;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p803z4.DecoderReuseEvaluation;

/* renamed from: tencent.x4.c0 */
/* loaded from: classes.dex */
public class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {

    /* renamed from: R0 */
    public final Context f24917R0;

    /* renamed from: S0 */
    public final AudioRendererEventListener.C6707a f24918S0;

    /* renamed from: T0 */
    public final AudioSink f24919T0;

    /* renamed from: U0 */
    public int f24920U0;

    /* renamed from: V0 */
    public boolean f24921V0;

    /* renamed from: W0 */
    public Format f24922W0;

    /* renamed from: X0 */
    public long f24923X0;

    /* renamed from: Y0 */
    public boolean f24924Y0;

    /* renamed from: Z0 */
    public boolean f24925Z0;

    /* renamed from: a1 */
    public boolean f24926a1;

    /* renamed from: b1 */
    public Renderer.AbstractC5763a f24927b1;

    /* compiled from: MediaCodecAudioRenderer.java */
    /* renamed from: tencent.x4.c0$b */
    /* loaded from: classes.dex */
    public final class C6687b implements AudioSink.AbstractC6710c {
        public C6687b(C6686a aVar) {
        }

        /* renamed from: a */
        public void m1453a(final Exception exc) {
            Log.m585b("MediaCodecAudioRenderer", "Audio sink error", exc);
            final AudioRendererEventListener.C6707a aVar = MediaCodecAudioRenderer.this.f24918S0;
            Handler handler = aVar.f25055a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tencent.x4.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.C6707a aVar2 = AudioRendererEventListener.C6707a.this;
                        Exception exc2 = exc;
                        AudioRendererEventListener sVar = aVar2.f25056b;
                        int i = C6958m0.f26345a;
                        sVar.onAudioSinkError(exc2);
                    }
                });
            }
        }
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector vVar, boolean z, Handler handler, AudioRendererEventListener sVar, AudioSink tVar) {
        super(1, MediaCodecAdapter.AbstractC4285b.f17010a, vVar, z, 44100.0f);
        this.f24917R0 = context.getApplicationContext();
        this.f24919T0 = tVar;
        this.f24918S0 = new AudioRendererEventListener.C6707a(handler, sVar);
        tVar.mo1379m(new C6687b(null));
    }

    @Override // tencent.p494p5.MediaCodecRenderer, tencent.p679v4.BaseRenderer
    /* renamed from: B */
    public void mo176B() {
        this.f24926a1 = true;
        try {
            this.f24919T0.flush();
            try {
                super.mo176B();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo176B();
                throw th;
            } finally {
            }
        }
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: C */
    public void mo175C(boolean z, boolean z2) {
        final DecoderCounters dVar = new DecoderCounters();
        this.f17035M0 = dVar;
        final AudioRendererEventListener.C6707a aVar = this.f24918S0;
        Handler handler = aVar.f25055a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: tencent.x4.j
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRendererEventListener.C6707a aVar2 = AudioRendererEventListener.C6707a.this;
                    DecoderCounters dVar2 = dVar;
                    AudioRendererEventListener sVar = aVar2.f25056b;
                    int i = C6958m0.f26345a;
                    sVar.onAudioEnabled(dVar2);
                }
            });
        }
        RendererConfiguration u1Var = this.f21879c;
        Objects.requireNonNull(u1Var);
        if (u1Var.f22053a) {
            this.f24919T0.mo1387e();
        } else {
            this.f24919T0.mo1380l();
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer, tencent.p679v4.BaseRenderer
    /* renamed from: D */
    public void mo174D(long j, boolean z) {
        super.mo174D(j, z);
        this.f24919T0.flush();
        this.f24923X0 = j;
        this.f24924Y0 = true;
        this.f24925Z0 = true;
    }

    /* renamed from: D0 */
    public final int m1459D0(MediaCodecInfo tVar, Format y0Var) {
        int i;
        if (!"OMX.google.raw.decoder".equals(tVar.f17011a) || (i = C6958m0.f26345a) >= 24 || (i == 23 && C6958m0.m643J(this.f24917R0))) {
            return y0Var.f22206m;
        }
        return -1;
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: E */
    public void mo172E() {
        try {
            m5003M();
            m4989o0();
            m4985u0(null);
        } finally {
            if (this.f24926a1) {
                this.f24926a1 = false;
                this.f24919T0.reset();
            }
        }
    }

    /* renamed from: E0 */
    public final void m1458E0() {
        long k = this.f24919T0.mo1381k(mo1457a());
        if (k != Long.MIN_VALUE) {
            if (!this.f24925Z0) {
                k = Math.max(this.f24923X0, k);
            }
            this.f24923X0 = k;
            this.f24925Z0 = false;
        }
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: F */
    public void mo170F() {
        this.f24919T0.mo1383i();
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: G */
    public void mo168G() {
        m1458E0();
        this.f24919T0.pause();
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: K */
    public DecoderReuseEvaluation mo163K(MediaCodecInfo tVar, Format y0Var, Format y0Var2) {
        DecoderReuseEvaluation c = tVar.m5014c(y0Var, y0Var2);
        int i = c.f26965e;
        if (m1459D0(tVar, y0Var2) > this.f24920U0) {
            i |= 64;
        }
        int i2 = i;
        return new DecoderReuseEvaluation(tVar.f17011a, y0Var, y0Var2, i2 != 0 ? 0 : c.f26964d, i2);
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: V */
    public float mo149V(float f, Format y0Var, Format[] y0VarArr) {
        int i = -1;
        for (Format y0Var2 : y0VarArr) {
            int i2 = y0Var2.f22219z;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1) {
            return -1.0f;
        }
        return f * i;
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: W */
    public List<MediaCodecInfo> mo148W(MediaCodecSelector vVar, Format y0Var, boolean z) {
        MediaCodecInfo d;
        String str = y0Var.f22205l;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.f24919T0.mo1389c(y0Var) && (d = MediaCodecUtil.m4978d("audio/raw", false, false)) != null) {
            return Collections.singletonList(d);
        }
        List<MediaCodecInfo> a = vVar.mo4982a(str, z, false);
        Pattern pattern = MediaCodecUtil.f17093a;
        ArrayList arrayList = new ArrayList(a);
        MediaCodecUtil.m4972j(arrayList, new C4275g(y0Var));
        if ("audio/eac3-joc".equals(str)) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.addAll(vVar.mo4982a("audio/eac3", z, false));
            arrayList = arrayList2;
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010c  */
    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p494p5.MediaCodecAdapter.C4284a mo147Y(tencent.p494p5.MediaCodecInfo r13, tencent.p679v4.Format r14, android.media.MediaCrypto r15, float r16) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.MediaCodecAudioRenderer.mo147Y(tencent.p5.t, tencent.v4.y0, android.media.MediaCrypto, float):tencent.p5.r$a");
    }

    @Override // tencent.p494p5.MediaCodecRenderer, tencent.p679v4.Renderer
    /* renamed from: a */
    public boolean mo1457a() {
        return this.f17028F0 && this.f24919T0.mo1391a();
    }

    @Override // tencent.p774y6.MediaClock
    /* renamed from: b */
    public PlaybackParameters mo580b() {
        return this.f24919T0.mo1390b();
    }

    @Override // tencent.p774y6.MediaClock
    /* renamed from: d */
    public void mo579d(PlaybackParameters m1Var) {
        this.f24919T0.mo1388d(m1Var);
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: d0 */
    public void mo145d0(final Exception exc) {
        Log.m585b("MediaCodecAudioRenderer", "Audio codec error", exc);
        final AudioRendererEventListener.C6707a aVar = this.f24918S0;
        Handler handler = aVar.f25055a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: tencent.x4.c
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRendererEventListener.C6707a aVar2 = AudioRendererEventListener.C6707a.this;
                    Exception exc2 = exc;
                    AudioRendererEventListener sVar = aVar2.f25056b;
                    int i = C6958m0.f26345a;
                    sVar.onAudioCodecError(exc2);
                }
            });
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: e0 */
    public void mo144e0(final String str, final long j, final long j2) {
        final AudioRendererEventListener.C6707a aVar = this.f24918S0;
        Handler handler = aVar.f25055a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: tencent.x4.f
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRendererEventListener.C6707a aVar2 = AudioRendererEventListener.C6707a.this;
                    String str2 = str;
                    long j3 = j;
                    long j4 = j2;
                    AudioRendererEventListener sVar = aVar2.f25056b;
                    int i = C6958m0.f26345a;
                    sVar.onAudioDecoderInitialized(str2, j3, j4);
                }
            });
        }
    }

    @Override // tencent.p679v4.Renderer, tencent.p679v4.RendererCapabilities
    /* renamed from: f */
    public String mo143f() {
        return "MediaCodecAudioRenderer";
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: f0 */
    public void mo142f0(final String str) {
        final AudioRendererEventListener.C6707a aVar = this.f24918S0;
        Handler handler = aVar.f25055a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: tencent.x4.g
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRendererEventListener.C6707a aVar2 = AudioRendererEventListener.C6707a.this;
                    String str2 = str;
                    AudioRendererEventListener sVar = aVar2.f25056b;
                    int i = C6958m0.f26345a;
                    sVar.onAudioDecoderReleased(str2);
                }
            });
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer, tencent.p679v4.Renderer
    /* renamed from: g */
    public boolean mo141g() {
        return this.f24919T0.mo1385g() || super.mo141g();
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: g0 */
    public DecoderReuseEvaluation mo140g0(FormatHolder z0Var) {
        final DecoderReuseEvaluation g0 = super.mo140g0(z0Var);
        final AudioRendererEventListener.C6707a aVar = this.f24918S0;
        final Format y0Var = z0Var.f22260b;
        Handler handler = aVar.f25055a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: tencent.x4.e
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRendererEventListener.C6707a aVar2 = AudioRendererEventListener.C6707a.this;
                    Format y0Var2 = y0Var;
                    DecoderReuseEvaluation gVar = g0;
                    AudioRendererEventListener sVar = aVar2.f25056b;
                    int i = C6958m0.f26345a;
                    sVar.onAudioInputFormatChanged(y0Var2);
                    aVar2.f25056b.onAudioInputFormatChanged(y0Var2, gVar);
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
        Format y0Var2 = this.f24922W0;
        int[] iArr = null;
        if (y0Var2 != null) {
            y0Var = y0Var2;
        } else if (this.f17043S != null) {
            if ("audio/raw".equals(y0Var.f22205l)) {
                i = y0Var.f22188A;
            } else if (C6958m0.f26345a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = C6958m0.m606w(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                i = "audio/raw".equals(y0Var.f22205l) ? y0Var.f22188A : 2;
            }
            Format.C5784b bVar = new Format.C5784b();
            bVar.f22234k = "audio/raw";
            bVar.f22249z = i;
            bVar.f22220A = y0Var.f22189B;
            bVar.f22221B = y0Var.f22190C;
            bVar.f22247x = mediaFormat.getInteger("channel-count");
            bVar.f22248y = mediaFormat.getInteger("sample-rate");
            Format a = bVar.m2579a();
            if (this.f24921V0 && a.f22218y == 6 && (i2 = y0Var.f22218y) < 6) {
                iArr = new int[i2];
                for (int i3 = 0; i3 < y0Var.f22218y; i3++) {
                    iArr[i3] = i3;
                }
            }
            y0Var = a;
        }
        try {
            this.f24919T0.mo1376p(y0Var, 0, iArr);
        } catch (AudioSink.C6708a e) {
            throw m2800z(e, e.format, false);
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: j0 */
    public void mo137j0() {
        this.f24919T0.mo1373s();
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: k0 */
    public void mo136k0(DecoderInputBuffer fVar) {
        if (this.f24924Y0 && !fVar.m378k()) {
            if (Math.abs(fVar.f26957e - this.f24923X0) > 500000) {
                this.f24923X0 = fVar.f26957e;
            }
            this.f24924Y0 = false;
        }
    }

    @Override // tencent.p679v4.BaseRenderer, tencent.p679v4.PlayerMessage.AbstractC5758b
    /* renamed from: m */
    public void mo135m(int i, Object obj) {
        if (i == 2) {
            this.f24919T0.mo1372t(((Float) obj).floatValue());
        } else if (i == 3) {
            this.f24919T0.mo1378n((AudioAttributes) obj);
        } else if (i != 5) {
            switch (i) {
                case UMErrorCode.E_UM_BE_SAVE_FAILED /* 101 */:
                    this.f24919T0.mo1375q(((Boolean) obj).booleanValue());
                    return;
                case 102:
                    this.f24919T0.mo1384h(((Integer) obj).intValue());
                    return;
                case 103:
                    this.f24927b1 = (Renderer.AbstractC5763a) obj;
                    return;
                default:
                    return;
            }
        } else {
            this.f24919T0.mo1374r((AuxEffectInfo) obj);
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: m0 */
    public boolean mo134m0(long j, long j2, MediaCodecAdapter rVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format y0Var) {
        Objects.requireNonNull(byteBuffer);
        if (this.f24922W0 != null && (i2 & 2) != 0) {
            Objects.requireNonNull(rVar);
            rVar.mo4963c(i, false);
            return true;
        } else if (z) {
            if (rVar != null) {
                rVar.mo4963c(i, false);
            }
            this.f17035M0.f26948f += i3;
            this.f24919T0.mo1373s();
            return true;
        } else {
            try {
                if (!this.f24919T0.mo1382j(byteBuffer, j3, i3)) {
                    return false;
                }
                if (rVar != null) {
                    rVar.mo4963c(i, false);
                }
                this.f17035M0.f26947e += i3;
                return true;
            } catch (AudioSink.C6709b e) {
                throw m2800z(e, e.format, e.isRecoverable);
            } catch (AudioSink.C6712e e2) {
                throw m2800z(e2, y0Var, e2.isRecoverable);
            }
        }
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: p0 */
    public void mo1456p0() {
        try {
            this.f24919T0.mo1386f();
        } catch (AudioSink.C6712e e) {
            throw m2800z(e, e.format, e.isRecoverable);
        }
    }

    @Override // tencent.p679v4.BaseRenderer, tencent.p679v4.Renderer
    /* renamed from: u */
    public MediaClock mo1455u() {
        return this;
    }

    @Override // tencent.p774y6.MediaClock
    /* renamed from: w */
    public long mo578w() {
        if (this.f21881e == 2) {
            m1458E0();
        }
        return this.f24923X0;
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: x0 */
    public boolean mo1454x0(Format y0Var) {
        return this.f24919T0.mo1389c(y0Var);
    }

    @Override // tencent.p494p5.MediaCodecRenderer
    /* renamed from: y0 */
    public int mo130y0(MediaCodecSelector vVar, Format y0Var) {
        if (!MimeTypes.m567k(y0Var.f22205l)) {
            return 0;
        }
        int i = C6958m0.f26345a >= 21 ? 32 : 0;
        boolean z = y0Var.f22192O != null;
        boolean z0 = MediaCodecRenderer.m4983z0(y0Var);
        if (z0 && this.f24919T0.mo1389c(y0Var) && (!z || MediaCodecUtil.m4978d("audio/raw", false, false) != null)) {
            return i | 12;
        }
        if ("audio/raw".equals(y0Var.f22205l) && !this.f24919T0.mo1389c(y0Var)) {
            return 1;
        }
        AudioSink tVar = this.f24919T0;
        int i2 = y0Var.f22218y;
        int i3 = y0Var.f22219z;
        Format.C5784b bVar = new Format.C5784b();
        bVar.f22234k = "audio/raw";
        bVar.f22247x = i2;
        bVar.f22248y = i3;
        bVar.f22249z = 2;
        if (!tVar.mo1389c(bVar.m2579a())) {
            return 1;
        }
        List<MediaCodecInfo> W = mo148W(vVar, y0Var, false);
        if (W.isEmpty()) {
            return 1;
        }
        if (!z0) {
            return 2;
        }
        MediaCodecInfo tVar2 = W.get(0);
        boolean e = tVar2.m5012e(y0Var);
        return ((!e || !tVar2.m5011f(y0Var)) ? 8 : 16) | (e ? 4 : 3) | i;
    }
}
