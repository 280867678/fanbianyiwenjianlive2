package com.seven.movie.commonservice.cache.bean;

import com.common.use.util.StringUtils;
import com.okdl.movie.download.data.MovieInfo;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumq;
import java.io.Serializable;
import java.util.Date;
import kotlin.text.Typography;

/* loaded from: classes10.dex */
public class DownloadData extends MovieInfo implements Serializable {
    public static final int SHORT_VIDEO = 2;
    private long addTime;
    private String describe;
    private long downloadSize;
    private int downloadState;

    /* renamed from: id */
    private String f1910id;
    private String infoPath;
    private boolean isDownloadedAlbum;
    private boolean isFinish;
    private String labelUrl;
    private String localPath;
    private String period;
    private String quality;
    private int rotate;
    private String serialCoverUrl;
    private int sortNum;
    private long speed;
    private String subTitle;
    private long totalSize;
    private int type;
    private int videoDuration;
    private long videoId;
    private long videoInfoId;
    private String videoPreviewUrl;
    private String videoTitle;
    private String videoUrl;
    private String vodNumber;
    private int watchSize;

    public static DownloadData createData(String str, int i, int i2, String str2, int i3, String str3, String str4, String str5, long j, int i4, int i5, String str6) {
        DownloadData downloadData = new DownloadData();
        downloadData.f1910id = String.valueOf(i);
        long j2 = i;
        downloadData.videoInfoId = j2;
        downloadData.videoId = j2;
        downloadData.type = i2;
        downloadData.videoPreviewUrl = SessionManager.getDefault().getImgHost(str2);
        downloadData.videoTitle = str;
        downloadData.videoUrl = str5;
        downloadData.videoDuration = i3;
        downloadData.totalSize = j;
        downloadData.addTime = new Date().getTime();
        downloadData.quality = Integer.toString(i4);
        downloadData.vodNumber = str3;
        downloadData.describe = str4;
        downloadData.rotate = i5;
        downloadData.labelUrl = str6;
        return downloadData;
    }

    public static DownloadData createData(int i, int i2, int i3, String str, String str2, String str3, int i4, int i5, long j, int i6, String str4, String str5, String str6) {
        DownloadData downloadData = new DownloadData();
        downloadData.f1910id = i + "_" + i2;
        downloadData.videoInfoId = (long) i;
        downloadData.videoId = (long) i2;
        downloadData.type = i3;
        downloadData.videoPreviewUrl = str;
        downloadData.videoTitle = str2;
        downloadData.videoUrl = str3;
        downloadData.videoDuration = i4;
        downloadData.sortNum = i5;
        downloadData.totalSize = j;
        downloadData.quality = Integer.toString(i6);
        downloadData.period = str4;
        downloadData.subTitle = str5;
        downloadData.serialCoverUrl = str6;
        return downloadData;
    }

    public String getLabelUrl() {
        return this.labelUrl;
    }

    public void setLabelUrl(String str) {
        this.labelUrl = str;
    }

    public String getInfoPath() {
        return this.infoPath;
    }

    public void setInfoPath(String str) {
        this.infoPath = str;
    }

    public long getSpeed() {
        return this.speed;
    }

    public String getQuality() {
        return this.quality;
    }

    public void setQuality(String str) {
        this.quality = str;
    }

    public void setSpeed(long j) {
        this.speed = j;
    }

    public String getId() {
        return this.f1910id;
    }

    public void setId(String str) {
        this.f1910id = str;
    }

    public long getVideoInfoId() {
        return this.videoInfoId;
    }

    public void setVideoInfoId(long j) {
        this.videoInfoId = j;
    }

    public long getVideoId() {
        return this.videoId;
    }

    public void setVideoId(long j) {
        this.videoId = j;
    }

    public int getType() {
        return this.type;
    }

