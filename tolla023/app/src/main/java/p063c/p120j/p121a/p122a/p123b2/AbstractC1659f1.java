package p063c.p120j.p121a.p122a.p123b2;

import android.util.SparseArray;
import android.view.Surface;
import java.io.IOException;
import java.util.List;
import p063c.p120j.p121a.p122a.AbstractC2225m1;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.C2090j1;
import p063c.p120j.p121a.p122a.C2456p0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p126e2.C1788d;
import p063c.p120j.p121a.p122a.p126e2.C1792g;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p166o2.C2448l;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2515y;
import p063c.p120j.p184b.p185a.C2668f;

/* renamed from: c.j.a.a.b2.f1 */
/* loaded from: classes.dex */
public interface AbstractC1659f1 {

    /* renamed from: c.j.a.a.b2.f1$a */
    /* loaded from: classes.dex */
    public static final class C1660a {

        /* renamed from: a */
        public final long f7282a;

        /* renamed from: b */
        public final AbstractC2563y1 f7283b;

        /* renamed from: c */
        public final int f7284c;

        /* renamed from: d */
        public final AbstractC2240e0.C2241a f7285d;

        /* renamed from: e */
        public final long f7286e;

        /* renamed from: f */
        public final AbstractC2563y1 f7287f;

        /* renamed from: g */
        public final int f7288g;

        /* renamed from: h */
        public final AbstractC2240e0.C2241a f7289h;

        /* renamed from: i */
        public final long f7290i;

        /* renamed from: j */
        public final long f7291j;

        public C1660a(long j, AbstractC2563y1 abstractC2563y1, int i, AbstractC2240e0.C2241a c2241a, long j2, AbstractC2563y1 abstractC2563y12, int i2, AbstractC2240e0.C2241a c2241a2, long j3, long j4) {
            this.f7282a = j;
            this.f7283b = abstractC2563y1;
            this.f7284c = i;
            this.f7285d = c2241a;
            this.f7286e = j2;
            this.f7287f = abstractC2563y12;
            this.f7288g = i2;
            this.f7289h = c2241a2;
            this.f7290i = j3;
            this.f7291j = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1660a.class != obj.getClass()) {
                return false;
            }
            C1660a c1660a = (C1660a) obj;
            return this.f7282a == c1660a.f7282a && this.f7284c == c1660a.f7284c && this.f7286e == c1660a.f7286e && this.f7288g == c1660a.f7288g && this.f7290i == c1660a.f7290i && this.f7291j == c1660a.f7291j && C2668f.m17403a(this.f7283b, c1660a.f7283b) && C2668f.m17403a(this.f7285d, c1660a.f7285d) && C2668f.m17403a(this.f7287f, c1660a.f7287f) && C2668f.m17403a(this.f7289h, c1660a.f7289h);
        }

