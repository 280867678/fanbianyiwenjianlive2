package com.seven.movie.home.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.C$r8$java8methods$utility$Integer$hashCode$II;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0013J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J¬\u0001\u0010D\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010EJ\t\u0010F\u001a\u00020\u0003HÖ\u0001J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u00020\u0003HÖ\u0001J\t\u0010L\u001a\u00020\u0007HÖ\u0001J\u0019\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\u001e\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010 \"\u0004\b2\u0010\"R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u0010\u0017R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010 \"\u0004\b6\u0010\"¨\u0006R"}, d2 = {"Lcom/seven/movie/home/mvp/model/entity/rep/PageItem;", "Landroid/os/Parcelable;", "homepageId", "", "id", "imgSize", "imgUrl", "", "moduleId", "moduleVods", "", "Lcom/seven/movie/home/mvp/model/entity/rep/ModuleVod;", "name", "orderNum", "targetType", "targetValue", "paramsSwitch", "type", "validTime", "(Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;)V", "getHomepageId", "()Ljava/lang/Integer;", "setHomepageId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getId", "setId", "getImgSize", "()I", "setImgSize", "(I)V", "getImgUrl", "()Ljava/lang/String;", "setImgUrl", "(Ljava/lang/String;)V", "getModuleId", "setModuleId", "getModuleVods", "()Ljava/util/List;", "setModuleVods", "(Ljava/util/List;)V", "getName", "setName", "getOrderNum", "setOrderNum", "getParamsSwitch", "setParamsSwitch", "getTargetType", "setTargetType", "getTargetValue", "setTargetValue", "getType", "setType", "getValidTime", "setValidTime", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;)Lcom/seven/movie/home/mvp/model/entity/rep/PageItem;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PageItem implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private Integer homepageId;
    @Nullable
    private Integer id;
    private int imgSize;
    @Nullable
    private String imgUrl;
    @Nullable
    private Integer moduleId;
    @Nullable
    private List<ModuleVod> moduleVods;
    @Nullable
    private String name;
    @Nullable
    private Integer orderNum;
    private int paramsSwitch;
    @Nullable
    private Integer targetType;
    @Nullable
    private String targetValue;
    @Nullable
    private Integer type;
    @Nullable
    private String validTime;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Parcel parcel2 = parcel;
            Intrinsics.checkNotNullParameter(parcel2, "in");
            Integer valueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            Integer valueOf2 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            int readInt = parcel.readInt();
            String readString = parcel.readString();
            Integer valueOf3 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            if (parcel.readInt() != 0) {
                int readInt2 = parcel.readInt();
                arrayList = new ArrayList(readInt2);
                while (readInt2 != 0) {
                    arrayList.add((ModuleVod) ModuleVod.CREATOR.createFromParcel(parcel2));
                    readInt2--;
                }
            } else {
                arrayList = null;
            }
            return new PageItem(valueOf, valueOf2, readInt, readString, valueOf3, arrayList, parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readInt(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new PageItem[i];
        }
    }

    public PageItem() {
        this(null, null, 0, null, null, null, null, null, null, null, 0, null, null, 8191, null);
    }

    public static /* synthetic */ PageItem copy$default(PageItem pageItem, Integer num, Integer num2, int i, String str, Integer num3, List list, String str2, Integer num4, Integer num5, String str3, int i2, Integer num6, String str4, int i3, Object obj) {
        PageItem pageItem2 = pageItem;
        int i4 = i3;
        return pageItem.copy((i4 & 1) != 0 ? pageItem2.homepageId : num, (i4 & 2) != 0 ? pageItem2.id : num2, (i4 & 4) != 0 ? pageItem2.imgSize : i, (i4 & 8) != 0 ? pageItem2.imgUrl : str, (i4 & 16) != 0 ? pageItem2.moduleId : num3, (i4 & 32) != 0 ? pageItem2.moduleVods : list, (i4 & 64) != 0 ? pageItem2.name : str2, (i4 & 128) != 0 ? pageItem2.orderNum : num4, (i4 & 256) != 0 ? pageItem2.targetType : num5, (i4 & 512) != 0 ? pageItem2.targetValue : str3, (i4 & 1024) != 0 ? pageItem2.paramsSwitch : i2, (i4 & 2048) != 0 ? pageItem2.type : num6, (i4 & 4096) != 0 ? pageItem2.validTime : str4);
    }

    @Nullable
    public final Integer component1() {
        return this.homepageId;
    }

    @Nullable
    public final String component10() {
        return this.targetValue;
    }

    public final int component11() {
        return this.paramsSwitch;
    }

    @Nullable
    public final Integer component12() {
        return this.type;
    }

    @Nullable
    public final String component13() {
        return this.validTime;
    }

    @Nullable
    public final Integer component2() {
        return this.id;
    }

    public final int component3() {
        return this.imgSize;
    }

    @Nullable
    public final String component4() {
        return this.imgUrl;
    }

    @Nullable
    public final Integer component5() {
        return this.moduleId;
    }

    @Nullable
    public final List<ModuleVod> component6() {
        return this.moduleVods;
    }

    @Nullable
    public final String component7() {
        return this.name;
    }

    @Nullable
    public final Integer component8() {
        return this.orderNum;
    }

    @Nullable
    public final Integer component9() {
        return this.targetType;
    }

    @NotNull
    public final PageItem copy(@Nullable Integer num, @Nullable Integer num2, int i, @Nullable String str, @Nullable Integer num3, @Nullable List<ModuleVod> list, @Nullable String str2, @Nullable Integer num4, @Nullable Integer num5, @Nullable String str3, int i2, @Nullable Integer num6, @Nullable String str4) {
        return new PageItem(num, num2, i, str, num3, list, str2, num4, num5, str3, i2, num6, str4);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof PageItem) {
                PageItem pageItem = (PageItem) obj;
                if (Intrinsics.areEqual(this.homepageId, pageItem.homepageId) && Intrinsics.areEqual(this.id, pageItem.id) && this.imgSize == pageItem.imgSize && Intrinsics.areEqual(this.imgUrl, pageItem.imgUrl) && Intrinsics.areEqual(this.moduleId, pageItem.moduleId) && Intrinsics.areEqual(this.moduleVods, pageItem.moduleVods) && Intrinsics.areEqual(this.name, pageItem.name) && Intrinsics.areEqual(this.orderNum, pageItem.orderNum) && Intrinsics.areEqual(this.targetType, pageItem.targetType) && Intrinsics.areEqual(this.targetValue, pageItem.targetValue) && this.paramsSwitch == pageItem.paramsSwitch && Intrinsics.areEqual(this.type, pageItem.type) && Intrinsics.areEqual(this.validTime, pageItem.validTime)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.homepageId;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.id;
        hashCode = (((hashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.imgSize)) * 31;
        String str = this.imgUrl;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        num2 = this.moduleId;
        hashCode = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        List list = this.moduleVods;
        hashCode = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        str = this.name;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        num2 = this.orderNum;
        hashCode = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        num2 = this.targetType;
        hashCode = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        str = this.targetValue;
        hashCode = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.paramsSwitch)) * 31;
        num2 = this.type;
        hashCode = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        str = this.validTime;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PageItem(homepageId=");
        stringBuilder.append(this.homepageId);
        stringBuilder.append(", id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", imgSize=");
        stringBuilder.append(this.imgSize);
        stringBuilder.append(", imgUrl=");
        stringBuilder.append(this.imgUrl);
        stringBuilder.append(", moduleId=");
        stringBuilder.append(this.moduleId);
        stringBuilder.append(", moduleVods=");
        stringBuilder.append(this.moduleVods);
        stringBuilder.append(", name=");
        stringBuilder.append(this.name);
        stringBuilder.append(", orderNum=");
        stringBuilder.append(this.orderNum);
        stringBuilder.append(", targetType=");
        stringBuilder.append(this.targetType);
        stringBuilder.append(", targetValue=");
        stringBuilder.append(this.targetValue);
        stringBuilder.append(", paramsSwitch=");
        stringBuilder.append(this.paramsSwitch);
        stringBuilder.append(", type=");
        stringBuilder.append(this.type);
        stringBuilder.append(", validTime=");
        stringBuilder.append(this.validTime);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Integer num = this.homepageId;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        num = this.id;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.imgSize);
        parcel.writeString(this.imgUrl);
        num = this.moduleId;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        Collection<ModuleVod> collection = this.moduleVods;
        if (collection != null) {
            parcel.writeInt(1);
            parcel.writeInt(collection.size());
            for (ModuleVod writeToParcel : collection) {
                writeToParcel.writeToParcel(parcel, 0);
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.name);
        num = this.orderNum;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        num = this.targetType;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.targetValue);
        parcel.writeInt(this.paramsSwitch);
        num = this.type;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.validTime);
    }

    public PageItem(@Nullable Integer num, @Nullable Integer num2, int i, @Nullable String str, @Nullable Integer num3, @Nullable List<ModuleVod> list, @Nullable String str2, @Nullable Integer num4, @Nullable Integer num5, @Nullable String str3, int i2, @Nullable Integer num6, @Nullable String str4) {
        this.homepageId = num;
        this.id = num2;
        this.imgSize = i;
        this.imgUrl = str;
        this.moduleId = num3;
        this.moduleVods = list;
        this.name = str2;
        this.orderNum = num4;
        this.targetType = num5;
        this.targetValue = str3;
        this.paramsSwitch = i2;
        this.type = num6;
        this.validTime = str4;
    }

    @Nullable
    public final Integer getHomepageId() {
        return this.homepageId;
    }

    public final void setHomepageId(@Nullable Integer num) {
        this.homepageId = num;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    public final void setId(@Nullable Integer num) {
        this.id = num;
    }

    public final int getImgSize() {
        return this.imgSize;
    }

    public final void setImgSize(int i) {
        this.imgSize = i;
    }

    @Nullable
    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final void setImgUrl(@Nullable String str) {
        this.imgUrl = str;
    }

    @Nullable
    public final Integer getModuleId() {
        return this.moduleId;
    }

    public final void setModuleId(@Nullable Integer num) {
        this.moduleId = num;
    }

    public /* synthetic */ PageItem(Integer num, Integer num2, int i, String str, Integer num3, List list, String str2, Integer num4, Integer num5, String str3, int i2, Integer num6, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        int i4 = i3;
        int i5 = i4 & 1;
        int i6 = 0;
        Integer valueOf = Integer.valueOf(0);
        Integer num7 = i5 != 0 ? valueOf : num;
        Integer num8 = (i4 & 2) != 0 ? valueOf : num2;
        if ((i4 & 4) == 0) {
            i6 = i;
        }
        String str5 = null;
        String str6 = (i4 & 8) != 0 ? null : str;
        Integer num9 = (i4 & 16) != 0 ? valueOf : num3;
        ArrayList arrayList = (i4 & 32) != 0 ? new ArrayList() : list;
        String str7 = (i4 & 64) != 0 ? null : str2;
        Integer num10 = (i4 & 128) != 0 ? valueOf : num4;
        Integer num11 = (i4 & 256) != 0 ? valueOf : num5;
        String str8 = (i4 & 512) != 0 ? null : str3;
        int i7 = (i4 & 1024) != 0 ? 1 : i2;
        if ((i4 & 2048) == 0) {
            valueOf = num6;
        }
        if ((i4 & 4096) == 0) {
            str5 = str4;
        }
        this(num7, num8, i6, str6, num9, arrayList, str7, num10, num11, str8, i7, valueOf, str5);
    }

    @Nullable
    public final List<ModuleVod> getModuleVods() {
        return this.moduleVods;
    }

    public final void setModuleVods(@Nullable List<ModuleVod> list) {
        this.moduleVods = list;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    @Nullable
    public final Integer getOrderNum() {
        return this.orderNum;
    }

    public final void setOrderNum(@Nullable Integer num) {
        this.orderNum = num;
    }

    @Nullable
    public final Integer getTargetType() {
        return this.targetType;
    }

    public final void setTargetType(@Nullable Integer num) {
        this.targetType = num;
    }

    @Nullable
    public final String getTargetValue() {
        return this.targetValue;
    }

    public final void setTargetValue(@Nullable String str) {
        this.targetValue = str;
    }

    public final int getParamsSwitch() {
        return this.paramsSwitch;
    }

    public final void setParamsSwitch(int i) {
        this.paramsSwitch = i;
    }

    @Nullable
    public final Integer getType() {
        return this.type;
    }

    public final void setType(@Nullable Integer num) {
        this.type = num;
    }

    @Nullable
    public final String getValidTime() {
        return this.validTime;
    }

    public final void setValidTime(@Nullable String str) {
        this.validTime = str;
    }
}
