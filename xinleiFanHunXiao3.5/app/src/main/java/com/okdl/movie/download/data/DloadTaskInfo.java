package com.okdl.movie.download.data;

import com.common.use.util.StringUtils;
import com.okdl.movie.download.api.TaskState;
import com.okdl.movie.download.data.MovieInfo;
import kotlin.text.Typography;
import timber.log.Timber;

/* loaded from: classes8.dex */
public class DloadTaskInfo<E extends MovieInfo> {
    private Long createTaskTime;
    private long dloadSize;
    private int dloadTsCount;
    private int downPercent;
    @TaskState.TaskDloadState
    private int downState = 0;

    /* renamed from: id */
    private String f1463id;
    private MovieDloadInfo<E> movieDloadInfo;
    private String moviePath;
    private String movieUrl;
    private String netSpeed;
    private String originUrl;

    public DloadTaskInfo(String str) {
        this.movieUrl = str;
    }

    public String getId() {
        return this.f1463id;
    }

    public void setId(String str) {
        this.f1463id = str;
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

    @TaskState.TaskDloadState
    public int getDownState() {
        return this.downState;
    }

    public void setDownState(@TaskState.TaskDloadState int i) {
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
        Timber.Tree tag = Timber.tag("DDDD");
        tag.mo18i("dloadSize:" + j, new Object[0]);
    }

    public void calDloadPercent() {
        MovieDloadInfo<E> movieDloadInfo = this.movieDloadInfo;
        if (movieDloadInfo != null) {
            int totalTsCount = movieDloadInfo.getTotalTsCount();
            int i = (int) ((this.dloadTsCount / totalTsCount) * 100.0f);
            if (i > 100) {
                i = 100;
            }
            this.downPercent = i;
            Timber.Tree tag = Timber.tag("DDDD");
            tag.mo18i("totalTsSize:" + totalTsCount + " dloadTsCount:" + this.dloadTsCount + " downPercent:" + this.downPercent, new Object[0]);
        }
    }

    public String toString() {
        return "{\"id\":\"" + this.f1463id + Typography.quote + ",\"movieUrl\":\"" + this.movieUrl + Typography.quote + ",\"originUrl\":\"" + this.originUrl + Typography.quote + ",\"movieDloadInfo\":" + this.movieDloadInfo + ",\"moviePath\":\"" + this.moviePath + Typography.quote + ",\"downPercent\":" + this.downPercent + ",\"dloadSize\":" + this.dloadSize + ",\"dloadTsCount\":" + this.dloadTsCount + ",\"netSpeed\":\"" + this.netSpeed + Typography.quote + ",\"downState\":" + this.downState + ",\"createTaskTime\":" + this.createTaskTime + '}';
    }
}
