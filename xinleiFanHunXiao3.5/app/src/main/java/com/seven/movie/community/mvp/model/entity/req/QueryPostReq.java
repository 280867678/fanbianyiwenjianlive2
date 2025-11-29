package com.seven.movie.community.mvp.model.entity.req;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0004R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR\u001e\u0010\"\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR\u001e\u0010%\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\bR\u001e\u0010(\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010\bR\u001e\u0010+\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b,\u0010\u0006\"\u0004\b-\u0010\b¨\u00061"}, m104d2 = {"Lcom/seven/movie/community/mvp/model/entity/req/QueryPostReq;", "", "()V", "dayNum", "", "getDayNum", "()Ljava/lang/Integer;", "setDayNum", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "isDefault", "", "()Ljava/lang/Boolean;", "setDefault", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "maxRecommendNum", "getMaxRecommendNum", "setMaxRecommendNum", "orderType", "getOrderType", "setOrderType", "pageNo", "getPageNo", "setPageNo", "postsAddrMd5", "", "getPostsAddrMd5", "()Ljava/lang/String;", "setPostsAddrMd5", "(Ljava/lang/String;)V", "postsMsgType", "getPostsMsgType", "setPostsMsgType", "postsType", "getPostsType", "setPostsType", "sameCity", "getSameCity", "setSameCity", "tagType", "getTagType", "setTagType", "upId", "getUpId", "setUpId", "setPageId", "", "id", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class QueryPostReq {
    @Nullable
    private Integer dayNum;
    @Nullable
    private Boolean isDefault;
    @Nullable
    private Integer maxRecommendNum;
    @Nullable
    private Integer orderType;
    @Nullable
    private Integer pageNo;
    @Nullable
    private String postsAddrMd5;
    @Nullable
    private Integer postsMsgType;
    @Nullable
    private Integer postsType;
    @Nullable
    private Integer sameCity;
    @Nullable
    private Integer tagType;
    @Nullable
    private Integer upId;

    @Nullable
    public final Integer getDayNum() {
        return this.dayNum;
    }

    public final void setDayNum(@Nullable Integer num) {
        this.dayNum = num;
    }

    @Nullable
    public final Boolean isDefault() {
        return this.isDefault;
    }

    public final void setDefault(@Nullable Boolean bool) {
        this.isDefault = bool;
    }

    @Nullable
    public final Integer getMaxRecommendNum() {
        return this.maxRecommendNum;
    }

    public final void setMaxRecommendNum(@Nullable Integer num) {
        this.maxRecommendNum = num;
    }

    @Nullable
    public final Integer getOrderType() {
        return this.orderType;
    }

    public final void setOrderType(@Nullable Integer num) {
        this.orderType = num;
    }

    @Nullable
    public final Integer getPageNo() {
        return this.pageNo;
    }

    public final void setPageNo(@Nullable Integer num) {
        this.pageNo = num;
    }

    @Nullable
    public final String getPostsAddrMd5() {
        return this.postsAddrMd5;
    }

    public final void setPostsAddrMd5(@Nullable String str) {
        this.postsAddrMd5 = str;
    }

    @Nullable
    public final Integer getPostsMsgType() {
        return this.postsMsgType;
    }

    public final void setPostsMsgType(@Nullable Integer num) {
        this.postsMsgType = num;
    }

    @Nullable
    public final Integer getPostsType() {
        return this.postsType;
    }

    public final void setPostsType(@Nullable Integer num) {
        this.postsType = num;
    }

    @Nullable
    public final Integer getSameCity() {
        return this.sameCity;
    }

    public final void setSameCity(@Nullable Integer num) {
        this.sameCity = num;
    }

    @Nullable
    public final Integer getTagType() {
        return this.tagType;
    }

    public final void setTagType(@Nullable Integer num) {
        this.tagType = num;
    }

    @Nullable
    public final Integer getUpId() {
        return this.upId;
    }

    public final void setUpId(@Nullable Integer num) {
        this.upId = num;
    }

    public final void setPageId(int i) {
        if (i == 0 || i == 1 || i == 2) {
            this.tagType = Integer.valueOf(i);
        } else if (i == 3) {
            this.tagType = 5;
        }
    }
}
