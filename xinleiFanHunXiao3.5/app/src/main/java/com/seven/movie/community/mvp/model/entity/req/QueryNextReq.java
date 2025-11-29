package com.seven.movie.community.mvp.model.entity.req;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0019\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006 "}, m104d2 = {"Lcom/seven/movie/community/mvp/model/entity/req/QueryNextReq;", "Landroid/os/Parcelable;", "id", "", "queryType", "sortType", "(III)V", "getId", "()I", "setId", "(I)V", "getQueryType", "setQueryType", "getSortType", "setSortType", "component1", "component2", "component3", "copy", "describeContents", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes11.dex */
public final class QueryNextReq implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();

    /* renamed from: id */
    private int f2017id;
    private int queryType;
    private int sortType;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new QueryNextReq(in.readInt(), in.readInt(), in.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new QueryNextReq[i];
        }
    }

    public static /* synthetic */ QueryNextReq copy$default(QueryNextReq queryNextReq, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = queryNextReq.f2017id;
        }
        if ((i4 & 2) != 0) {
            i2 = queryNextReq.queryType;
        }
        if ((i4 & 4) != 0) {
            i3 = queryNextReq.sortType;
        }
        return queryNextReq.copy(i, i2, i3);
    }

    public final int component1() {
        return this.f2017id;
    }

    public final int component2() {
        return this.queryType;
    }

    public final int component3() {
        return this.sortType;
    }

    @NotNull
    public final QueryNextReq copy(int i, int i2, int i3) {
        return new QueryNextReq(i, i2, i3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryNextReq)) {
            return false;
        }
        QueryNextReq queryNextReq = (QueryNextReq) obj;
        return this.f2017id == queryNextReq.f2017id && this.queryType == queryNextReq.queryType && this.sortType == queryNextReq.sortType;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.f2017id).hashCode();
        hashCode2 = Integer.valueOf(this.queryType).hashCode();
        hashCode3 = Integer.valueOf(this.sortType).hashCode();
        return (((hashCode * 31) + hashCode2) * 31) + hashCode3;
    }

    @NotNull
    public String toString() {
        return "QueryNextReq(id=" + this.f2017id + ", queryType=" + this.queryType + ", sortType=" + this.sortType + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.f2017id);
        parcel.writeInt(this.queryType);
        parcel.writeInt(this.sortType);
    }

    public QueryNextReq(int i, int i2, int i3) {
        this.f2017id = i;
        this.queryType = i2;
        this.sortType = i3;
    }

    public final int getId() {
        return this.f2017id;
    }

    public final void setId(int i) {
        this.f2017id = i;
    }

    public final int getQueryType() {
        return this.queryType;
    }

    public final void setQueryType(int i) {
        this.queryType = i;
    }

    public /* synthetic */ QueryNextReq(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i4 & 2) != 0 ? 2 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    public final int getSortType() {
        return this.sortType;
    }

    public final void setSortType(int i) {
        this.sortType = i;
    }
}
