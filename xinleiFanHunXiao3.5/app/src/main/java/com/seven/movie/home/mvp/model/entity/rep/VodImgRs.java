package com.seven.movie.home.mvp.model.entity.rep;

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
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010#J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0007HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\u0019\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000e¨\u00060"}, m104d2 = {"Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;", "Landroid/os/Parcelable;", "cycleLarge", "", "horizontalLarge", "horizontalPath", "subScriptId", "", "verticalLarge", "verticallyPath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getCycleLarge", "()Ljava/lang/String;", "setCycleLarge", "(Ljava/lang/String;)V", "getHorizontalLarge", "setHorizontalLarge", "getHorizontalPath", "setHorizontalPath", "getSubScriptId", "()Ljava/lang/Integer;", "setSubScriptId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getVerticalLarge", "setVerticalLarge", "getVerticallyPath", "setVerticallyPath", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;", "describeContents", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes12.dex */
public final class VodImgRs implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private String cycleLarge;
    @Nullable
    private String horizontalLarge;
    @Nullable
    private String horizontalPath;
    @Nullable
    private Integer subScriptId;
    @Nullable
    private String verticalLarge;
    @Nullable
    private String verticallyPath;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new VodImgRs(in.readString(), in.readString(), in.readString(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readString(), in.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new VodImgRs[i];
        }
    }

    public VodImgRs() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ VodImgRs copy$default(VodImgRs vodImgRs, String str, String str2, String str3, Integer num, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vodImgRs.cycleLarge;
        }
        if ((i & 2) != 0) {
            str2 = vodImgRs.horizontalLarge;
        }
        if ((i & 4) != 0) {
            str3 = vodImgRs.horizontalPath;
        }
        if ((i & 8) != 0) {
            num = vodImgRs.subScriptId;
        }
        if ((i & 16) != 0) {
            str4 = vodImgRs.verticalLarge;
        }
        if ((i & 32) != 0) {
            str5 = vodImgRs.verticallyPath;
        }
        return vodImgRs.copy(str, str2, str3, num, str4, str5);
    }

    @Nullable
    public final String component1() {
        return this.cycleLarge;
    }

    @Nullable
    public final String component2() {
        return this.horizontalLarge;
    }

    @Nullable
    public final String component3() {
        return this.horizontalPath;
    }

    @Nullable
    public final Integer component4() {
        return this.subScriptId;
    }

    @Nullable
    public final String component5() {
        return this.verticalLarge;
    }

    @Nullable
    public final String component6() {
        return this.verticallyPath;
    }

    @NotNull
    public final VodImgRs copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4, @Nullable String str5) {
        return new VodImgRs(str, str2, str3, num, str4, str5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VodImgRs)) {
            return false;
        }
        VodImgRs vodImgRs = (VodImgRs) obj;
        return Intrinsics.areEqual(this.cycleLarge, vodImgRs.cycleLarge) && Intrinsics.areEqual(this.horizontalLarge, vodImgRs.horizontalLarge) && Intrinsics.areEqual(this.horizontalPath, vodImgRs.horizontalPath) && Intrinsics.areEqual(this.subScriptId, vodImgRs.subScriptId) && Intrinsics.areEqual(this.verticalLarge, vodImgRs.verticalLarge) && Intrinsics.areEqual(this.verticallyPath, vodImgRs.verticallyPath);
    }

    public int hashCode() {
        String str = this.cycleLarge;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.horizontalLarge;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.horizontalPath;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num = this.subScriptId;
        int hashCode4 = (hashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        String str4 = this.verticalLarge;
        int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.verticallyPath;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode5 + i;
    }

    @NotNull
    public String toString() {
        return "VodImgRs(cycleLarge=" + this.cycleLarge + ", horizontalLarge=" + this.horizontalLarge + ", horizontalPath=" + this.horizontalPath + ", subScriptId=" + this.subScriptId + ", verticalLarge=" + this.verticalLarge + ", verticallyPath=" + this.verticallyPath + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.cycleLarge);
        parcel.writeString(this.horizontalLarge);
        parcel.writeString(this.horizontalPath);
        Integer num = this.subScriptId;
        if (num != null) {
            parcel.writeInt(1);
            i2 = num.intValue();
        } else {
            i2 = 0;
        }
        parcel.writeInt(i2);
        parcel.writeString(this.verticalLarge);
        parcel.writeString(this.verticallyPath);
    }

    public VodImgRs(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4, @Nullable String str5) {
        this.cycleLarge = str;
        this.horizontalLarge = str2;
        this.horizontalPath = str3;
        this.subScriptId = num;
        this.verticalLarge = str4;
        this.verticallyPath = str5;
    }

    @Nullable
    public final String getCycleLarge() {
        return this.cycleLarge;
    }

    public final void setCycleLarge(@Nullable String str) {
        this.cycleLarge = str;
    }

    @Nullable
    public final String getHorizontalLarge() {
        return this.horizontalLarge;
    }

    public final void setHorizontalLarge(@Nullable String str) {
        this.horizontalLarge = str;
    }

    @Nullable
    public final String getHorizontalPath() {
        return this.horizontalPath;
    }

    public final void setHorizontalPath(@Nullable String str) {
        this.horizontalPath = str;
    }

    public /* synthetic */ VodImgRs(String str, String str2, String str3, Integer num, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? 0 : num, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5);
    }

    @Nullable
    public final Integer getSubScriptId() {
        return this.subScriptId;
    }

    public final void setSubScriptId(@Nullable Integer num) {
        this.subScriptId = num;
    }

    @Nullable
    public final String getVerticalLarge() {
        return this.verticalLarge;
    }

    public final void setVerticalLarge(@Nullable String str) {
        this.verticalLarge = str;
    }

    @Nullable
    public final String getVerticallyPath() {
        return this.verticallyPath;
    }

    public final void setVerticallyPath(@Nullable String str) {
        this.verticallyPath = str;
    }
}
