package com.shuyu.gsyvideoplayer.model;

import android.text.TextUtils;
import com.danikula.videocache.server.ProxyCacheUtils;
import com.seven.movie.common.utils.IOUtils;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class PlayRecord {
    public static final String FLOW_TAG_COMPLETE = "complete";
    public static final String FLOW_TAG_ERROR = "error";
    public static final String FLOW_TAG_LOADING = "loading";
    public static final String FLOW_TAG_PAUSE = "pause";
    public static final String FLOW_TAG_PLAYING = "playing";
    public static final String FLOW_TAG_PREPARE = "prepare";
    public static final String FLOW_TAG_SEEK = "seek";
    private String errorReason;
    private boolean isHeaderVideo;
    private boolean isLooper;
    private volatile long lastTime;
    private int playDuration;
    private int playTime;
    private long startTime;
    private long totalTime;
    private int videoId;
    private String videoInfo;
    private String videoUrl;
    private List<String> playFlow = new ArrayList();
    private String lastPlayState = "";

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public long getTotalTime() {
        return this.totalTime;
    }

    public void setTotalTime(long j) {
        if (j >= 0) {
            this.totalTime = j;
        }
    }

    public long getStartTime() {
        return this.startTime;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public int getPlayTime() {
        return this.playTime;
    }

    public void setPlayTime(int i) {
        this.playTime = i;
    }

    public List<String> getPlayFlow() {
        return this.playFlow;
    }

    public void setPlayFlow(List<String> list) {
        this.playFlow = list;
    }

    public int getPlayDuration() {
        return this.playDuration;
    }

    public void setPlayDuration(int i) {
        this.playDuration = i;
    }

    public void setLastTime(long j) {
        this.lastTime = j;
    }

    public boolean isHeaderVideo() {
        return this.isHeaderVideo;
    }

    public void setHeaderVideo(boolean z) {
        this.isHeaderVideo = z;
    }

    public boolean isLooper() {
        return this.isLooper;
    }

    public void setLooper(boolean z) {
        this.isLooper = z;
    }

    public String getErrorReason() {
        return this.errorReason;
    }

    public void setErrorReason(String str) {
        this.errorReason = str;
    }

    public String getVideoInfo() {
        return this.videoInfo;
    }

    public void setVideoInfo(String str) {
        this.videoInfo = str;
    }

    public int getVideoId() {
        return this.videoId;
    }

    public void setVideoId(int i) {
        this.videoId = i;
    }

    public void initRecord(String str) {
        if (!this.isLooper) {
            this.videoUrl = str;
            this.totalTime = 0L;
            this.playTime = 0;
            this.playDuration = 0;
            this.lastPlayState = "";
            this.startTime = System.currentTimeMillis();
            List<String> list = this.playFlow;
            if (list == null) {
                this.playFlow = new ArrayList();
            } else {
                list.clear();
            }
            addPlayFlow(FLOW_TAG_PREPARE, 0L);
        }
    }

    public void addPlayFlow(String str, long j) {
        if (!this.isHeaderVideo) {
            if (this.playFlow == null) {
                this.playFlow = new ArrayList();
            }
            if (!TextUtils.isEmpty(str)) {
                String stringForTime = CommonUtil.stringForTime((int) j);
                StringBuffer stringBuffer = new StringBuffer();
                if (str.equals(FLOW_TAG_COMPLETE)) {
                    stringBuffer.append(str);
                } else {
                    stringBuffer.append(str);
                    stringBuffer.append("#");
                    stringBuffer.append(stringForTime);
                }
                this.playFlow.add(stringBuffer.toString());
                playState(str);
            }
        }
    }

    public void addPlayFlow(String str, long j, String str2) {
        if (!this.isHeaderVideo) {
            if (this.playFlow == null) {
                this.playFlow = new ArrayList();
            }
            if (!TextUtils.isEmpty(str)) {
                String stringForTime = CommonUtil.stringForTime((int) j);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append("#");
                stringBuffer.append(str2);
                stringBuffer.append("#");
                stringBuffer.append(stringForTime);
                this.playFlow.add(stringBuffer.toString());
                playState(str);
            }
        }
    }

    public void addPlayFlowSeekTo(String str, long j, long j2) {
        if (!this.isHeaderVideo) {
            if (this.playFlow == null) {
                this.playFlow = new ArrayList();
            }
            if (!TextUtils.isEmpty(str) && j2 >= 0) {
                String stringForTime = CommonUtil.stringForTime((int) j);
                String stringForTime2 = CommonUtil.stringForTime((int) j2);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append("#");
                stringBuffer.append(stringForTime);
                stringBuffer.append("#");
                stringBuffer.append(stringForTime2);
                this.playFlow.add(stringBuffer.toString());
                playState(str);
            }
        }
    }

    private void playState(String str) {
        if (this.lastPlayState.equals("playing") || str.equals("playing") || str.equals(FLOW_TAG_COMPLETE)) {
            calDurationPlayTime();
        }
        if (!str.equals("playing")) {
            this.lastTime = 0L;
        }
        this.lastPlayState = str;
    }

    private void calDurationPlayTime() {
        if (this.lastTime == 0) {
            this.lastTime = System.currentTimeMillis();
            return;
        }
        this.playDuration = (int) (this.playDuration + (System.currentTimeMillis() - this.lastTime));
        this.lastTime = System.currentTimeMillis();
    }

    public String toString() {
        if (this.isHeaderVideo) {
            return "play header video !!";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\n\n");
        sb.append("play start");
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        if (this.videoId != 0) {
            sb.append("videoId:");
            sb.append(this.videoId);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (!TextUtils.isEmpty(this.errorReason)) {
            sb.append("errorReason:");
            sb.append(this.errorReason);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        sb.append("url:");
        sb.append(ProxyCacheUtils.decode(this.videoUrl));
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append("totalDuration:");
        sb.append(CommonUtil.stringForTime((int) this.totalTime));
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append("playDuration:");
        sb.append(CommonUtil.stringForTime(this.playDuration));
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append("playFlow:");
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        for (String str : this.playFlow) {
            sb.append(str);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (!TextUtils.isEmpty(this.videoInfo)) {
            sb.append("videoInfo:");
            sb.append(this.videoInfo);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        sb.append("play finish");
        sb.append("\n\n");
        return sb.toString();
    }
}
