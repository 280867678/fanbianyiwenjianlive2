package com.limit.cache.bean;

/* loaded from: classes.dex */
public class DownloadMovie {
    private String cover;
    private long downloadId;
    private String duration;

    /* renamed from: id */
    private Long f20679id;
    private String movieId;
    private String title;
    private String url;
    private String username;

    public DownloadMovie() {
    }

    public DownloadMovie(Long l, String str, String str2, String str3, String str4, String str5, String str6, long j) {
        this.f20679id = l;
        this.movieId = str;
        this.title = str2;
        this.cover = str3;
        this.url = str4;
        this.duration = str5;
        this.username = str6;
        this.downloadId = j;
    }

    public String getCover() {
        return this.cover;
    }

    public long getDownloadId() {
        return this.downloadId;
    }

    public String getDuration() {
        return this.duration;
    }

    public Long getId() {
        return this.f20679id;
    }

    public String getMovieId() {
        return this.movieId;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUsername() {
        return this.username;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setDownloadId(long j) {
        this.downloadId = j;
    }

    public void setDuration(String str) {
        this.duration = str;
    }

    public void setId(Long l) {
        this.f20679id = l;
    }

    public void setMovieId(String str) {
        this.movieId = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
