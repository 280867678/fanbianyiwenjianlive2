package p063c.p118i.p119a.p120a.p121b2;

import android.util.SparseArray;
import android.view.Surface;
import java.io.IOException;
import java.util.List;
import p063c.p118i.p119a.p120a.AbstractC2183m1;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.C2048j1;
import p063c.p118i.p119a.p120a.C2414p0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p124e2.C1746d;
import p063c.p118i.p119a.p120a.p124e2.C1750g;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p164o2.C2406l;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2473y;
import p063c.p118i.p182b.p183a.C2626f;

/* renamed from: c.i.a.a.b2.f1 */
/* loaded from: classes.dex */
public interface AbstractC1617f1 {

    /* renamed from: c.i.a.a.b2.f1$a */
    /* loaded from: classes.dex */
    public static final class C1618a {

        /* renamed from: a */
        public final long f7248a;

        /* renamed from: b */
        public final AbstractC2521y1 f7249b;

        /* renamed from: c */
        public final int f7250c;

        /* renamed from: d */
        public final AbstractC2198e0.C2199a f7251d;

        /* renamed from: e */
        public final long f7252e;

        /* renamed from: f */
        public final AbstractC2521y1 f7253f;

        /* renamed from: g */
        public final int f7254g;

        /* renamed from: h */
        public final AbstractC2198e0.C2199a f7255h;

        /* renamed from: i */
        public final long f7256i;

        /* renamed from: j */
        public final long f7257j;

        public C1618a(long j, AbstractC2521y1 abstractC2521y1, int i, AbstractC2198e0.C2199a c2199a, long j2, AbstractC2521y1 abstractC2521y12, int i2, AbstractC2198e0.C2199a c2199a2, long j3, long j4) {
            this.f7248a = j;
            this.f7249b = abstractC2521y1;
            this.f7250c = i;
            this.f7251d = c2199a;
            this.f7252e = j2;
            this.f7253f = abstractC2521y12;
            this.f7254g = i2;
            this.f7255h = c2199a2;
            this.f7256i = j3;
            this.f7257j = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1618a.class != obj.getClass()) {
                return false;
            }
            C1618a c1618a = (C1618a) obj;
            return this.f7248a == c1618a.f7248a && this.f7250c == c1618a.f7250c && this.f7252e == c1618a.f7252e && this.f7254g == c1618a.f7254g && this.f7256i == c1618a.f7256i && this.f7257j == c1618a.f7257j && C2626f.m13052a(this.f7249b, c1618a.f7249b) && C2626f.m13052a(this.f7251d, c1618a.f7251d) && C2626f.m13052a(this.f7253f, c1618a.f7253f) && C2626f.m13052a(this.f7255h, c1618a.f7255h);
        }

