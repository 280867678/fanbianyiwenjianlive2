package com.hex.wanshiwu.v2.nidongde.p361ks.dsp.player;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fanchen.imovie.AbstractMovieApplication;
import com.google.android.exoplayer2.LoadControl;
import com.google.android.exoplayer2.RenderersFactory;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.hex.wanshiwu.v2.widget.dsp.DKDSPExoMediaPlayer;
import java.util.Map;
import xyz.doikki.videoplayer.exo.ExoMediaSourceHelper;
import xyz.doikki.videoplayer.player.PlayerFactory;
import xyz.doikki.videoplayer.player.VideoView;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.player.KSExoVideoView */
/* loaded from: classes2.dex */
public class KSExoVideoView extends VideoView<DKDSPExoMediaPlayer> {

    /* renamed from: a */
    public MediaSource f30200a;

    /* renamed from: b */
    public boolean f30201b;

    /* renamed from: c */
    public LoadControl f30202c;

    /* renamed from: d */
    public RenderersFactory f30203d;

    /* renamed from: e */
    public TrackSelector f30204e;

    /* renamed from: f */
    public ExoMediaSourceHelper f30205f = ExoMediaSourceHelper.getInstance(getContext());

    public KSExoVideoView(Context context) {
        super(context);
        setPlayerFactory(new PlayerFactory<DKDSPExoMediaPlayer>() { // from class: com.hex.wanshiwu.v2.nidongde.ks.dsp.player.KSExoVideoView.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // xyz.doikki.videoplayer.player.PlayerFactory
            public DKDSPExoMediaPlayer createPlayer(Context context2) {
                return new DKDSPExoMediaPlayer(context2);
            }
        });
    }

    @Override // xyz.doikki.videoplayer.player.VideoView
    public boolean prepareDataSource() {
        MediaSource mediaSource = this.f30200a;
        if (mediaSource == null) {
            return false;
        }
        ((DKDSPExoMediaPlayer) this.mMediaPlayer).m8802a(mediaSource);
        return true;
    }

    public void setCacheEnabled(boolean z) {
        this.f30201b = z;
    }

    @Override // xyz.doikki.videoplayer.player.VideoView
    public void setInitOptions() {
        super.setInitOptions();
        ((DKDSPExoMediaPlayer) this.mMediaPlayer).setLoadControl(this.f30202c);
        ((DKDSPExoMediaPlayer) this.mMediaPlayer).setRenderersFactory(this.f30203d);
        ((DKDSPExoMediaPlayer) this.mMediaPlayer).setTrackSelector(this.f30204e);
    }

    public void setLoadControl(LoadControl loadControl) {
        this.f30202c = loadControl;
    }

    public void setMediaSource(MediaSource mediaSource) {
        this.f30200a = mediaSource;
    }

    public void setRenderersFactory(RenderersFactory renderersFactory) {
        this.f30203d = renderersFactory;
    }

    public void setTrackSelector(TrackSelector trackSelector) {
        this.f30204e = trackSelector;
    }

    @Override // xyz.doikki.videoplayer.player.VideoView
    public void setUrl(String str, Map<String, String> map) {
        this.f30200a = AbstractMovieApplication.fetchKSMediaSource(str);
    }

    public KSExoVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setPlayerFactory(new PlayerFactory<DKDSPExoMediaPlayer>() { // from class: com.hex.wanshiwu.v2.nidongde.ks.dsp.player.KSExoVideoView.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // xyz.doikki.videoplayer.player.PlayerFactory
            public DKDSPExoMediaPlayer createPlayer(Context context2) {
                return new DKDSPExoMediaPlayer(context2);
            }
        });
    }

    public KSExoVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setPlayerFactory(new PlayerFactory<DKDSPExoMediaPlayer>() { // from class: com.hex.wanshiwu.v2.nidongde.ks.dsp.player.KSExoVideoView.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // xyz.doikki.videoplayer.player.PlayerFactory
            public DKDSPExoMediaPlayer createPlayer(Context context2) {
                return new DKDSPExoMediaPlayer(context2);
            }
        });
    }
}
