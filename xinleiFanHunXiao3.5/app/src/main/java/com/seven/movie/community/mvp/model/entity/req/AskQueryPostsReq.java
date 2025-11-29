package com.seven.movie.community.mvp.model.entity.req;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001e\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\b¨\u0006\""}, m104d2 = {"Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "", "()V", "askStatus", "", "getAskStatus", "()Ljava/lang/Integer;", "setAskStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "bounty", "getBounty", "setBounty", "id", "getId", "setId", "lastDay", "getLastDay", "setLastDay", "orderType", "getOrderType", "setOrderType", "queryType", "getQueryType", "setQueryType", "status", "getStatus", "setStatus", "tableName", "getTableName", "setTableName", "upId", "getUpId", "setUpId", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class AskQueryPostsReq {
    @Nullable
    private Integer askStatus;
    @Nullable
    private Integer bounty;
    @Nullable

    /* renamed from: id */
    private Integer f2016id;
    @Nullable
    private Integer lastDay;
    @Nullable
    private Integer orderType;
    @Nullable
    private Integer queryType;
    @Nullable
    private Integer status;
    @Nullable
    private Integer tableName;
    @Nullable
    private Integer upId;

    @Nullable
    public final Integer getAskStatus() {
        return this.askStatus;
    }

    public final void setAskStatus(@Nullable Integer num) {
        this.askStatus = num;
    }

    @Nullable
    public final Integer getBounty() {
        return this.bounty;
    }

    public final void setBounty(@Nullable Integer num) {
        this.bounty = num;
    }

    @Nullable
    public final Integer getLastDay() {
        return this.lastDay;
    }

    public final void setLastDay(@Nullable Integer num) {
        this.lastDay = num;
    }

    @Nullable
    public final Integer getOrderType() {
        return this.orderType;
    }

    public final void setOrderType(@Nullable Integer num) {
        this.orderType = num;
    }

    @Nullable
    public final Integer getQueryType() {
        return this.queryType;
    }

    public final void setQueryType(@Nullable Integer num) {
        this.queryType = num;
    }

    @Nullable
    public final Integer getStatus() {
        return this.status;
    }

    public final void setStatus(@Nullable Integer num) {
        this.status = num;
    }

    @Nullable
    public final Integer getTableName() {
        return this.tableName;
    }

    public final void setTableName(@Nullable Integer num) {
        this.tableName = num;
    }

    @Nullable
    public final Integer getUpId() {
        return this.upId;
    }

    public final void setUpId(@Nullable Integer num) {
        this.upId = num;
    }

    @Nullable
    public final Integer getId() {
        return this.f2016id;
    }

    public final void setId(@Nullable Integer num) {
        this.f2016id = num;
    }
}