        public int hashCode() {
            return C2668f.m17402b(Long.valueOf(this.f7282a), this.f7283b, Integer.valueOf(this.f7284c), this.f7285d, Long.valueOf(this.f7286e), this.f7287f, Integer.valueOf(this.f7288g), this.f7289h, Long.valueOf(this.f7290i), Long.valueOf(this.f7291j));
        }
    }

    /* renamed from: c.j.a.a.b2.f1$b */
    /* loaded from: classes.dex */
    public static final class C1661b extends C2515y {

        /* renamed from: b */
        private final SparseArray<C1660a> f7292b = new SparseArray<>(0);

        @Override // p063c.p120j.p121a.p122a.p167p2.C2515y
        /* renamed from: b */
        public boolean mo18273b(int i) {
            return super.mo18273b(i);
        }

        @Override // p063c.p120j.p121a.p122a.p167p2.C2515y
        /* renamed from: d */
        public int mo18271d(int i) {
            return super.mo18271d(i);
        }

        /* renamed from: f */
        public void m21222f(SparseArray<C1660a> sparseArray) {
            this.f7292b.clear();
            for (int i = 0; i < m18270e(); i++) {
                int mo18271d = mo18271d(i);
                this.f7292b.append(mo18271d, (C1660a) C2469f.m18567e(sparseArray.get(mo18271d)));
            }
        }
    }

    void onAudioDecoderInitialized(C1660a c1660a, String str, long j);

    void onAudioDecoderReleased(C1660a c1660a, String str);

    void onAudioDisabled(C1660a c1660a, C1788d c1788d);

    void onAudioEnabled(C1660a c1660a, C1788d c1788d);

    @Deprecated
    void onAudioInputFormatChanged(C1660a c1660a, C2545v0 c2545v0);

    void onAudioInputFormatChanged(C1660a c1660a, C2545v0 c2545v0, C1792g c1792g);

    void onAudioPositionAdvancing(C1660a c1660a, long j);

    void onAudioSinkError(C1660a c1660a, Exception exc);

    void onAudioUnderrun(C1660a c1660a, int i, long j, long j2);

    void onBandwidthEstimate(C1660a c1660a, int i, long j, long j2);

    @Deprecated
    void onDecoderDisabled(C1660a c1660a, int i, C1788d c1788d);

    @Deprecated
    void onDecoderEnabled(C1660a c1660a, int i, C1788d c1788d);

    @Deprecated
    void onDecoderInitialized(C1660a c1660a, int i, String str, long j);

    @Deprecated
    void onDecoderInputFormatChanged(C1660a c1660a, int i, C2545v0 c2545v0);

    void onDownstreamFormatChanged(C1660a c1660a, C2231a0 c2231a0);

    void onDrmKeysLoaded(C1660a c1660a);

    void onDrmKeysRemoved(C1660a c1660a);

    void onDrmKeysRestored(C1660a c1660a);

    void onDrmSessionAcquired(C1660a c1660a);

    void onDrmSessionManagerError(C1660a c1660a, Exception exc);

    void onDrmSessionReleased(C1660a c1660a);

    void onDroppedVideoFrames(C1660a c1660a, int i, long j);

    void onEvents(AbstractC2225m1 abstractC2225m1, C1661b c1661b);

    void onIsLoadingChanged(C1660a c1660a, boolean z);

    void onIsPlayingChanged(C1660a c1660a, boolean z);

    void onLoadCanceled(C1660a c1660a, C2321w c2321w, C2231a0 c2231a0);

    void onLoadCompleted(C1660a c1660a, C2321w c2321w, C2231a0 c2231a0);

    void onLoadError(C1660a c1660a, C2321w c2321w, C2231a0 c2231a0, IOException iOException, boolean z);

    void onLoadStarted(C1660a c1660a, C2321w c2321w, C2231a0 c2231a0);

    @Deprecated
    void onLoadingChanged(C1660a c1660a, boolean z);

    void onMediaItemTransition(C1660a c1660a, C1627a1 c1627a1, int i);

    void onMetadata(C1660a c1660a, C2134a c2134a);

    void onPlayWhenReadyChanged(C1660a c1660a, boolean z, int i);

    void onPlaybackParametersChanged(C1660a c1660a, C2090j1 c2090j1);

    void onPlaybackStateChanged(C1660a c1660a, int i);

    /* renamed from: onPlaybackSuppressionReasonChanged */
    void mo13x54c8497(C1660a c1660a, int i);

    void onPlayerError(C1660a c1660a, C2456p0 c2456p0);

    void onPlayerReleased(C1660a c1660a);

    @Deprecated
    void onPlayerStateChanged(C1660a c1660a, boolean z, int i);

    void onPositionDiscontinuity(C1660a c1660a, int i);

    void onRenderedFirstFrame(C1660a c1660a, Surface surface);

    void onRepeatModeChanged(C1660a c1660a, int i);

    @Deprecated
    void onSeekProcessed(C1660a c1660a);

    void onSeekStarted(C1660a c1660a);

    void onShuffleModeChanged(C1660a c1660a, boolean z);

    void onSkipSilenceEnabledChanged(C1660a c1660a, boolean z);

    void onStaticMetadataChanged(C1660a c1660a, List<C2134a> list);

    void onSurfaceSizeChanged(C1660a c1660a, int i, int i2);

    void onTimelineChanged(C1660a c1660a, int i);

    void onTracksChanged(C1660a c1660a, C2289s0 c2289s0, C2448l c2448l);

    void onUpstreamDiscarded(C1660a c1660a, C2231a0 c2231a0);

    void onVideoDecoderInitialized(C1660a c1660a, String str, long j);

    void onVideoDecoderReleased(C1660a c1660a, String str);

    void onVideoDisabled(C1660a c1660a, C1788d c1788d);

    void onVideoEnabled(C1660a c1660a, C1788d c1788d);

    void onVideoFrameProcessingOffset(C1660a c1660a, long j, int i);

    @Deprecated
    void onVideoInputFormatChanged(C1660a c1660a, C2545v0 c2545v0);

    void onVideoInputFormatChanged(C1660a c1660a, C2545v0 c2545v0, C1792g c1792g);

    void onVideoSizeChanged(C1660a c1660a, int i, int i2, int i3, float f);

    void onVolumeChanged(C1660a c1660a, float f);
}
