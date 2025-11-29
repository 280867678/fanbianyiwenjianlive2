package com.google.android.exoplayer2.util;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.cxw.comment.base.Ktx;
import com.cxw.hv_yxfm.bean.RadioDetailEntity;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.i6 */
/* loaded from: classes6.dex */
public final class C1489i6 implements Player.EventListener {
    public final AbstractC1615ls OooO;
    public final Handler OooO0Oo;
    public int OooO0o;
    public AbstractC1455h6 OooO0o0;
    public int OooO0oO;
    public List<RadioDetailEntity.C1033T.Radio> OooO0oo;
    public final OooO0o OooOO0;
    public static final OooO0O0 OooOO0o = new OooO0O0(null);
    public static final AbstractC1615ls OooOO0O = C1687ns.OooO00o(EnumC1724os.SYNCHRONIZED, OooO00o.OooO0Oo);

    /* renamed from: com.google.android.exoplayer2.util.i6$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO implements Runnable {
        public final /* synthetic */ Handler OooO0Oo;
        public final /* synthetic */ Runnable OooO0o0;

        public OooO(Handler handler, Runnable runnable) {
            this.OooO0Oo = handler;
            this.OooO0o0 = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.OooO0Oo.removeCallbacks(this.OooO0o0);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.i6$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<C1489i6> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final C1489i6 invoke() {
            return new C1489i6(null);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.i6$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 {
        public OooO0O0() {
        }

        public final C1489i6 OooO00o() {
            AbstractC1615ls lsVar = C1489i6.OooOO0O;
            OooO0O0 oooO0O0 = C1489i6.OooOO0o;
            return (C1489i6) lsVar.getValue();
        }

        public /* synthetic */ OooO0O0(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.i6$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<SimpleExoPlayer> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final SimpleExoPlayer invoke() {
            return ExoPlayerFactory.newSimpleInstance(Ktx.OooO0o0.OooO00o());
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.i6$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements Runnable {
        public OooO0o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1455h6 h6Var;
            try {
                if (!(C1489i6.this.OooO0o0 == null || (h6Var = C1489i6.this.OooO0o0) == null)) {
                    SimpleExoPlayer OooO0o0 = C1489i6.this.OooO0o0();
                    C1907tw.OooO0Oo(OooO0o0, "mPlayer");
                    long currentPosition = OooO0o0.getCurrentPosition();
                    SimpleExoPlayer OooO0o02 = C1489i6.this.OooO0o0();
                    C1907tw.OooO0Oo(OooO0o02, "mPlayer");
                    h6Var.OooO0OO(currentPosition, OooO0o02.getDuration());
                }
                C1489i6.this.OooO0Oo.postDelayed(this, 1000L);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public C1489i6() {
        this.OooO0Oo = new Handler(Looper.getMainLooper());
        this.OooO0o = -1;
        this.OooO0oo = new ArrayList();
        this.OooO = C1687ns.OooO0O0(OooO0OO.OooO0Oo);
        this.OooOO0 = new OooO0o();
    }

    public void OooO() {
        SimpleExoPlayer OooO0o0 = OooO0o0();
        C1907tw.OooO0Oo(OooO0o0, "mPlayer");
        OooO0o0.setPlayWhenReady(false);
        OooOOO(this.OooO0Oo, this.OooOO0);
        AbstractC1455h6 h6Var = this.OooO0o0;
        if (h6Var != null) {
            h6Var.onPause();
        }
    }

    public final boolean OooO0o() {
        SimpleExoPlayer OooO0o0 = OooO0o0();
        C1907tw.OooO0Oo(OooO0o0, "mPlayer");
        return OooO0o0.isPlaying();
    }

    public final SimpleExoPlayer OooO0o0() {
        return (SimpleExoPlayer) this.OooO.getValue();
    }

    public void OooO0oO() {
        if (this.OooO0o == this.OooO0oo.size() - 1) {
            OooOOO0(0);
        } else {
            OooOOO0(this.OooO0o + 1);
        }
    }

    public final void OooO0oo() {
        try {
            OooOOO(this.OooO0Oo, this.OooOO0);
            OooO0o0().stop();
            OooO0o0().release();
            OooO0o0().removeListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void OooOO0() {
        SimpleExoPlayer OooO0o0 = OooO0o0();
        C1907tw.OooO0Oo(OooO0o0, "mPlayer");
        OooO0o0.setPlayWhenReady(true);
        this.OooO0Oo.post(this.OooOO0);
        AbstractC1455h6 h6Var = this.OooO0o0;
        if (h6Var != null) {
            h6Var.OooO0Oo();
        }
    }

    public final void OooOO0O(int i) {
        if (this.OooO0oo.size() > 1) {
            OooOOO0(i);
            OooOO0();
        }
    }

    public void OooOO0o() {
        int i = this.OooO0o;
        if (i == 0) {
            OooOOO0(this.OooO0oo.size() - 1);
        } else {
            OooOOO0(i - 1);
        }
    }

    public final void OooOOO(Handler handler, Runnable runnable) {
        if (handler.getLooper() == Looper.myLooper()) {
            handler.removeCallbacks(runnable);
        } else {
            handler.post(new OooO(handler, runnable));
        }
    }

    public void OooOOO0(int i) {
        MediaSource mediaSource;
        if (this.OooO0o0 != null && i >= 0 && i <= this.OooO0oo.size()) {
            this.OooO0o = i;
            String url = this.OooO0oo.get(i).getUrl();
            DefaultDataSourceFactory defaultDataSourceFactory = new DefaultDataSourceFactory(Ktx.OooO0o0.OooO00o(), "快乐视频");
            if (C1801qy.OooOo00(url, ".m3u8", false, 2, null)) {
                mediaSource = new HlsMediaSource.Factory(defaultDataSourceFactory).createMediaSource(Uri.parse(url));
            } else {
                mediaSource = new ProgressiveMediaSource.Factory(defaultDataSourceFactory).createMediaSource(Uri.parse(url));
            }
            if (mediaSource != null) {
                OooO0o0().prepare(mediaSource);
            }
            AbstractC1455h6 h6Var = this.OooO0o0;
            if (h6Var != null) {
                h6Var.OooO00o(this.OooO0oo.get(i));
            }
        }
    }

    public void OooOOOO(long j) {
        OooO0o0().seekTo(j);
    }

    public final void OooOOOo(int i) {
        this.OooO0oO = i;
    }

    public final void OooOOo(List<RadioDetailEntity.C1033T.Radio> list, int i) {
        C1907tw.OooO0o0(list, "list");
        if (!list.isEmpty()) {
            this.OooO0oo = list;
            OooOOO0(i);
        }
    }

    public final void OooOOo0(AbstractC1455h6 h6Var) {
        C1907tw.OooO0o0(h6Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.OooO0o0 = h6Var;
    }

    public void OooOOoo(float f) {
        OooO0o0().setPlaybackParameters(new PlaybackParameters(f, f));
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onIsPlayingChanged(boolean z) {
        Player.$default$onIsPlayingChanged(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onLoadingChanged(boolean z) {
        Player.$default$onLoadingChanged(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        Player.$default$onPlaybackParametersChanged(this, playbackParameters);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        Player.$default$onPlaybackSuppressionReasonChanged(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
        Player.$default$onPlayerError(this, exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerStateChanged(boolean z, int i) {
        if (i == 4) {
            int i2 = this.OooO0oO;
            if (i2 == 1) {
                SimpleExoPlayer OooO0o0 = OooO0o0();
                C1907tw.OooO0Oo(OooO0o0, "mPlayer");
                OooO0o0.setRepeatMode(1);
            } else if (i2 == 2) {
                OooO0oO();
            } else if (i2 == 3) {
                OooOOO0(C1550jx.OooO0oO(C1550jx.OooO0oo(0, this.OooO0oo.size()), AbstractC1302cx.OooO0o0));
            }
            AbstractC1455h6 h6Var = this.OooO0o0;
            if (h6Var != null) {
                h6Var.OooO0O0();
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onPositionDiscontinuity(int i) {
        Player.$default$onPositionDiscontinuity(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onRepeatModeChanged(int i) {
        Player.$default$onRepeatModeChanged(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onSeekProcessed() {
        Player.$default$onSeekProcessed(this);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        Player.$default$onShuffleModeEnabledChanged(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onTimelineChanged(Timeline timeline, int i) {
        onTimelineChanged(timeline, r3.getWindowCount() == 1 ? timeline.getWindow(0, new Timeline.Window()).manifest : null, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    public /* synthetic */ void onTimelineChanged(Timeline timeline, @Nullable Object obj, int i) {
        Player.$default$onTimelineChanged(this, timeline, obj, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        Player.$default$onTracksChanged(this, trackGroupArray, trackSelectionArray);
    }

    public /* synthetic */ C1489i6(C1728ow owVar) {
        this();
    }
}
