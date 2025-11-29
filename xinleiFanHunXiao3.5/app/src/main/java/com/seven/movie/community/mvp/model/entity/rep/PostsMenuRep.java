package com.seven.movie.community.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\u0019\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006$"}, m104d2 = {"Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "Landroid/os/Parcelable;", "currentSort", "", "id", "maxSort", "minSort", "(IIII)V", "getCurrentSort", "()I", "setCurrentSort", "(I)V", "getId", "setId", "getMaxSort", "setMaxSort", "getMinSort", "setMinSort", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes11.dex */
public final class PostsMenuRep implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    private int currentSort;

    /* renamed from: id */
    private int f2015id;
    private int maxSort;
    private int minSort;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new PostsMenuRep(in.readInt(), in.readInt(), in.readInt(), in.readInt());
        }

        @Override // android.os.Parcelable.Creator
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
            i2 = postsMenuRep.f2015id;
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
        return this.f2015id;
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostsMenuRep)) {
            return false;
        }
        PostsMenuRep postsMenuRep = (PostsMenuRep) obj;
        return this.currentSort == postsMenuRep.currentSort && this.f2015id == postsMenuRep.f2015id && this.maxSort == postsMenuRep.maxSort && this.minSort == postsMenuRep.minSort;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.currentSort).hashCode();
        hashCode2 = Integer.valueOf(this.f2015id).hashCode();
        hashCode3 = Integer.valueOf(this.maxSort).hashCode();
        hashCode4 = Integer.valueOf(this.minSort).hashCode();
        return (((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4;
    }

    @NotNull
    public String toString() {
        return "PostsMenuRep(currentSort=" + this.currentSort + ", id=" + this.f2015id + ", maxSort=" + this.maxSort + ", minSort=" + this.minSort + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.currentSort);
        parcel.writeInt(this.f2015id);
        parcel.writeInt(this.maxSort);
        parcel.writeInt(this.minSort);
    }

    public PostsMenuRep(int i, int i2, int i3, int i4) {
        this.currentSort = i;
        this.f2015id = i2;
        this.maxSort = i3;
        this.minSort = i4;
    }

    public final int getCurrentSort() {
        return this.currentSort;
    }

    public final int getId() {
        return this.f2015id;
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
        this.f2015id = i;
    }

    public final void setMaxSort(int i) {
        this.maxSort = i;
    }

    public final void setMinSort(int i) {
        this.minSort = i;
    }
}
