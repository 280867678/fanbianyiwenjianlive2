package com.qq.ssw.v2.nidongde.p012ks.dsp.player;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import java.util.Map;
import tencent.p205fq.DKDSPExoMediaPlayer;
import tencent.p412mg.KSHlsMediaSource;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p650u6.TrackSelector;
import tencent.p679v4.LoadControl;
import tencent.p679v4.RenderersFactory;
import tencent.p712w6.DefaultDataSourceFactory;
import tencent.p743x6.AbstractC6734c;
import tencent.p743x6.CacheDataSource;
import tencent.p804z5.AbstractC7134d0;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;
import xyz.doikki.videoplayer.exo.ExoMediaSourceHelper;
import xyz.doikki.videoplayer.player.PlayerFactory;
import xyz.doikki.videoplayer.player.VideoView;

/* renamed from: com.qq.ssw.v2.nidongde.ks.dsp.player.KSExoVideoView */
/* loaded from: classes.dex */
public class KSExoVideoView extends VideoView<DKDSPExoMediaPlayer> {

    /* renamed from: a */
    public AbstractC7134d0 f2793a;

    /* renamed from: b */
    public LoadControl f2794b;

    /* renamed from: c */
    public RenderersFactory f2795c;

    /* renamed from: d */
    public TrackSelector f2796d;

    /* renamed from: com.qq.ssw.v2.nidongde.ks.dsp.player.KSExoVideoView$a */
    /* loaded from: classes.dex */
    public class C0492a extends PlayerFactory<DKDSPExoMediaPlayer> {
        public C0492a(KSExoVideoView kSExoVideoView) {
        }

        @Override // xyz.doikki.videoplayer.player.PlayerFactory
        public DKDSPExoMediaPlayer createPlayer(Context context) {
            return new DKDSPExoMediaPlayer(context);
        }
    }

    public KSExoVideoView(Context context) {
        super(context);
        setPlayerFactory(new C0492a(this));
        ExoMediaSourceHelper.getInstance(getContext());
    }

    @Override // xyz.doikki.videoplayer.player.VideoView
    public boolean prepareDataSource() {
        AbstractC7134d0 d0Var = this.f2793a;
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
        ((DKDSPExoMediaPlayer) this.mMediaPlayer).setLoadControl(this.f2794b);
        ((DKDSPExoMediaPlayer) this.mMediaPlayer).setRenderersFactory(this.f2795c);
        ((DKDSPExoMediaPlayer) this.mMediaPlayer).setTrackSelector(this.f2796d);
    }

    public void setLoadControl(LoadControl c1Var) {
        this.f2794b = c1Var;
    }

    public void setMediaSource(AbstractC7134d0 d0Var) {
        this.f2793a = d0Var;
    }

    public void setRenderersFactory(RenderersFactory v1Var) {
        this.f2795c = v1Var;
    }

    public void setTrackSelector(TrackSelector mVar) {
        this.f2796d = mVar;
    }

    @Override // xyz.doikki.videoplayer.player.VideoView
    public void setUrl(String str, Map<String, String> map) {
        AbstractC6734c cacheSingleInstance = ExoSourceManager.getCacheSingleInstance(AbstractApplicationC3661k.f15444c, null);
        CacheDataSource.C6740c cVar = new CacheDataSource.C6740c();
        cVar.f25255a = cacheSingleInstance;
        cVar.f25256b = new DefaultDataSourceFactory(AbstractApplicationC3661k.f15444c, AbstractApplicationC3661k.m6429e());
        cVar.f25259e = 2;
        cVar.f25258d = AbstractApplicationC3661k.m6429e();
        this.f2793a = new KSHlsMediaSource.C3239b(cVar).m7050a(Uri.parse(str));
    }

    public KSExoVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setPlayerFactory(new C0492a(this));
        ExoMediaSourceHelper.getInstance(getContext());
    }

    public KSExoVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setPlayerFactory(new C0492a(this));
        ExoMediaSourceHelper.getInstance(getContext());
    }
}
