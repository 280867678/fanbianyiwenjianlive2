package com.seven.movie.community.mvp.model.entity.req;

import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/community/mvp/model/entity/req/QueryPostsByTagIdReq;", "", "id", "", "tagType", "(II)V", "getId", "()I", "setId", "(I)V", "getTagType", "setTagType", "component1", "component2", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class QueryPostsByTagIdReq {

    /* renamed from: id */
    private int f2018id;
    private int tagType;

    public static /* synthetic */ QueryPostsByTagIdReq copy$default(QueryPostsByTagIdReq queryPostsByTagIdReq, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = queryPostsByTagIdReq.f2018id;
        }
        if ((i3 & 2) != 0) {
            i2 = queryPostsByTagIdReq.tagType;
        }
        return queryPostsByTagIdReq.copy(i, i2);
    }

    public final int component1() {
        return this.f2018id;
    }

    public final int component2() {
        return this.tagType;
    }

    @NotNull
    public final QueryPostsByTagIdReq copy(int i, int i2) {
        return new QueryPostsByTagIdReq(i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryPostsByTagIdReq)) {
            return false;
        }
        QueryPostsByTagIdReq queryPostsByTagIdReq = (QueryPostsByTagIdReq) obj;
        return this.f2018id == queryPostsByTagIdReq.f2018id && this.tagType == queryPostsByTagIdReq.tagType;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f2018id).hashCode();
        hashCode2 = Integer.valueOf(this.tagType).hashCode();
        return (hashCode * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "QueryPostsByTagIdReq(id=" + this.f2018id + ", tagType=" + this.tagType + ")";
    }

    public QueryPostsByTagIdReq(int i, int i2) {
        this.f2018id = i;
        this.tagType = i2;
    }

    public final int getId() {
        return this.f2018id;
    }

    public final int getTagType() {
        return this.tagType;
    }

    public final void setId(int i) {
        this.f2018id = i;
    }

    public final void setTagType(int i) {
        this.tagType = i;
    }
}
