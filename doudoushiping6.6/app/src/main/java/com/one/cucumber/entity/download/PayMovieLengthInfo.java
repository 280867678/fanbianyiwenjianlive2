package com.one.cucumber.entity.download;

import co.tinode.tinodesdk.p041db.TopicDb;
import org.xutils.p602db.annotation.Column;
import org.xutils.p602db.annotation.Table;

@Table(name = "movielength")
/* loaded from: classes4.dex */
public class PayMovieLengthInfo {
    @Column(isId = true, name = "id")

    /* renamed from: id */
    private long f29572id;
    @Column(name = "isLocal")
    private boolean isLocal;
    @Column(name = "movieId")
    private long movieId;
    @Column(name = "percent")
    private String percent;
    @Column(name = "totalLength")
    private int totalLength;
    @Column(name = TopicDb.COLUMN_NAME_USERID)
    private long userId;
    @Column(name = "watchLength")
    private int watchLength;

    public boolean isLocal() {
        return this.isLocal;
    }

    public void setLocal(boolean z) {
        this.isLocal = z;
    }

    public long getId() {
        return this.f29572id;
    }

    public void setId(long j) {
        this.f29572id = j;
    }

    public long getUserId() {
        return this.userId;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public long getMovieId() {
        return this.movieId;
    }

    public void setMovieId(long j) {
        this.movieId = j;
    }

    public int getTotalLength() {
        return this.totalLength;
    }

    public void setTotalLength(int i) {
        this.totalLength = i;
    }

    public int getWatchLength() {
        return this.watchLength;
    }

    public void setWatchLength(int i) {
        this.watchLength = i;
    }

    public String getPercent() {
        return this.percent;
    }

    public void setPercent(String str) {
        this.percent = str;
    }

    public String toString() {
        return "PayMovieLengthInfo{id=" + this.f29572id + ", userId=" + this.userId + ", movieId=" + this.movieId + ", totalLength=" + this.totalLength + ", watchLength=" + this.watchLength + ", percent='" + this.percent + "', isLocal=" + this.isLocal + '}';
    }
}
