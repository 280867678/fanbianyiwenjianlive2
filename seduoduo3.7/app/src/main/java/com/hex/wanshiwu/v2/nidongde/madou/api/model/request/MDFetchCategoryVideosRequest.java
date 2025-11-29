package com.hex.wanshiwu.v2.nidongde.madou.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDFetchCategoryVideosRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDFetchCategoryVideosRequest */
/* loaded from: classes2.dex */
public final class MDFetchCategoryVideosRequest extends MDCommonRequest {
    public final int nav_cid;
    public final int pageNum;
    public final int pageSize;

    public /* synthetic */ MDFetchCategoryVideosRequest(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i4 & 4) != 0 ? 15 : i3);
    }

    public static /* synthetic */ MDFetchCategoryVideosRequest copy$default(MDFetchCategoryVideosRequest mDFetchCategoryVideosRequest, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = mDFetchCategoryVideosRequest.nav_cid;
        }
        if ((i4 & 2) != 0) {
            i2 = mDFetchCategoryVideosRequest.pageNum;
        }
        if ((i4 & 4) != 0) {
            i3 = mDFetchCategoryVideosRequest.pageSize;
        }
        return mDFetchCategoryVideosRequest.copy(i, i2, i3);
    }

    public final int component1() {
        return this.nav_cid;
    }

    public final int component2() {
        return this.pageNum;
    }

    public final int component3() {
        return this.pageSize;
    }

    @NotNull
    public final MDFetchCategoryVideosRequest copy(int i, int i2, int i3) {
        return new MDFetchCategoryVideosRequest(i, i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDFetchCategoryVideosRequest)) {
            return false;
        }
        MDFetchCategoryVideosRequest mDFetchCategoryVideosRequest = (MDFetchCategoryVideosRequest) obj;
        return this.nav_cid == mDFetchCategoryVideosRequest.nav_cid && this.pageNum == mDFetchCategoryVideosRequest.pageNum && this.pageSize == mDFetchCategoryVideosRequest.pageSize;
    }

    public final int getNav_cid() {
        return this.nav_cid;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.nav_cid).hashCode();
        hashCode2 = Integer.valueOf(this.pageNum).hashCode();
        hashCode3 = Integer.valueOf(this.pageSize).hashCode();
        return (((hashCode * 31) + hashCode2) * 31) + hashCode3;
    }

    @NotNull
    public String toString() {
        return "MDFetchCategoryVideosRequest(nav_cid=" + this.nav_cid + ", pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ')';
    }

    public MDFetchCategoryVideosRequest(int i, int i2, int i3) {
        super(null, null, null, null, 15, null);
        this.nav_cid = i;
        this.pageNum = i2;
        this.pageSize = i3;
    }
}
