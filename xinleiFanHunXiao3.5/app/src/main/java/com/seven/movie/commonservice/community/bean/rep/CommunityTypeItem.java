package com.seven.movie.commonservice.community.bean.rep;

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
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u001c"}, m104d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/CommunityTypeItem;", "Landroid/os/Parcelable;", "imageShareKey", "", "url", "(Ljava/lang/String;Ljava/lang/String;)V", "getImageShareKey", "()Ljava/lang/String;", "setImageShareKey", "(Ljava/lang/String;)V", "getUrl", "setUrl", "component1", "component2", "copy", "describeContents", "", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes10.dex */
public final class CommunityTypeItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @NotNull
    private String imageShareKey;
    @NotNull
    private String url;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new CommunityTypeItem(in.readString(), in.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new CommunityTypeItem[i];
        }
    }

    public static /* synthetic */ CommunityTypeItem copy$default(CommunityTypeItem communityTypeItem, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = communityTypeItem.imageShareKey;
        }
        if ((i & 2) != 0) {
            str2 = communityTypeItem.url;
        }
        return communityTypeItem.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.imageShareKey;
    }

    @NotNull
    public final String component2() {
        return this.url;
    }

    @NotNull
    public final CommunityTypeItem copy(@NotNull String imageShareKey, @NotNull String url) {
        Intrinsics.checkNotNullParameter(imageShareKey, "imageShareKey");
        Intrinsics.checkNotNullParameter(url, "url");
        return new CommunityTypeItem(imageShareKey, url);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunityTypeItem)) {
            return false;
        }
        CommunityTypeItem communityTypeItem = (CommunityTypeItem) obj;
        return Intrinsics.areEqual(this.imageShareKey, communityTypeItem.imageShareKey) && Intrinsics.areEqual(this.url, communityTypeItem.url);
    }

    public int hashCode() {
        String str = this.imageShareKey;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.url;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return "CommunityTypeItem(imageShareKey=" + this.imageShareKey + ", url=" + this.url + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.imageShareKey);
        parcel.writeString(this.url);
    }

    public CommunityTypeItem(@NotNull String imageShareKey, @NotNull String url) {
        Intrinsics.checkNotNullParameter(imageShareKey, "imageShareKey");
        Intrinsics.checkNotNullParameter(url, "url");
        this.imageShareKey = imageShareKey;
        this.url = url;
    }

    @NotNull
    public final String getImageShareKey() {
        return this.imageShareKey;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final void setImageShareKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageShareKey = str;
    }

    public final void setUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }
}
