package com.seven.movie.home.mvp.model.entity.rep;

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
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010#J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0007HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\u0019\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000e¨\u00060"}, d2 = {"Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;", "Landroid/os/Parcelable;", "cycleLarge", "", "horizontalLarge", "horizontalPath", "subScriptId", "", "verticalLarge", "verticallyPath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getCycleLarge", "()Ljava/lang/String;", "setCycleLarge", "(Ljava/lang/String;)V", "getHorizontalLarge", "setHorizontalLarge", "getHorizontalPath", "setHorizontalPath", "getSubScriptId", "()Ljava/lang/Integer;", "setSubScriptId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getVerticalLarge", "setVerticalLarge", "getVerticallyPath", "setVerticallyPath", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class VodImgRs implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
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

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new VodImgRs(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString());
        }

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
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = vodImgRs.horizontalPath;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            num = vodImgRs.subScriptId;
        }
        Integer num2 = num;
        if ((i & 16) != 0) {
            str4 = vodImgRs.verticalLarge;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            str5 = vodImgRs.verticallyPath;
        }
        return vodImgRs.copy(str, str6, str7, num2, str8, str5);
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

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof VodImgRs) {
                VodImgRs vodImgRs = (VodImgRs) obj;
                if (Intrinsics.areEqual(this.cycleLarge, vodImgRs.cycleLarge) && Intrinsics.areEqual(this.horizontalLarge, vodImgRs.horizontalLarge) && Intrinsics.areEqual(this.horizontalPath, vodImgRs.horizontalPath) && Intrinsics.areEqual(this.subScriptId, vodImgRs.subScriptId) && Intrinsics.areEqual(this.verticalLarge, vodImgRs.verticalLarge) && Intrinsics.areEqual(this.verticallyPath, vodImgRs.verticallyPath)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.cycleLarge;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.horizontalLarge;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        str2 = this.horizontalPath;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.subScriptId;
        hashCode = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        str2 = this.verticalLarge;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        str2 = this.verticallyPath;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VodImgRs(cycleLarge=");
        stringBuilder.append(this.cycleLarge);
        stringBuilder.append(", horizontalLarge=");
        stringBuilder.append(this.horizontalLarge);
        stringBuilder.append(", horizontalPath=");
        stringBuilder.append(this.horizontalPath);
        stringBuilder.append(", subScriptId=");
        stringBuilder.append(this.subScriptId);
        stringBuilder.append(", verticalLarge=");
        stringBuilder.append(this.verticalLarge);
        stringBuilder.append(", verticallyPath=");
        stringBuilder.append(this.verticallyPath);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.cycleLarge);
        parcel.writeString(this.horizontalLarge);
        parcel.writeString(this.horizontalPath);
        Integer num = this.subScriptId;
        if (num != null) {
            parcel.writeInt(1);
            i = num.intValue();
        } else {
            i = 0;
        }
        parcel.writeInt(i);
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
        defaultConstructorMarker = (i & 1) != null ? null : str;
        String str6 = (i & 2) != null ? null : str2;
        String str7 = (i & 4) != null ? null : str3;
        if ((i & 8) != null) {
            num = Integer.valueOf(null);
        }
        this(defaultConstructorMarker, str6, str7, num, (i & 16) != null ? null : str4, (i & 32) != null ? 0 : str5);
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
