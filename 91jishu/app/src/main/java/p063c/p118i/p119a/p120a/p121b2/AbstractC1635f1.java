package p063c.p118i.p119a.p120a.p121b2;

import android.util.SparseArray;
import android.view.Surface;
import java.io.IOException;
import java.util.List;
import p063c.p118i.p119a.p120a.AbstractC2201m1;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.C2066j1;
import p063c.p118i.p119a.p120a.C2432p0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p124e2.C1764d;
import p063c.p118i.p119a.p120a.p124e2.C1768g;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p164o2.C2424l;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2491y;
import p063c.p118i.p182b.p183a.C2644f;

/* renamed from: c.i.a.a.b2.f1 */
/* loaded from: classes.dex */
public interface AbstractC1635f1 {

    /* renamed from: c.i.a.a.b2.f1$a */
    /* loaded from: classes.dex */
    public static final class C1636a {

        /* renamed from: a */
        public final long f7254a;

        /* renamed from: b */
        public final AbstractC2539y1 f7255b;

        /* renamed from: c */
        public final int f7256c;

        /* renamed from: d */
        public final AbstractC2216e0.C2217a f7257d;

        /* renamed from: e */
        public final long f7258e;

        /* renamed from: f */
        public final AbstractC2539y1 f7259f;

        /* renamed from: g */
        public final int f7260g;

        /* renamed from: h */
        public final AbstractC2216e0.C2217a f7261h;

        /* renamed from: i */
        public final long f7262i;

        /* renamed from: j */
        public final long f7263j;

        public C1636a(long j, AbstractC2539y1 abstractC2539y1, int i, AbstractC2216e0.C2217a c2217a, long j2, AbstractC2539y1 abstractC2539y12, int i2, AbstractC2216e0.C2217a c2217a2, long j3, long j4) {
            this.f7254a = j;
            this.f7255b = abstractC2539y1;
            this.f7256c = i;
            this.f7257d = c2217a;
            this.f7258e = j2;
            this.f7259f = abstractC2539y12;
            this.f7260g = i2;
            this.f7261h = c2217a2;
            this.f7262i = j3;
            this.f7263j = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1636a.class != obj.getClass()) {
                return false;
            }
            C1636a c1636a = (C1636a) obj;
            return this.f7254a == c1636a.f7254a && this.f7256c == c1636a.f7256c && this.f7258e == c1636a.f7258e && this.f7260g == c1636a.f7260g && this.f7262i == c1636a.f7262i && this.f7263j == c1636a.f7263j && C2644f.m16396a(this.f7255b, c1636a.f7255b) && C2644f.m16396a(this.f7257d, c1636a.f7257d) && C2644f.m16396a(this.f7259f, c1636a.f7259f) && C2644f.m16396a(this.f7261h, c1636a.f7261h);
        }

