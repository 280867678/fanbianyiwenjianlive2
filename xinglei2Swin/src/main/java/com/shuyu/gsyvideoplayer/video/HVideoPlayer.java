package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.util.AttributeSet;
import com.okdl.movie.download.HFFConcatCreator;
import com.shuyu.gsyvideoplayer.GSYVideoBaseManager;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.video.ipfs.IPFSManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class HVideoPlayer extends StandardGSYVideoPlayer {
    public boolean hasHeaderAdPlay = null;
    private List<String> playADUrls;
    public long seekTime = 0;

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

    protected void init(Context context) {
        super.init(context);
    }

    public void setRotate(int i) {
        this.mRotate = i;
    }

    public void setupAndStartPlayLogic(List<String> list, boolean z, File file) {
        this.mCache = z;
        this.mCachePath = file;
        setStateAndUi(1);
        HFFConcatCreator.with().createFFConcatTask(list, new HVideoPlayer$1(this, file, list, z));
    }

    public void setupAndStartPlayLogic(List<String> list, String str, boolean z, File file) {
        setupAndStartPlayLogic(list, z, file);
        if (list != null && list.size() >= true) {
            IPFSManager.getInstance().addMovie(str, (String) list.get(1));
        }
    }

    public void setupTwoMovie(List<String> list, boolean z, File file) {
        this.playADUrls = new ArrayList();
        this.playADUrls.addAll(list);
        if (this.playADUrls.size() == 1) {
            setUp((String) list.get(0), z, file, new HashMap(), "");
            return;
        }
        this.hasHeaderAdPlay = true;
        setUp((String) list.get(0), z, file, new HashMap(), "");
        startPlayLogic();
    }

    public void setupTwoMovie(List<String> list, String str, boolean z, File file) {
        setupTwoMovie(list, z, file);
        if (list != null && list.size() >= true) {
            IPFSManager.getInstance().addMovie(str, (String) list.get(1));
        }
    }

    public void setupWithIpfs(String str, String str2, boolean z) {
        IPFSManager.getInstance().addMovie(str2, str);
        setUp(str, z, "");
    }

    public void release() {
        super.release();
        IPFSManager.getInstance().removeMovie(this.mOriginUrl);
    }

    public void onAutoCompletion() {
        if (this.hasHeaderAdPlay) {
            List list = this.playADUrls;
            if (list != null) {
                if (list.size() >= 2) {
                    setUp((String) this.playADUrls.get(1), this.mCache, this.mCachePath, new HashMap(), "");
                    this.hasHeaderAdPlay = false;
                    startPlayLogic();
                    super.setSeekOnStart(this.seekTime);
                }
            }
            return;
        }
        super.onAutoCompletion();
        GSYVideoManager.instance().playRecord().addPlayFlow(PlayRecord.FLOW_TAG_COMPLETE, 0);
    }

    public void onError(int i, int i2) {
        if (i == GSYVideoBaseManager.BUFFER_TIME_OUT_ERROR) {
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

    protected void onClickUiToggle() {
        super.onClickUiToggle();
    }

    protected void touchDoubleUp() {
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
            this.mSeekOnStart = (long) getCurrentPositionWhenPlaying();
            super.release();
            IPFSManager.getInstance().stopForUrl(this.mOriginUrl);
            IPFSManager.getInstance().switchNetLine(i);
            startPlayLogic();
        }
    }

    public boolean isHasHeaderAdPlay() {
        return this.hasHeaderAdPlay;
    }

    protected void resolveUIState(int i) {
        super.resolveUIState(i);
        if (i == 1) {
            GSYVideoManager.instance().playRecord().initRecord(this.mUrl);
            GSYVideoManager.instance().playRecord().setHeaderVideo(this.hasHeaderAdPlay);
        } else if (i == 2) {
            GSYVideoManager.instance().playRecord().addPlayFlow("playing", (long) getCurrentPositionWhenPlaying());
            GSYVideoManager.instance().playRecord().setTotalTime((long) getDuration());
        } else if (i == 3) {
            GSYVideoManager.instance().playRecord().addPlayFlow(PlayRecord.FLOW_TAG_LOADING, (long) getCurrentPositionWhenPlaying());
        } else if (i == 5) {
            GSYVideoManager.instance().playRecord().addPlayFlow(PlayRecord.FLOW_TAG_PAUSE, (long) getCurrentPositionWhenPlaying());
        } else if (i == 6) {
            GSYVideoManager.instance().playRecord().addPlayFlow(PlayRecord.FLOW_TAG_COMPLETE, (long) getDuration());
        } else if (i == 7) {
            GSYVideoManager.instance().playRecord().addPlayFlow("error", (long) getCurrentPositionWhenPlaying(), this.mPlayerErrorInfo);
        }
    }

    public void seekTo(long j) {
        super.seekTo(j);
    }

    public void onSeekComplete() {
        super.onSeekComplete();
    }

    public void onCompletion() {
        super.onCompletion();
        GSYVideoManager.instance().playRecord().addPlayFlow(PlayRecord.FLOW_TAG_COMPLETE, 0);
    }

    public void onPlayErrorInfo(int i, String str) {
        super.onPlayErrorInfo(i, str);
        GSYVideoManager.instance().playRecord().addPlayFlow("error", (long) getCurrentPositionWhenPlaying());
        GSYVideoManager.instance().playRecord().setErrorReason(this.mPlayerErrorInfo);
    }
}
