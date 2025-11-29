package com.qq.ssw.v2.util;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import java.util.Map;
import tencent.p205fq.DKDSPExoMediaPlayer;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p650u6.TrackSelector;
import tencent.p679v4.LoadControl;
import tencent.p679v4.MediaItem;
import tencent.p679v4.RenderersFactory;
import tencent.p712w6.DefaultDataSourceFactory;
import tencent.p712w6.TransferListener;
import tencent.p743x6.AbstractC6734c;
import tencent.p743x6.CacheDataSource;
import tencent.p804z5.AbstractC7134d0;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;
import xyz.doikki.videoplayer.exo.ExoMediaSourceHelper;
import xyz.doikki.videoplayer.player.PlayerFactory;
import xyz.doikki.videoplayer.player.VideoView;

/* renamed from: com.qq.ssw.v2.util.CachedHlsCommonExoVideoView */
/* loaded from: classes.dex */
public class CachedHlsCommonExoVideoView extends VideoView<DKDSPExoMediaPlayer> {

    /* renamed from: a */
    public AbstractC7134d0 f3130a;

    /* renamed from: b */
    public LoadControl f3131b;

    /* renamed from: c */
    public RenderersFactory f3132c;

    /* renamed from: d */
    public TrackSelector f3133d;

    /* renamed from: com.qq.ssw.v2.util.CachedHlsCommonExoVideoView$a */
    /* loaded from: classes.dex */
    public class C0539a extends PlayerFactory<DKDSPExoMediaPlayer> {
        public C0539a(CachedHlsCommonExoVideoView cachedHlsCommonExoVideoView) {
        }

        @Override // xyz.doikki.videoplayer.player.PlayerFactory
        public DKDSPExoMediaPlayer createPlayer(Context context) {
            return new DKDSPExoMediaPlayer(context);
        }
    }

    public CachedHlsCommonExoVideoView(Context context) {
        super(context);
        setPlayerFactory(new C0539a(this));
        ExoMediaSourceHelper.getInstance(getContext());
    }

    @Override // xyz.doikki.videoplayer.player.VideoView
    public boolean prepareDataSource() {
        AbstractC7134d0 d0Var = this.f3130a;
        if (d0Var == null) {
            return false;
        }
        ((DKDSPExoMediaPlayer) this.mMediaPlayer).mMediaSource = d0Var;
        return true;
    }

    public void setCacheEnabled(boolean z) {
    }

    @Override // xyz.doikki.videoplayer.player.VideoView
    public void setInitOptions() {
        super.setInitOptions();
        ((DKDSPExoMediaPlayer) this.mMediaPlayer).setLoadControl(this.f3131b);
        ((DKDSPExoMediaPlayer) this.mMediaPlayer).setRenderersFactory(this.f3132c);
        ((DKDSPExoMediaPlayer) this.mMediaPlayer).setTrackSelector(this.f3133d);
    }

    public void setLoadControl(LoadControl c1Var) {
        this.f3131b = c1Var;
    }

    public void setMediaSource(AbstractC7134d0 d0Var) {
        this.f3130a = d0Var;
    }

    public void setRenderersFactory(RenderersFactory v1Var) {
        this.f3132c = v1Var;
    }

    public void setTrackSelector(TrackSelector mVar) {
        this.f3133d = mVar;
    }

    @Override // xyz.doikki.videoplayer.player.VideoView
    public void setUrl(String str, Map<String, String> map) {
        AbstractC6734c cacheSingleInstance = ExoSourceManager.getCacheSingleInstance(AbstractApplicationC3661k.f15444c, null);
        CacheDataSource.C6740c cVar = new CacheDataSource.C6740c();
        String str2 = "";
        if (map != null) {
            str2 = map.getOrDefault("User-Agent", str2);
        }
        cVar.f25255a = cacheSingleInstance;
        AbstractApplicationC3661k kVar = AbstractApplicationC3661k.f15444c;
        cVar.f25256b = new DefaultDataSourceFactory(kVar, new DefaultDataSourceFactory(kVar, str2, (TransferListener) null));
        cVar.f25259e = 2;
        HlsMediaSource.Factory factory = new HlsMediaSource.Factory(cVar);
        Uri parse = Uri.parse(str);
        MediaItem.C5721c cVar2 = new MediaItem.C5721c();
        cVar2.f21727b = parse;
        cVar2.f21728c = "application/x-mpegURL";
        this.f3130a = factory.m12012a(cVar2.m2844a());
    }

    public CachedHlsCommonExoVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setPlayerFactory(new C0539a(this));
        ExoMediaSourceHelper.getInstance(getContext());
    }

    public CachedHlsCommonExoVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setPlayerFactory(new C0539a(this));
        ExoMediaSourceHelper.getInstance(getContext());
    }
}
