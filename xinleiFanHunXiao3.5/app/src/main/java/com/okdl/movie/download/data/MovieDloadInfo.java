package com.okdl.movie.download.data;

import com.okdl.movie.download.data.MovieInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Typography;

/* loaded from: classes8.dex */
public class MovieDloadInfo<E extends MovieInfo> {
    private String aesKey;
    private String baseUrl;
    private String fileName;
    private String m3u8Name;
    private E movieInfo;
    private String secretKey;
    private int secretKeyIndex;
    private int totalDuration;
    private int totalSize;
    private int totalTsCount;
    private List<TsInfo> tsInfos;
    private String type;
    private int watchTime;

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public void setBaseUrl(String str) {
        this.baseUrl = str;
    }

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public int getTotalDuration() {
        return this.totalDuration;
    }

    public int getTotalDurationMs() {
        return this.totalDuration * 1000;
    }

    public void setTotalDuration(int i) {
        this.totalDuration = i;
    }

    public List<TsInfo> getTsInfos() {
        if (this.tsInfos == null) {
            this.tsInfos = new ArrayList();
        }
        return this.tsInfos;
    }

    public void setTsInfos(List<TsInfo> list) {
        this.tsInfos = list;
    }

    public E getMovieInfo() {
        return this.movieInfo;
    }

    public void setMovieInfo(E e) {
        this.movieInfo = e;
    }

    public int getWatchTime() {
        return this.watchTime;
    }

    public void setWatchTime(int i) {
        this.watchTime = i;
    }

    public int getTotalSize() {
        return this.totalSize;
    }

    public void setTotalSize(int i) {
        this.totalSize = i;
    }

    public String getM3u8Name() {
        return this.m3u8Name;
    }

    public void setM3u8Name(String str) {
        this.m3u8Name = str;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public void setSecretKey(String str) {
        this.secretKey = str;
    }

    public int getSecretKeyIndex() {
        return this.secretKeyIndex;
    }

    public void setSecretKeyIndex(int i) {
        this.secretKeyIndex = i;
    }

    public int getTotalTsCount() {
        return this.totalTsCount;
    }

    public void setTotalTsCount(int i) {
        this.totalTsCount = i;
    }

    public String getAesKey() {
        return this.aesKey;
    }

    public void setAesKey(String str) {
        this.aesKey = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "{\"baseUrl\":\"" + this.baseUrl + Typography.quote + ",\"fileName\":\"" + this.fileName + Typography.quote + ",\"m3u8Name\":\"" + this.m3u8Name + Typography.quote + ",\"secretKey\":\"" + this.secretKey + Typography.quote + ",\"secretKeyIndex\":" + this.secretKeyIndex + ",\"aesKey\":\"" + this.aesKey + Typography.quote + ",\"tsInfos\":tsInfo,\"totalDuration\":" + this.totalDuration + ",\"watchTime\":" + this.watchTime + ",\"movieInfo\":" + this.movieInfo + ",\"totalSize\":" + this.totalSize + ",\"totalTsCount\":" + this.totalTsCount + ",\"type\":\"" + this.type + Typography.quote + '}';
    }
}
