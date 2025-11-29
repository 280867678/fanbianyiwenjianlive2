package com.aliyun.player.nativeclass;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class MediaInfo {
    public String mVideoId = "";
    public String mTitle = "";
    public int mDuration = 0;
    public String mStatus = "";
    public String mCoverUrl = "";
    public String mMediaType = "";
    public String mTransCodeMode = "FastTranscode";
    public long mTotalBitrate = 0;
    public List<TrackInfo> mTrackInfos = new ArrayList();
    public List<Thumbnail> mThumbnailList = new ArrayList();

    private Object[] getTrackInfoArray() {
        return this.mTrackInfos.toArray();
    }

    private void setThumbnailList(Thumbnail[] thumbnailArr) {
        if (thumbnailArr != null && thumbnailArr.length > 0) {
            this.mThumbnailList.addAll(Arrays.asList(thumbnailArr));
        }
    }

    public String getCoverUrl() {
        return this.mCoverUrl;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public String getMediaType() {
        return this.mMediaType;
    }

    public String getStatus() {
        return this.mStatus;
    }

    public List<Thumbnail> getThumbnailList() {
        return this.mThumbnailList;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public long getTotalBitrate() {
        return this.mTotalBitrate;
    }

    public List<TrackInfo> getTrackInfos() {
        return this.mTrackInfos;
    }

    public String getTransCodeMode() {
        return this.mTransCodeMode;
    }

    public String getVideoId() {
        return this.mVideoId;
    }

    public void setDuration(int i) {
        this.mDuration = i;
    }

    public void setTrackInfos(TrackInfo[] trackInfoArr) {
        if (trackInfoArr != null && trackInfoArr.length > 0) {
            this.mTrackInfos.addAll(Arrays.asList(trackInfoArr));
        }
    }
}