        public int hashCode() {
            return C2644f.m16395b(Long.valueOf(this.f7254a), this.f7255b, Integer.valueOf(this.f7256c), this.f7257d, Long.valueOf(this.f7258e), this.f7259f, Integer.valueOf(this.f7260g), this.f7261h, Long.valueOf(this.f7262i), Long.valueOf(this.f7263j));
        }
    }

    /* renamed from: c.i.a.a.b2.f1$b */
    /* loaded from: classes.dex */
    public static final class C1637b extends C2491y {

        /* renamed from: b */
        private final SparseArray<C1636a> f7264b = new SparseArray<>(0);

        @Override // p063c.p118i.p119a.p120a.p165p2.C2491y
        /* renamed from: b */
        public boolean mo17266b(int i) {
            return super.mo17266b(i);
        }

        @Override // p063c.p118i.p119a.p120a.p165p2.C2491y
        /* renamed from: d */
        public int mo17264d(int i) {
            return super.mo17264d(i);
        }

        /* renamed from: f */
        public void m20215f(SparseArray<C1636a> sparseArray) {
            this.f7264b.clear();
            for (int i = 0; i < m17263e(); i++) {
                int mo17264d = mo17264d(i);
                this.f7264b.append(mo17264d, (C1636a) C2445f.m17560e(sparseArray.get(mo17264d)));
            }
        }
    }

    void onAudioDecoderInitialized(C1636a c1636a, String str, long j);

    void onAudioDecoderReleased(C1636a c1636a, String str);

    void onAudioDisabled(C1636a c1636a, C1764d c1764d);

    void onAudioEnabled(C1636a c1636a, C1764d c1764d);

    @Deprecated
    void onAudioInputFormatChanged(C1636a c1636a, C2521v0 c2521v0);

    void onAudioInputFormatChanged(C1636a c1636a, C2521v0 c2521v0, C1768g c1768g);

    void onAudioPositionAdvancing(C1636a c1636a, long j);

    void onAudioSinkError(C1636a c1636a, Exception exc);

    void onAudioUnderrun(C1636a c1636a, int i, long j, long j2);

    void onBandwidthEstimate(C1636a c1636a, int i, long j, long j2);

    @Deprecated
    void onDecoderDisabled(C1636a c1636a, int i, C1764d c1764d);

    @Deprecated
    void onDecoderEnabled(C1636a c1636a, int i, C1764d c1764d);

    @Deprecated
    void onDecoderInitialized(C1636a c1636a, int i, String str, long j);

    @Deprecated
    void onDecoderInputFormatChanged(C1636a c1636a, int i, C2521v0 c2521v0);

    void onDownstreamFormatChanged(C1636a c1636a, C2207a0 c2207a0);

    void onDrmKeysLoaded(C1636a c1636a);

    void onDrmKeysRemoved(C1636a c1636a);

    void onDrmKeysRestored(C1636a c1636a);

    void onDrmSessionAcquired(C1636a c1636a);

    void onDrmSessionManagerError(C1636a c1636a, Exception exc);

    void onDrmSessionReleased(C1636a c1636a);

    void onDroppedVideoFrames(C1636a c1636a, int i, long j);

    void onEvents(AbstractC2201m1 abstractC2201m1, C1637b c1637b);

    void onIsLoadingChanged(C1636a c1636a, boolean z);

    void onIsPlayingChanged(C1636a c1636a, boolean z);

    void onLoadCanceled(C1636a c1636a, C2297w c2297w, C2207a0 c2207a0);

    void onLoadCompleted(C1636a c1636a, C2297w c2297w, C2207a0 c2207a0);

    void onLoadError(C1636a c1636a, C2297w c2297w, C2207a0 c2207a0, IOException iOException, boolean z);

    void onLoadStarted(C1636a c1636a, C2297w c2297w, C2207a0 c2207a0);

    @Deprecated
    void onLoadingChanged(C1636a c1636a, boolean z);

    void onMediaItemTransition(C1636a c1636a, C1603a1 c1603a1, int i);

    void onMetadata(C1636a c1636a, C2110a c2110a);

    void onPlayWhenReadyChanged(C1636a c1636a, boolean z, int i);

    void onPlaybackParametersChanged(C1636a c1636a, C2066j1 c2066j1);

    void onPlaybackStateChanged(C1636a c1636a, int i);

    /* renamed from: onPlaybackSuppressionReasonChanged */
    void mo13x54c8497(C1636a c1636a, int i);

    void onPlayerError(C1636a c1636a, C2432p0 c2432p0);

    void onPlayerReleased(C1636a c1636a);

    @Deprecated
    void onPlayerStateChanged(C1636a c1636a, boolean z, int i);

    void onPositionDiscontinuity(C1636a c1636a, int i);

    void onRenderedFirstFrame(C1636a c1636a, Surface surface);

    void onRepeatModeChanged(C1636a c1636a, int i);

    @Deprecated
    void onSeekProcessed(C1636a c1636a);

    void onSeekStarted(C1636a c1636a);

    void onShuffleModeChanged(C1636a c1636a, boolean z);

    void onSkipSilenceEnabledChanged(C1636a c1636a, boolean z);

    void onStaticMetadataChanged(C1636a c1636a, List<C2110a> list);

    void onSurfaceSizeChanged(C1636a c1636a, int i, int i2);

    void onTimelineChanged(C1636a c1636a, int i);

    void onTracksChanged(C1636a c1636a, C2265s0 c2265s0, C2424l c2424l);

    void onUpstreamDiscarded(C1636a c1636a, C2207a0 c2207a0);

    void onVideoDecoderInitialized(C1636a c1636a, String str, long j);

    void onVideoDecoderReleased(C1636a c1636a, String str);

    void onVideoDisabled(C1636a c1636a, C1764d c1764d);

    void onVideoEnabled(C1636a c1636a, C1764d c1764d);

    void onVideoFrameProcessingOffset(C1636a c1636a, long j, int i);

    @Deprecated
    void onVideoInputFormatChanged(C1636a c1636a, C2521v0 c2521v0);

    void onVideoInputFormatChanged(C1636a c1636a, C2521v0 c2521v0, C1768g c1768g);

    void onVideoSizeChanged(C1636a c1636a, int i, int i2, int i3, float f);

    void onVolumeChanged(C1636a c1636a, float f);
}
