package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.util.AttributeSet;
import com.okdl.movie.download.HFFConcatCreator;
import com.okdl.movie.download.api.FFConcatListener;
import com.okdl.movie.download.data.FFConcat;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.video.ipfs.IPFSManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import timber.log.Timber;

/* loaded from: classes.dex */
public class HVideoPlayer extends StandardGSYVideoPlayer {
    private List<String> playADUrls;
    public boolean hasHeaderAdPlay = false;
    public long seekTime = 0;
    protected int playErrorState = -1;

    public void showPlayingBufferTimeout() {
    }

    public HVideoPlayer(Context context) {
        super(context);
    }

    public HVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
    }

    public void setRotate(int i) {
        this.mRotate = i;
    }

    public void setupAndStartPlayLogic(final List<String> list, final boolean z, final File file) {
        this.mCache = z;
        this.mCachePath = file;
        setStateAndUi(1);
        HFFConcatCreator.with().createFFConcatTask(list, new FFConcatListener() { // from class: com.shuyu.gsyvideoplayer.video.HVideoPlayer.1
            @Override // com.okdl.movie.download.api.FFConcatListener
            public void onCreateFFconcatSuccess(FFConcat fFConcat) {
                HVideoPlayer.this.setUp(fFConcat.getLocalUrl(), true, file, "");
                HVideoPlayer.this.startPlayLogic();
                Timber.tag("TTT").mo18i("onCreateFFconcatSuccess: play seemless", new Object[0]);
            }

            @Override // com.okdl.movie.download.api.FFConcatListener
            public void onCreateFFconcatFail(FFConcat fFConcat, int i) {
                HVideoPlayer.this.setupTwoMovie(list, z, file);
                HVideoPlayer.this.startPlayLogic();
                Timber.tag("TTT").mo18i("onCreateFFconcatFail: play two split movie", new Object[0]);
            }
        });
    }

    public void setupAndStartPlayLogic(List<String> list, String str, boolean z, File file) {
        setupAndStartPlayLogic(list, z, file);
        if (list != null && list.size() >= 1) {
            IPFSManager.getInstance().addMovie(str, list.get(1));
        }
    }

    public void setupTwoMovie(List<String> list, boolean z, File file) {
        this.playADUrls = new ArrayList();
        this.playADUrls.addAll(list);
        if (this.playADUrls.size() == 1) {
            setUp(list.get(0), z, file, new HashMap(), "");
            return;
        }
        this.hasHeaderAdPlay = true;
        setUp(list.get(0), z, file, new HashMap(), "");
        startPlayLogic();
    }

    public void setupTwoMovie(List<String> list, String str, boolean z, File file) {
        setupTwoMovie(list, z, file);
        if (list != null && list.size() >= 1) {
            IPFSManager.getInstance().addMovie(str, list.get(1));
        }
    }

    public void setupWithIpfs(String str, String str2, boolean z) {
        IPFSManager.getInstance().addMovie(str2, str);
        setUp(str, z, "");
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void release() {
        super.release();
        IPFSManager.getInstance().removeMovie(this.mOriginUrl);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onPrepared() {
        super.onPrepared();
        this.playErrorState = -1;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onAutoCompletion() {
        if (!this.hasHeaderAdPlay) {
            super.onAutoCompletion();
            GSYVideoManager.instance().playRecord().addPlayFlow(PlayRecord.FLOW_TAG_COMPLETE, 0L);
            return;
        }
        List<String> list = this.playADUrls;
        if (list != null && list.size() >= 2) {
            setUp(this.playADUrls.get(1), this.mCache, this.mCachePath, new HashMap(), "");
            this.hasHeaderAdPlay = false;
            startPlayLogic();
            super.setSeekOnStart(this.seekTime);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onError(int i, int i2) {
        if (this.hasHeaderAdPlay) {
            List<String> list = this.playADUrls;
            if (list != null && list.size() >= 2) {
                setUp(this.playADUrls.get(1), this.mCache, this.mCachePath, new HashMap(), "");
                this.hasHeaderAdPlay = false;
                startPlayLogic();
                super.setSeekOnStart(this.seekTime);
            }
        } else if (i == -192) {
            showPlayingBufferTimeout();
        } else {
            super.onError(i, i2);
        }
    }

    public void setSeekOnStart(long j, boolean z) {
        if (z) {
            this.seekTime = j;
        } else {
            super.setSeekOnStart(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void onClickUiToggle() {
        super.onClickUiToggle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchDoubleUp() {
        super.touchDoubleUp();
    }

    public void switchAutoNetLine() {
        startSwitchLine(1);
    }

    public void switchCDNLine() {
        startSwitchLine(2);
    }

    public void switchP2PLine() {
        startSwitchLine(3);
    }

    private void startSwitchLine(int i) {
        if (IPFSManager.getInstance().getNetworkLine() != i) {
            this.mSeekOnStart = getCurrentPositionWhenPlaying();
            super.release();
            IPFSManager.getInstance().stopForUrl(this.mOriginUrl);
            IPFSManager.getInstance().switchNetLine(i);
            startPlayLogic();
        }
    }

    public boolean isHasHeaderAdPlay() {
        return this.hasHeaderAdPlay;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void resolveUIState(int i) {
        super.resolveUIState(i);
        if (i == 1) {
            GSYVideoManager.instance().playRecord().initRecord(this.mUrl);
            GSYVideoManager.instance().playRecord().setHeaderVideo(this.hasHeaderAdPlay);
        } else if (i == 2) {
            GSYVideoManager.instance().playRecord().addPlayFlow("playing", getCurrentPositionWhenPlaying());
            GSYVideoManager.instance().playRecord().setTotalTime(getDuration());
        } else if (i == 3) {
            GSYVideoManager.instance().playRecord().addPlayFlow(PlayRecord.FLOW_TAG_LOADING, getCurrentPositionWhenPlaying());
        } else if (i == 5) {
            GSYVideoManager.instance().playRecord().addPlayFlow(PlayRecord.FLOW_TAG_PAUSE, getCurrentPositionWhenPlaying());
        } else if (i == 6) {
            GSYVideoManager.instance().playRecord().addPlayFlow(PlayRecord.FLOW_TAG_COMPLETE, getDuration());
        } else if (i == 7) {
            GSYVideoManager.instance().playRecord().addPlayFlow("error", getCurrentPositionWhenPlaying(), this.mPlayerErrorInfo);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void seekTo(long j) {
        super.seekTo(j);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onSeekComplete() {
        super.onSeekComplete();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onCompletion() {
        super.onCompletion();
        GSYVideoManager.instance().playRecord().addPlayFlow(PlayRecord.FLOW_TAG_COMPLETE, 0L);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onPlayErrorInfo(int i, String str) {
        this.playErrorState = i;
        if (this.hasHeaderAdPlay) {
            post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.HVideoPlayer.2
                @Override // java.lang.Runnable
                public void run() {
                    if (HVideoPlayer.this.playADUrls != null && HVideoPlayer.this.playADUrls.size() >= 2) {
                        HVideoPlayer hVideoPlayer = HVideoPlayer.this;
                        hVideoPlayer.setUp((String) HVideoPlayer.this.playADUrls.get(1), ((GSYVideoView) hVideoPlayer).mCache, ((GSYVideoView) HVideoPlayer.this).mCachePath, new HashMap(), "");
                        HVideoPlayer hVideoPlayer2 = HVideoPlayer.this;
                        hVideoPlayer2.hasHeaderAdPlay = false;
                        hVideoPlayer2.startPlayLogic();
                        HVideoPlayer hVideoPlayer3 = HVideoPlayer.this;
                        hVideoPlayer3.setSeekOnStart(hVideoPlayer3.seekTime);
                    }
                }
            });
            return;
        }
        super.onPlayErrorInfo(i, str);
        GSYVideoManager.instance().playRecord().addPlayFlow("error", getCurrentPositionWhenPlaying());
        GSYVideoManager.instance().playRecord().setErrorReason(this.mPlayerErrorInfo);
    }
}
