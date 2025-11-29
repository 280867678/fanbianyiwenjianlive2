package com.google.android.exoplayer2.offline;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.VideoSize;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class DownloadHelper {

    /* renamed from: a */
    public static final DefaultTrackSelector.Parameters f16360a = DefaultTrackSelector.Parameters.f18467i.m26565a().m26547a(true).mo26505a();
    @Deprecated

    /* renamed from: b */
    public static final DefaultTrackSelector.Parameters f16361b;
    @Deprecated

    /* renamed from: c */
    public static final DefaultTrackSelector.Parameters f16362c;

    /* renamed from: com.google.android.exoplayer2.offline.DownloadHelper$1 */
    /* loaded from: classes.dex */
    public class C30611 implements VideoRendererEventListener {
        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public /* synthetic */ void mo51a(long j, int i) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35924a(this, j, i);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo50a(Format format) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35923a(this, format);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public /* synthetic */ void mo48a(String str) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35917a(this, str);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: b */
        public /* synthetic */ void mo44b(Exception exc) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35919a(this, exc);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onDroppedFrames(int i, long j) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35925a(this, i, j);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onRenderedFirstFrame(Object obj, long j) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35918a(this, obj, j);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onVideoDecoderInitialized(String str, long j, long j2) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35916a(this, str, j, j2);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onVideoDisabled(DecoderCounters decoderCounters) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35921a(this, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onVideoEnabled(DecoderCounters decoderCounters) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35915b(this, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onVideoInputFormatChanged(Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35922a(this, format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35920a(this, videoSize);
        }
    }

    /* renamed from: com.google.android.exoplayer2.offline.DownloadHelper$2 */
    /* loaded from: classes.dex */
    public class C30622 implements AudioRendererEventListener {
        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: a */
        public /* synthetic */ void mo56a(int i, long j, long j2) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35982a(this, i, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: a */
        public /* synthetic */ void mo52a(long j) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35981a(this, j);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: a */
        public /* synthetic */ void mo49a(Exception exc) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35972b(this, exc);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo45b(Format format) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35980a(this, format);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: b */
        public /* synthetic */ void mo43b(String str) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35976a(this, str);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: c */
        public /* synthetic */ void mo41c(Exception exc) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35977a(this, exc);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public /* synthetic */ void onAudioDecoderInitialized(String str, long j, long j2) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35975a(this, str, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public /* synthetic */ void onAudioDisabled(DecoderCounters decoderCounters) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35978a(this, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public /* synthetic */ void onAudioEnabled(DecoderCounters decoderCounters) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35973b(this, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public /* synthetic */ void onAudioInputFormatChanged(Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35979a(this, format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35974a(this, z);
        }
    }

    /* loaded from: classes.dex */
    public interface Callback {
    }

    /* loaded from: classes.dex */
    private static final class DownloadTrackSelection extends BaseTrackSelection {

        /* loaded from: classes.dex */
        private static final class Factory implements ExoTrackSelection.Factory {
            @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory
            /* renamed from: a */
            public ExoTrackSelection[] mo26513a(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
                ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
                for (int i = 0; i < definitionArr.length; i++) {
                    exoTrackSelectionArr[i] = definitionArr[i] == null ? null : new DownloadTrackSelection(definitionArr[i].f18546a, definitionArr[i].f18547b);
                }
                return exoTrackSelectionArr;
            }
        }

        public DownloadTrackSelection(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* renamed from: a */
        public int mo26518a() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* renamed from: a */
        public void mo26517a(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr) {
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        @Nullable
        /* renamed from: b */
        public Object mo26516b() {
            return null;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* renamed from: i */
        public int mo26515i() {
            return 0;
        }
    }

    /* loaded from: classes.dex */
    private static final class FakeBandwidthMeter implements BandwidthMeter {
        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        /* renamed from: a */
        public /* synthetic */ long mo25989a() {
            return p013c.p017b.p018a.p019a.p054o.BandwidthMeter.m35930a(this);
        }

        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        /* renamed from: a */
        public void mo25985a(Handler handler, BandwidthMeter.EventListener eventListener) {
        }

        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        /* renamed from: a */
        public void mo25984a(BandwidthMeter.EventListener eventListener) {
        }

        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        @Nullable
        /* renamed from: b */
        public TransferListener mo25982b() {
            return null;
        }

        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        /* renamed from: c */
        public long mo25980c() {
            return 0L;
        }
    }

    /* loaded from: classes.dex */
    public static class LiveContentUnsupportedException extends IOException {
    }

    /* loaded from: classes.dex */
    private static final class MediaPreparer implements MediaSource.MediaSourceCaller, MediaPeriod.Callback, Handler.Callback {

        /* renamed from: a */
        public final MediaSource f16363a;

        /* renamed from: b */
        public final Allocator f16364b;

        /* renamed from: c */
        public final ArrayList<MediaPeriod> f16365c;

        /* renamed from: d */
        public final Handler f16366d;

        /* renamed from: e */
        public final HandlerThread f16367e;

        /* renamed from: f */
        public final Handler f16368f;

        /* renamed from: g */
        public Timeline f16369g;

        /* renamed from: h */
        public MediaPeriod[] f16370h;

        /* renamed from: b */
        public void mo27029a(MediaPeriod mediaPeriod) {
            if (this.f16365c.contains(mediaPeriod)) {
                this.f16368f.obtainMessage(2, mediaPeriod).sendToTarget();
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i != 0) {
                int i2 = 0;
                if (i == 1) {
                    try {
                        if (this.f16370h == null) {
                            this.f16363a.mo12161b();
                        } else {
                            while (i2 < this.f16365c.size()) {
                                this.f16365c.get(i2).mo27019e();
                                i2++;
                            }
                        }
                        this.f16368f.sendEmptyMessageDelayed(1, 100L);
                    } catch (IOException e) {
                        this.f16366d.obtainMessage(1, e).sendToTarget();
                    }
                    return true;
                } else if (i == 2) {
                    MediaPeriod mediaPeriod = (MediaPeriod) message.obj;
                    if (this.f16365c.contains(mediaPeriod)) {
                        mediaPeriod.mo27023b(0L);
                    }
                    return true;
                } else if (i != 3) {
                    return false;
                } else {
                    MediaPeriod[] mediaPeriodArr = this.f16370h;
                    if (mediaPeriodArr != null) {
                        int length = mediaPeriodArr.length;
                        while (i2 < length) {
                            this.f16363a.mo12166a(mediaPeriodArr[i2]);
                            i2++;
                        }
                    }
                    this.f16363a.mo28173a(this);
                    this.f16368f.removeCallbacksAndMessages(null);
                    this.f16367e.quit();
                    return true;
                }
            } else {
                this.f16363a.mo28172a(this, (TransferListener) null);
                this.f16368f.sendEmptyMessage(1);
                return true;
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
        /* renamed from: a */
        public void mo28165a(MediaSource mediaSource, Timeline timeline) {
            MediaPeriod[] mediaPeriodArr;
            if (this.f16369g == null) {
                if (timeline.m30086a(0, new Timeline.Window()).m30057f()) {
                    this.f16366d.obtainMessage(1, new LiveContentUnsupportedException()).sendToTarget();
                    return;
                }
                this.f16369g = timeline;
                this.f16370h = new MediaPeriod[timeline.mo27798a()];
                int i = 0;
                while (true) {
                    mediaPeriodArr = this.f16370h;
                    if (i >= mediaPeriodArr.length) {
                        break;
                    }
                    MediaPeriod a = this.f16363a.mo12165a(new MediaSource.MediaPeriodId(timeline.mo27797a(i)), this.f16364b, 0L);
                    this.f16370h[i] = a;
                    this.f16365c.add(a);
                    i++;
                }
                for (MediaPeriod mediaPeriod : mediaPeriodArr) {
                    mediaPeriod.mo27030a(this, 0L);
                }
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
        /* renamed from: a */
        public void mo28136a(MediaPeriod mediaPeriod) {
            this.f16365c.remove(mediaPeriod);
            if (this.f16365c.isEmpty()) {
                this.f16368f.removeMessages(1);
                this.f16366d.sendEmptyMessage(0);
            }
        }
    }

    static {
        DefaultTrackSelector.Parameters parameters = f16360a;
        f16361b = parameters;
        f16362c = parameters;
    }
}
