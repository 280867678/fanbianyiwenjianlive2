package com.tencent.ijk.media.exo;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.C5955ae;
import com.google.android.exoplayer2.C6240h;
import com.google.android.exoplayer2.C6246j;
import com.google.android.exoplayer2.C6849v;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AbstractC5982e;
import com.google.android.exoplayer2.extractor.C6106c;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AdaptiveMediaSourceEventListener;
import com.google.android.exoplayer2.source.C6530o;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.dash.C6437d;
import com.google.android.exoplayer2.source.dash.C6452h;
import com.google.android.exoplayer2.source.dash.DashChunkSource;
import com.google.android.exoplayer2.source.hls.C6492k;
import com.google.android.exoplayer2.source.smoothstreaming.C6549b;
import com.google.android.exoplayer2.source.smoothstreaming.C6555f;
import com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.google.android.exoplayer2.trackselection.C6689g;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6788l;
import com.google.android.exoplayer2.upstream.C6792n;
import com.google.android.exoplayer2.upstream.C6794p;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.video.AbstractC6863f;
import com.tencent.ijk.media.exo.demo.EventLogger;
import com.tencent.ijk.media.player.AbstractMediaPlayer;
import com.tencent.ijk.media.player.IjkBitrateItem;
import com.tencent.ijk.media.player.MediaInfo;
import com.tencent.ijk.media.player.misc.IjkTrackInfo;
import java.io.FileDescriptor;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes5.dex */
public class IjkExoMediaPlayer extends AbstractMediaPlayer implements AbstractC6242i.AbstractC6243a {
    private static final C6788l BANDWIDTH_METER = new C6788l();
    private Context mAppContext;
    private Uri mDataSource;
    private Surface mSurface;
    private int mVideoHeight;
    private int mVideoWidth;
    private C5955ae player;
    private SimplePlayerListener mSimpleListener = new SimplePlayerListener();
    private AbstractC6782h.AbstractC6783a mediaDataSourceFactory = buildDataSourceFactory(true);
    private Handler mainHandler = new Handler();
    private DefaultTrackSelector trackSelector = new DefaultTrackSelector(new C6676a.C6677a(BANDWIDTH_METER));
    private EventLogger eventLogger = new EventLogger(this.trackSelector);

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return 0;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public int getBitrateIndex() {
        return 0;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        return null;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public IjkTrackInfo[] getTrackInfo() {
        return null;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public int getVideoSarDen() {
        return 1;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public int getVideoSarNum() {
        return 1;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public boolean isLooping() {
        return false;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public boolean isPlayable() {
        return true;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onLoadingChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onPlaybackParametersChanged(C6849v vVar) {
    }

    public void onPositionDiscontinuity() {
    }

    public void onTimelineChanged(AbstractC5959af afVar, Object obj) {
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onTracksChanged(TrackGroupArray trackGroupArray, C6689g gVar) {
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setAudioStreamType(int i) {
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setBitrateIndex(int i) {
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setKeepInBackground(boolean z) {
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setLogEnabled(boolean z) {
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean z) {
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setWakeMode(Context context, int i) {
    }

    public IjkExoMediaPlayer(Context context) {
        this.mAppContext = context.getApplicationContext();
        C6240h hVar = new C6240h(context);
        this.player = C6246j.m50121a(hVar, this.trackSelector);
        this.player.addListener(this);
        this.player.addListener(this.eventLogger);
        this.player.m51054a((AbstractC5982e) this.eventLogger);
        this.player.m51052a((AbstractC6863f) this.eventLogger);
        this.player.setMetadataOutput(this.eventLogger);
        this.player.m51062a((C5955ae.AbstractC5958b) this.mSimpleListener);
    }

    public C5955ae getPlayer() {
        return this.player;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            setSurface(null);
        } else {
            setSurface(surfaceHolder.getSurface());
        }
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setSurface(Surface surface) {
        this.mSurface = surface;
        C5955ae aeVar = this.player;
        if (aeVar != null) {
            aeVar.mo47390a(surface);
        }
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public Surface getSurface() {
        return this.mSurface;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setDataSource(Context context, Uri uri) {
        this.mDataSource = uri;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setDataSource(Context context, Uri uri, Map<String, String> map) {
        setDataSource(context, uri);
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setDataSource(String str) {
        setDataSource(this.mAppContext, Uri.parse(str));
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setDataSource(FileDescriptor fileDescriptor) {
        throw new UnsupportedOperationException("no support");
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource.toString();
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void prepareAsync() {
        this.player.mo50110a(buildMediaSource(this.mDataSource, null));
        this.player.mo47426a(false);
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void start() {
        C5955ae aeVar = this.player;
        if (aeVar != null) {
            aeVar.mo47426a(true);
        }
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void stop() throws IllegalStateException {
        C5955ae aeVar = this.player;
        if (aeVar != null) {
            aeVar.mo47408n();
        }
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void pause() throws IllegalStateException {
        C5955ae aeVar = this.player;
        if (aeVar != null) {
            aeVar.mo47426a(false);
        }
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        C5955ae aeVar = this.player;
        if (aeVar == null) {
            return false;
        }
        int d = aeVar.mo47418d();
        if (d == 2 || d == 3) {
            return this.player.mo47416f();
        }
        return false;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void seekTo(long j) throws IllegalStateException {
        C5955ae aeVar = this.player;
        if (aeVar != null) {
            aeVar.mo47429a(j);
        }
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        C5955ae aeVar = this.player;
        if (aeVar == null) {
            return 0L;
        }
        return aeVar.mo47402t();
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public long getDuration() {
        C5955ae aeVar = this.player;
        if (aeVar == null) {
            return 0L;
        }
        return aeVar.mo47403s();
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void reset() {
        C5955ae aeVar = this.player;
        if (aeVar != null) {
            aeVar.mo47408n();
            this.player.removeListener(this.eventLogger);
            this.player = null;
        }
        this.mSurface = null;
        this.mDataSource = null;
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setLooping(boolean z) {
        throw new UnsupportedOperationException("no support");
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setRate(float f) {
        this.player.mo47428a(new C6849v(f, f));
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        this.player.m51066a((f + f2) / 2.0f);
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public void release() {
        if (this.player != null) {
            reset();
            this.eventLogger = null;
        }
    }

    public int getBufferedPercentage() {
        C5955ae aeVar = this.player;
        if (aeVar == null) {
            return 0;
        }
        return aeVar.mo47400v();
    }

    public Format getVideoFormat() {
        C5955ae aeVar = this.player;
        if (aeVar == null) {
            return null;
        }
        return aeVar.m51072N();
    }

    public int getObservedBitrate() {
        return this.eventLogger.getObservedBitrate();
    }

    public C6032d getVideoDecoderCounters() {
        return this.player.m51069Q();
    }

    public AbstractC6541s buildMediaSource(Uri uri, String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            i = C6812ad.m47752b(uri);
        } else {
            i = C6812ad.m47726k("." + str);
        }
        if (i == 0) {
            return new C6437d(uri, (DataSource.Factory) buildDataSourceFactory(false), (DashChunkSource.Factory) new C6452h.C6453a(this.mediaDataSourceFactory), this.mainHandler, (AdaptiveMediaSourceEventListener) this.eventLogger);
        }
        if (i == 1) {
            return new C6555f(uri, (DataSource.Factory) buildDataSourceFactory(false), (SsChunkSource.Factory) new C6549b.C6550a(this.mediaDataSourceFactory), this.mainHandler, (AdaptiveMediaSourceEventListener) this.eventLogger);
        }
        if (i == 2) {
            return new C6492k(uri, (DataSource.Factory) this.mediaDataSourceFactory, this.mainHandler, (AdaptiveMediaSourceEventListener) this.eventLogger);
        }
        if (i == 3) {
            return new C6530o(uri, this.mediaDataSourceFactory, new C6106c(), this.mainHandler, this.eventLogger);
        }
        throw new IllegalStateException("Unsupported type: " + i);
    }

    private AbstractC6782h.AbstractC6783a buildDataSourceFactory(boolean z) {
        C6788l lVar = z ? BANDWIDTH_METER : null;
        return new C6792n(this.mAppContext, lVar, buildHttpDataSourceFactory(lVar));
    }

    public HttpDataSource.AbstractC6737b buildHttpDataSourceFactory(C6788l lVar) {
        return new C6794p(C6812ad.m47788a(this.mAppContext, "ExoPlayerDemo"), lVar);
    }

    /* loaded from: classes5.dex */
    private class SimplePlayerListener implements C5955ae.AbstractC5958b {
        private SimplePlayerListener() {
        }

        @Override // com.google.android.exoplayer2.video.AbstractC6862e
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            IjkExoMediaPlayer.this.mVideoWidth = i;
            IjkExoMediaPlayer.this.mVideoHeight = i2;
            IjkExoMediaPlayer.this.notifyOnVideoSizeChanged(i, i2, 1, 1);
            if (i3 > 0) {
                IjkExoMediaPlayer.this.notifyOnInfo(10001, i3);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC6862e
        public void onRenderedFirstFrame() {
            IjkExoMediaPlayer.this.notifyOnInfo(3, 0);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onPlayerStateChanged(boolean z, int i) {
        if (i == 1) {
            notifyOnCompletion();
        } else if (i == 2) {
            notifyOnInfo(701, this.player.mo47400v());
        } else if (i == 3) {
            notifyOnPrepared();
        } else if (i == 4) {
            notifyOnCompletion();
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        notifyOnError(1, 1);
    }

    @Override // com.tencent.ijk.media.player.IMediaPlayer
    public ArrayList<IjkBitrateItem> getSupportedBitrates() {
        return new ArrayList<>();
    }
}
