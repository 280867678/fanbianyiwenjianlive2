package com.niming.weipa.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity
/* loaded from: classes2.dex */
public class PostWork implements Serializable {
    @Ignore
    public static final int STATUS_DRAFT = -2;
    @Ignore
    public static final int STATUS_FAILED = 3;
    @Ignore
    public static final int STATUS_PENDING = -1;
    @Ignore
    public static final int STATUS_PROGESS = 1;
    @Ignore
    public static final int STATUS_SUCCESS = 2;
    private int coins;
    private String content;
    private int coverProgress;
    private long coverSize;
    private long duration;
    @PrimaryKey(autoGenerate = true)

    /* renamed from: id */
    private long f27049id;
    private String localCover;
    private String localVideo;
    private int progress;
    private String remoteCover;
    private String remoteVideoName;
    private String remoteVideoPath;
    private int status;
    private String topic_id;
    private String type;
    private int videoProgress;
    private long videoSize;
    private String workId;

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public String getTopic_id() {
        return this.topic_id;
    }

    public void setTopic_id(String str) {
        this.topic_id = str;
    }

    public int getProgress() {
        return this.progress;
    }

    public void setProgress(int i) {
        this.progress = i;
    }

    public long getId() {
        return this.f27049id;
    }

    public void setId(long j) {
        this.f27049id = j;
    }

    public String getLocalCover() {
        return this.localCover;
    }

    public void setLocalCover(String str) {
        this.localCover = str;
    }

    public String getLocalVideo() {
        return this.localVideo;
    }

    public void setLocalVideo(String str) {
        this.localVideo = str;
    }

    public String getRemoteCover() {
        return this.remoteCover;
    }

    public void setRemoteCover(String str) {
        this.remoteCover = str;
    }

    public String getRemoteVideoPath() {
        return this.remoteVideoPath;
    }

    public void setRemoteVideoPath(String str) {
        this.remoteVideoPath = str;
    }

    public String getRemoteVideoName() {
        return this.remoteVideoName;
    }

    public void setRemoteVideoName(String str) {
        this.remoteVideoName = str;
    }

    public int getCoverProgress() {
        return this.coverProgress;
    }

    public void setCoverProgress(int i) {
        this.coverProgress = i;
    }

    public int getVideoProgress() {
        return this.videoProgress;
    }

    public void setVideoProgress(int i) {
        this.videoProgress = i;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getWorkId() {
        return this.workId;
    }

    public void setWorkId(String str) {
        this.workId = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public long getDuration() {
        return this.duration;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public long getCoverSize() {
        return this.coverSize;
    }

    public void setCoverSize(long j) {
        this.coverSize = j;
    }

    public long getVideoSize() {
        return this.videoSize;
    }

    public void setVideoSize(long j) {
        this.videoSize = j;
    }
}