        public int hashCode() {
            return C2626f.m13053b(Long.valueOf(this.f7248a), this.f7249b, Integer.valueOf(this.f7250c), this.f7251d, Long.valueOf(this.f7252e), this.f7253f, Integer.valueOf(this.f7254g), this.f7255h, Long.valueOf(this.f7256i), Long.valueOf(this.f7257j));
        }
    }

    /* renamed from: c.i.a.a.b2.f1$b */
    /* loaded from: classes.dex */
    public static final class C1619b extends C2473y {

        /* renamed from: b */
        private final SparseArray<C1618a> f7258b = new SparseArray<>(0);

        @Override // p063c.p118i.p119a.p120a.p165p2.C2473y
        /* renamed from: b */
        public boolean mo7128b(int i) {
            return super.mo7128b(i);
        }

        @Override // p063c.p118i.p119a.p120a.p165p2.C2473y
        /* renamed from: d */
        public int mo7129d(int i) {
            return super.mo7129d(i);
        }

        /* renamed from: f */
        public void mo7130f(SparseArray<C1618a> sparseArray) {
            this.f7258b.clear();
            for (int i = 0; i < mo8992e(); i++) {
                int mo7129d = mo7129d(i);
                this.f7258b.append(mo7129d, (C1618a) C2427f.m11766e(sparseArray.get(mo7129d)));
            }
        }
    }

    void onAudioDecoderInitialized(C1618a c1618a, String str, long j);

    void onAudioDecoderReleased(C1618a c1618a, String str);

    void onAudioDisabled(C1618a c1618a, C1746d c1746d);

    void onAudioEnabled(C1618a c1618a, C1746d c1746d);

    @Deprecated
    void onAudioInputFormatChanged(C1618a c1618a, C2503v0 c2503v0);

    void onAudioInputFormatChanged(C1618a c1618a, C2503v0 c2503v0, C1750g c1750g);

    void onAudioPositionAdvancing(C1618a c1618a, long j);

    void onAudioSinkError(C1618a c1618a, Exception exc);

    void onAudioUnderrun(C1618a c1618a, int i, long j, long j2);

    void onBandwidthEstimate(C1618a c1618a, int i, long j, long j2);

    @Deprecated
    void onDecoderDisabled(C1618a c1618a, int i, C1746d c1746d);

    @Deprecated
    void onDecoderEnabled(C1618a c1618a, int i, C1746d c1746d);

    @Deprecated
    void onDecoderInitialized(C1618a c1618a, int i, String str, long j);

    @Deprecated
    void onDecoderInputFormatChanged(C1618a c1618a, int i, C2503v0 c2503v0);

    void onDownstreamFormatChanged(C1618a c1618a, C2189a0 c2189a0);

    void onDrmKeysLoaded(C1618a c1618a);

    void onDrmKeysRemoved(C1618a c1618a);

    void onDrmKeysRestored(C1618a c1618a);

    void onDrmSessionAcquired(C1618a c1618a);

    void onDrmSessionManagerError(C1618a c1618a, Exception exc);

    void onDrmSessionReleased(C1618a c1618a);

    void onDroppedVideoFrames(C1618a c1618a, int i, long j);

    void onEvents(AbstractC2183m1 abstractC2183m1, C1619b c1619b);

    void onIsLoadingChanged(C1618a c1618a, boolean z);

    void onIsPlayingChanged(C1618a c1618a, boolean z);

    void onLoadCanceled(C1618a c1618a, C2279w c2279w, C2189a0 c2189a0);

    void onLoadCompleted(C1618a c1618a, C2279w c2279w, C2189a0 c2189a0);

    void onLoadError(C1618a c1618a, C2279w c2279w, C2189a0 c2189a0, IOException iOException, boolean z);

    void onLoadStarted(C1618a c1618a, C2279w c2279w, C2189a0 c2189a0);

    @Deprecated
    void onLoadingChanged(C1618a c1618a, boolean z);

    void onMediaItemTransition(C1618a c1618a, C1585a1 c1585a1, int i);

    void onMetadata(C1618a c1618a, C2092a c2092a);

    void onPlayWhenReadyChanged(C1618a c1618a, boolean z, int i);

    void onPlaybackParametersChanged(C1618a c1618a, C2048j1 c2048j1);

    void onPlaybackStateChanged(C1618a c1618a, int i);

    /* renamed from: onPlaybackSuppressionReasonChanged */
    void mo32897x54c8497(C1618a c1618a, int i);

    void onPlayerError(C1618a c1618a, C2414p0 c2414p0);

    void onPlayerReleased(C1618a c1618a);

    @Deprecated
    void onPlayerStateChanged(C1618a c1618a, boolean z, int i);

    void onPositionDiscontinuity(C1618a c1618a, int i);

    void onRenderedFirstFrame(C1618a c1618a, Surface surface);

    void onRepeatModeChanged(C1618a c1618a, int i);

    @Deprecated
    void onSeekProcessed(C1618a c1618a);

    void onSeekStarted(C1618a c1618a);

    void onShuffleModeChanged(C1618a c1618a, boolean z);

    void onSkipSilenceEnabledChanged(C1618a c1618a, boolean z);

    void onStaticMetadataChanged(C1618a c1618a, List<C2092a> list);

    void onSurfaceSizeChanged(C1618a c1618a, int i, int i2);

    void onTimelineChanged(C1618a c1618a, int i);

    void onTracksChanged(C1618a c1618a, C2247s0 c2247s0, C2406l c2406l);

    void onUpstreamDiscarded(C1618a c1618a, C2189a0 c2189a0);

    void onVideoDecoderInitialized(C1618a c1618a, String str, long j);

    void onVideoDecoderReleased(C1618a c1618a, String str);

    void onVideoDisabled(C1618a c1618a, C1746d c1746d);

    void onVideoEnabled(C1618a c1618a, C1746d c1746d);

    void onVideoFrameProcessingOffset(C1618a c1618a, long j, int i);

    @Deprecated
    void onVideoInputFormatChanged(C1618a c1618a, C2503v0 c2503v0);

    void onVideoInputFormatChanged(C1618a c1618a, C2503v0 c2503v0, C1750g c1750g);

    void onVideoSizeChanged(C1618a c1618a, int i, int i2, int i3, float f);

    void onVolumeChanged(C1618a c1618a, float f);
}
