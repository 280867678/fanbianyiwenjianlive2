package com.okdl.movie.download.data;

import com.common.use.util.StringUtils;
import com.okdl.movie.download.api.TaskState$TaskDloadState;
import kotlin.text.Typography;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class DloadTaskInfo<E extends MovieInfo> {
    private Long createTaskTime;
    private long dloadSize;
    private int dloadTsCount;
    private int downPercent;
    @TaskState$TaskDloadState
    private int downState = 0;
    private String id;
    private MovieDloadInfo<E> movieDloadInfo;
    private String moviePath;
    private String movieUrl;
    private String netSpeed;
    private String originUrl;

    public DloadTaskInfo(String str) {
        this.movieUrl = str;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getMovieUrl() {
        return this.movieUrl;
    }

    public void setMovieUrl(String str) {
        this.movieUrl = str;
    }

    public MovieDloadInfo getMovieDloadInfo() {
        return this.movieDloadInfo;
    }

    public void setMovieDloadInfo(MovieDloadInfo movieDloadInfo) {
        this.movieDloadInfo = movieDloadInfo;
    }

    public int getDownPercent() {
        return this.downPercent;
    }

    public void setDownPercent(int i) {
        this.downPercent = i;
    }

    @TaskState$TaskDloadState
    public int getDownState() {
        return this.downState;
    }

    public void setDownState(@TaskState$TaskDloadState int i) {
        this.downState = i;
    }

    public Long getCreateTaskTime() {
        return this.createTaskTime;
    }

    public void setCreateTaskTime(Long l) {
        this.createTaskTime = l;
    }

    public String getMoviePath() {
        return this.moviePath;
    }

    public void setMoviePath(String str) {
        this.moviePath = str;
    }

    public long getDloadSize() {
        return this.dloadSize;
    }

    public synchronized void setDloadSize(long j) {
        this.dloadSize = j;
    }

    public String getOriginUrl() {
        return this.originUrl;
    }

    public void setOriginUrl(String str) {
        this.originUrl = str;
    }

    public String getNetSpeed() {
        if (StringUtils.isEmpty(this.netSpeed)) {
            this.netSpeed = "0 B/S";
        }
        return this.netSpeed;
    }

    public void setNetSpeed(String str) {
        this.netSpeed = str;
    }

    public int getDloadTsCount() {
        return this.dloadTsCount;
    }

    public synchronized void setDloadTsCount(int i) {
        this.dloadTsCount = i;
    }

    public synchronized void addDloadLocalTs() {
        this.dloadTsCount++;
    }

    public void addDloadSize(long j) {
        setDloadSize(this.dloadSize + j);
    }

    public void calDloadPercent() {
        MovieDloadInfo movieDloadInfo = this.movieDloadInfo;
        if (movieDloadInfo != null) {
            int totalTsCount = movieDloadInfo.getTotalTsCount();
            int i = (int) ((((float) this.dloadTsCount) / ((float) totalTsCount)) * 100.0f);
            if (i > 100) {
                i = 100;
            }
            this.downPercent = i;
            Tree tag = Timber.tag("DDDD");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("totalTsSize:");
            stringBuilder.append(totalTsCount);
            stringBuilder.append(" dloadTsCount:");
            stringBuilder.append(this.dloadTsCount);
            stringBuilder.append(" downPercent:");
            stringBuilder.append(this.downPercent);
            tag.i(stringBuilder.toString(), new Object[0]);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"id\":\"");
        stringBuilder.append(this.id);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"movieUrl\":\"");
        stringBuilder.append(this.movieUrl);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"originUrl\":\"");
        stringBuilder.append(this.originUrl);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"movieDloadInfo\":");
        stringBuilder.append(this.movieDloadInfo);
        stringBuilder.append(",\"moviePath\":\"");
        stringBuilder.append(this.moviePath);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"downPercent\":");
        stringBuilder.append(this.downPercent);
        stringBuilder.append(",\"dloadSize\":");
        stringBuilder.append(this.dloadSize);
        stringBuilder.append(",\"dloadTsCount\":");
        stringBuilder.append(this.dloadTsCount);
        stringBuilder.append(",\"netSpeed\":\"");
        stringBuilder.append(this.netSpeed);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"downState\":");
        stringBuilder.append(this.downState);
        stringBuilder.append(",\"createTaskTime\":");
        stringBuilder.append(this.createTaskTime);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
