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
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0019\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006 "}, d2 = {"Lcom/seven/movie/community/mvp/model/entity/req/QueryUpPostsReq;", "Landroid/os/Parcelable;", "queryType", "", "upId", "(ILjava/lang/Integer;)V", "getQueryType", "()I", "setQueryType", "(I)V", "getUpId", "()Ljava/lang/Integer;", "setUpId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ILjava/lang/Integer;)Lcom/seven/movie/community/mvp/model/entity/req/QueryUpPostsReq;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class QueryUpPostsReq implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    private int queryType;
    @Nullable
    private Integer upId;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new QueryUpPostsReq(parcel.readInt(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new QueryUpPostsReq[i];
        }
    }

    public static /* synthetic */ QueryUpPostsReq copy$default(QueryUpPostsReq queryUpPostsReq, int i, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = queryUpPostsReq.queryType;
        }
        if ((i2 & 2) != 0) {
            num = queryUpPostsReq.upId;
        }
        return queryUpPostsReq.copy(i, num);
    }

    public final int component1() {
        return this.queryType;
    }

    @Nullable
    public final Integer component2() {
        return this.upId;
    }

    @NotNull
    public final QueryUpPostsReq copy(int i, @Nullable Integer num) {
        return new QueryUpPostsReq(i, num);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof QueryUpPostsReq) {
                QueryUpPostsReq queryUpPostsReq = (QueryUpPostsReq) obj;
                if (this.queryType == queryUpPostsReq.queryType && Intrinsics.areEqual(this.upId, queryUpPostsReq.upId)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.queryType) * 31;
        Integer num = this.upId;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("QueryUpPostsReq(queryType=");
        stringBuilder.append(this.queryType);
        stringBuilder.append(", upId=");
        stringBuilder.append(this.upId);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.queryType);
        Integer num = this.upId;
        if (num != null) {
            parcel.writeInt(1);
            i = num.intValue();
        } else {
            i = 0;
        }
        parcel.writeInt(i);
    }

    public QueryUpPostsReq(int i, @Nullable Integer num) {
        this.queryType = i;
        this.upId = num;
    }

    public final int getQueryType() {
        return this.queryType;
    }

    public final void setQueryType(int i) {
        this.queryType = i;
    }

    public /* synthetic */ QueryUpPostsReq(int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        this(i, num);
    }

    @Nullable
    public final Integer getUpId() {
        return this.upId;
    }

    public final void setUpId(@Nullable Integer num) {
        this.upId = num;
    }
}
