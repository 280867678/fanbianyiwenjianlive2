package com.seven.movie.commonservice.community.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\bJ\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000e\u0010\u0016\u001a\u00028\u0000HÂ\u0003¢\u0006\u0002\u0010\u0017J2\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0019J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0013\u0010\u001c\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\u0015\u0010\u001f\u001a\u0002H\u0001\"\b\b\u0001\u0010\u0001*\u00020\u0002¢\u0006\u0002\u0010\u0017J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\u0013\u0010!\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010#J\t\u0010$\u001a\u00020\u0004HÖ\u0001J\u0019\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001bHÖ\u0001R\u0010\u0010\u0007\u001a\u00028\u0000X\u000e¢\u0006\u0004\n\u0002\u0010\tR\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006)"}, d2 = {"Lcom/seven/movie/commonservice/community/bean/SessionPosts;", "T", "Landroid/os/Parcelable;", "id", "", "time", "", "data", "(Ljava/lang/String;JLandroid/os/Parcelable;)V", "Landroid/os/Parcelable;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getTime", "()J", "setTime", "(J)V", "checkTime", "", "component1", "component2", "component3", "()Landroid/os/Parcelable;", "copy", "(Ljava/lang/String;JLandroid/os/Parcelable;)Lcom/seven/movie/commonservice/community/bean/SessionPosts;", "describeContents", "", "equals", "other", "", "getData", "hashCode", "setData", "", "(Landroid/os/Parcelable;)V", "toString", "writeToParcel", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class SessionPosts<T extends Parcelable> implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    private T data;
    @NotNull
    private String id;
    private long time;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new SessionPosts(parcel.readString(), parcel.readLong(), parcel.readParcelable(SessionPosts.class.getClassLoader()));
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new SessionPosts[i];
        }
    }

    private final T component3() {
        return this.data;
    }

    public static /* synthetic */ SessionPosts copy$default(SessionPosts sessionPosts, String str, long j, Parcelable parcelable, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sessionPosts.id;
        }
        if ((i & 2) != 0) {
            j = sessionPosts.time;
        }
        if ((i & 4) != 0) {
            parcelable = sessionPosts.data;
        }
        return sessionPosts.copy(str, j, parcelable);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public final long component2() {
        return this.time;
    }

    @NotNull
    public final SessionPosts<T> copy(@NotNull String str, long j, @NotNull T t) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(t, "data");
        return new SessionPosts(str, j, t);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof SessionPosts) {
                SessionPosts sessionPosts = (SessionPosts) obj;
                if (Intrinsics.areEqual(this.id, sessionPosts.id) && this.time == sessionPosts.time && Intrinsics.areEqual(this.data, sessionPosts.data)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.id;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        long j = this.time;
        hashCode = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Parcelable parcelable = this.data;
        if (parcelable != null) {
            i = parcelable.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SessionPosts(id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", time=");
        stringBuilder.append(this.time);
        stringBuilder.append(", data=");
        stringBuilder.append(this.data);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeLong(this.time);
        parcel.writeParcelable(this.data, i);
    }

    public SessionPosts(@NotNull String str, long j, @NotNull T t) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(t, "data");
        this.id = str;
        this.time = j;
        this.data = t;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public /* synthetic */ SessionPosts(String str, long j, Parcelable parcelable, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis() / ((long) 1000);
        }
        this(str, j, parcelable);
    }

    public final long getTime() {
        return this.time;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    @NotNull
    public final <T extends Parcelable> T getData() {
        T t = this.data;
        if (t != null) {
            return t;
        }
        throw new NullPointerException("null cannot be cast to non-null type T");
    }

    public final void setData(@NotNull T t) {
        Intrinsics.checkNotNullParameter(t, "data");
        this.data = t;
    }

    public final boolean checkTime() {
        return (System.currentTimeMillis() / ((long) 1000)) - this.time <= ((long) 36000);
    }
}