    public String getPhotoType() {
        return this.type == 6 ? PhotoAlbumq.SHORT_VIDEO : PhotoAlbumq.MOVIE;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getVideoPreviewUrl() {
        return StringUtils.emptyString(this.videoPreviewUrl);
    }

    public void setVideoPreviewUrl(String str) {
        this.videoPreviewUrl = str;
    }

    public String getVideoTitle() {
        return StringUtils.emptyString(this.videoTitle);
    }

    public void setVideoTitle(String str) {
        this.videoTitle = str;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public int getVideoDuration() {
        return this.videoDuration;
    }

    public void setVideoDuration(int i) {
        this.videoDuration = i;
    }

    public int getSortNum() {
        return this.sortNum;
    }

    public void setSortNum(int i) {
        this.sortNum = i;
    }

    public long getTotalSize() {
        return this.totalSize * 1024;
    }

    public void setTotalSize(long j) {
        this.totalSize = j;
    }

    public long getDownloadSize() {
        return this.downloadSize;
    }

    public void setDownloadSize(long j) {
        this.downloadSize = j;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public boolean isFinish() {
        return this.isFinish;
    }

    public void setFinish(boolean z) {
        this.isFinish = z;
    }

    public int getWatchSize() {
        return this.watchSize;
    }

    public void setWatchSize(int i) {
        this.watchSize = i;
    }

    public long getAddTime() {
        return this.addTime;
    }

    public void setAddTime(long j) {
        this.addTime = j;
    }

    public String getPeriod() {
        return this.period;
    }

    public void setPeriod(String str) {
        this.period = str;
    }

    public int getDownloadState() {
        return this.downloadState;
    }

    public void setDownloadState(int i) {
        this.downloadState = i;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public String getSerialCoverUrl() {
        return this.serialCoverUrl;
    }

    public void setSerialCoverUrl(String str) {
        this.serialCoverUrl = str;
    }

    public String getDescribe() {
        return this.describe;
    }

    public void setDescribe(String str) {
        this.describe = str;
    }

    public String getVodNumber() {
        return this.vodNumber;
    }

    public void setVodNumber(String str) {
        this.vodNumber = str;
    }

    public boolean isDownloadedAlbum() {
        return this.isDownloadedAlbum;
    }

    public void setDownloadedAlbum(boolean z) {
        this.isDownloadedAlbum = z;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public String toString() {
        return "{\"id\":\"" + this.f1910id + Typography.quote + ",\"videoInfoId\":" + this.videoInfoId + ",\"videoId\":" + this.videoId + ",\"type\":" + this.type + ",\"videoPreviewUrl\":\"" + this.videoPreviewUrl + Typography.quote + ",\"videoTitle\":\"" + this.videoTitle + Typography.quote + ",\"videoUrl\":\"" + this.videoUrl + Typography.quote + ",\"videoDuration\":" + this.videoDuration + ",\"totalSize\":" + this.totalSize + ",\"addTime\":" + this.addTime + ",\"quality\":\"" + this.quality + Typography.quote + ",\"describe\":\"" + this.describe + Typography.quote + ",\"vodNumber\":\"" + this.vodNumber + Typography.quote + ",\"sortNum\":" + this.sortNum + ",\"period\":\"" + this.period + Typography.quote + ",\"subTitle\":\"" + this.subTitle + Typography.quote + ",\"serialCoverUrl\":\"" + this.serialCoverUrl + Typography.quote + ",\"labelUrl\":\"" + this.labelUrl + Typography.quote + ",\"isDownloadedAlbum\":" + this.isDownloadedAlbum + ",\"rotate\":" + this.rotate + ",\"infoPath\":\"" + this.infoPath + Typography.quote + ",\"localPath\":\"" + this.localPath + Typography.quote + ",\"downloadSize\":" + this.downloadSize + ",\"isFinish\":" + this.isFinish + ",\"downloadState\":" + this.downloadState + ",\"watchSize\":" + this.watchSize + ",\"speed\":" + this.speed + '}';
    }
}
