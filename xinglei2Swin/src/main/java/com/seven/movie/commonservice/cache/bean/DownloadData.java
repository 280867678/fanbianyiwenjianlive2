package com.seven.movie.commonservice.cache.bean;

import com.common.use.util.StringUtils;
import com.okdl.movie.download.data.MovieInfo;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumq;
import java.io.Serializable;
import java.util.Date;
import kotlin.text.Typography;

public class DownloadData extends MovieInfo implements Serializable {
    public static final int SHORT_VIDEO = 2;
    private long addTime;
    private String describe;
    private long downloadSize;
    private int downloadState;
    private String id;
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
        downloadData.id = String.valueOf(i);
        long j2 = (long) i;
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
        int i7 = i;
        int i8 = i2;
        DownloadData downloadData = new DownloadData();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append("_");
        stringBuilder.append(i2);
        downloadData.id = stringBuilder.toString();
        downloadData.videoInfoId = (long) i7;
        downloadData.videoId = (long) i8;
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
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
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
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"id\":\"");
        stringBuilder.append(this.id);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"videoInfoId\":");
        stringBuilder.append(this.videoInfoId);
        stringBuilder.append(",\"videoId\":");
        stringBuilder.append(this.videoId);
        stringBuilder.append(",\"type\":");
        stringBuilder.append(this.type);
        stringBuilder.append(",\"videoPreviewUrl\":\"");
        stringBuilder.append(this.videoPreviewUrl);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"videoTitle\":\"");
        stringBuilder.append(this.videoTitle);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"videoUrl\":\"");
        stringBuilder.append(this.videoUrl);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"videoDuration\":");
        stringBuilder.append(this.videoDuration);
        stringBuilder.append(",\"totalSize\":");
        stringBuilder.append(this.totalSize);
        stringBuilder.append(",\"addTime\":");
        stringBuilder.append(this.addTime);
        stringBuilder.append(",\"quality\":\"");
        stringBuilder.append(this.quality);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"describe\":\"");
        stringBuilder.append(this.describe);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"vodNumber\":\"");
        stringBuilder.append(this.vodNumber);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"sortNum\":");
        stringBuilder.append(this.sortNum);
        stringBuilder.append(",\"period\":\"");
        stringBuilder.append(this.period);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"subTitle\":\"");
        stringBuilder.append(this.subTitle);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"serialCoverUrl\":\"");
        stringBuilder.append(this.serialCoverUrl);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"labelUrl\":\"");
        stringBuilder.append(this.labelUrl);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"isDownloadedAlbum\":");
        stringBuilder.append(this.isDownloadedAlbum);
        stringBuilder.append(",\"rotate\":");
        stringBuilder.append(this.rotate);
        stringBuilder.append(",\"infoPath\":\"");
        stringBuilder.append(this.infoPath);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"localPath\":\"");
        stringBuilder.append(this.localPath);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"downloadSize\":");
        stringBuilder.append(this.downloadSize);
        stringBuilder.append(",\"isFinish\":");
        stringBuilder.append(this.isFinish);
        stringBuilder.append(",\"downloadState\":");
        stringBuilder.append(this.downloadState);
        stringBuilder.append(",\"watchSize\":");
        stringBuilder.append(this.watchSize);
        stringBuilder.append(",\"speed\":");
        stringBuilder.append(this.speed);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
