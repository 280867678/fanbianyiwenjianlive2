package com.seven.movie.community.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.C$r8$java8methods$utility$Integer$hashCode$II;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\u0019\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006$"}, d2 = {"Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "Landroid/os/Parcelable;", "currentSort", "", "id", "maxSort", "minSort", "(IIII)V", "getCurrentSort", "()I", "setCurrentSort", "(I)V", "getId", "setId", "getMaxSort", "setMaxSort", "getMinSort", "setMinSort", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PostsMenuRep implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    private int currentSort;
    private int id;
    private int maxSort;
    private int minSort;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new PostsMenuRep(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new PostsMenuRep[i];
        }
    }

    public static /* synthetic */ PostsMenuRep copy$default(PostsMenuRep postsMenuRep, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = postsMenuRep.currentSort;
        }
        if ((i5 & 2) != 0) {
            i2 = postsMenuRep.id;
        }
        if ((i5 & 4) != 0) {
            i3 = postsMenuRep.maxSort;
        }
        if ((i5 & 8) != 0) {
            i4 = postsMenuRep.minSort;
        }
        return postsMenuRep.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.currentSort;
    }

    public final int component2() {
        return this.id;
    }

    public final int component3() {
        return this.maxSort;
    }

    public final int component4() {
        return this.minSort;
    }

    @NotNull
    public final PostsMenuRep copy(int i, int i2, int i3, int i4) {
        return new PostsMenuRep(i, i2, i3, i4);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof PostsMenuRep) {
                PostsMenuRep postsMenuRep = (PostsMenuRep) obj;
                if (this.currentSort == postsMenuRep.currentSort && this.id == postsMenuRep.id && this.maxSort == postsMenuRep.maxSort && this.minSort == postsMenuRep.minSort) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.currentSort) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.id)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.maxSort)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.minSort);
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PostsMenuRep(currentSort=");
        stringBuilder.append(this.currentSort);
        stringBuilder.append(", id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", maxSort=");
        stringBuilder.append(this.maxSort);
        stringBuilder.append(", minSort=");
        stringBuilder.append(this.minSort);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.currentSort);
        parcel.writeInt(this.id);
        parcel.writeInt(this.maxSort);
        parcel.writeInt(this.minSort);
    }

    public PostsMenuRep(int i, int i2, int i3, int i4) {
        this.currentSort = i;
        this.id = i2;
        this.maxSort = i3;
        this.minSort = i4;
    }

    public final int getCurrentSort() {
        return this.currentSort;
    }

    public final int getId() {
        return this.id;
    }

    public final int getMaxSort() {
        return this.maxSort;
    }

    public final int getMinSort() {
        return this.minSort;
    }

    public final void setCurrentSort(int i) {
        this.currentSort = i;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setMaxSort(int i) {
        this.maxSort = i;
    }

    public final void setMinSort(int i) {
        this.minSort = i;
    }
}
