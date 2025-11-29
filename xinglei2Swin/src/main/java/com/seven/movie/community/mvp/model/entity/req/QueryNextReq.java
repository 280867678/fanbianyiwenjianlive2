package com.seven.movie.community.mvp.model.entity.req;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.C$r8$java8methods$utility$Integer$hashCode$II;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0019\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006 "}, d2 = {"Lcom/seven/movie/community/mvp/model/entity/req/QueryNextReq;", "Landroid/os/Parcelable;", "id", "", "queryType", "sortType", "(III)V", "getId", "()I", "setId", "(I)V", "getQueryType", "setQueryType", "getSortType", "setSortType", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class QueryNextReq implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    private int id;
    private int queryType;
    private int sortType;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new QueryNextReq(parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new QueryNextReq[i];
        }
    }

    public static /* synthetic */ QueryNextReq copy$default(QueryNextReq queryNextReq, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = queryNextReq.id;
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
        return this.id;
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

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof QueryNextReq) {
                QueryNextReq queryNextReq = (QueryNextReq) obj;
                if (this.id == queryNextReq.id && this.queryType == queryNextReq.queryType && this.sortType == queryNextReq.sortType) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.id) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.queryType)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.sortType);
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("QueryNextReq(id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", queryType=");
        stringBuilder.append(this.queryType);
        stringBuilder.append(", sortType=");
        stringBuilder.append(this.sortType);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.id);
        parcel.writeInt(this.queryType);
        parcel.writeInt(this.sortType);
    }

    public QueryNextReq(int i, int i2, int i3) {
        this.id = i;
        this.queryType = i2;
        this.sortType = i3;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final int getQueryType() {
        return this.queryType;
    }

    public final void setQueryType(int i) {
        this.queryType = i;
    }

    public /* synthetic */ QueryNextReq(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i4 & 2) != null) {
            i2 = 2;
        }
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        this(i, i2, i3);
    }

    public final int getSortType() {
        return this.sortType;
    }

    public final void setSortType(int i) {
        this.sortType = i;
    }
}
