package com.seven.movie.home.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0013J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J¬\u0001\u0010D\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010EJ\t\u0010F\u001a\u00020\u0003HÖ\u0001J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u00020\u0003HÖ\u0001J\t\u0010L\u001a\u00020\u0007HÖ\u0001J\u0019\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\u001e\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010 \"\u0004\b2\u0010\"R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u0010\u0017R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010 \"\u0004\b6\u0010\"¨\u0006R"}, d2 = {"Lcom/seven/movie/home/mvp/model/entity/rep/PageItem;", "Landroid/os/Parcelable;", "homepageId", "", "id", "imgSize", "imgUrl", "", "moduleId", "moduleVods", "", "Lcom/seven/movie/home/mvp/model/entity/rep/ModuleVod;", "name", "orderNum", "targetType", "targetValue", "paramsSwitch", "type", "validTime", "(Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;)V", "getHomepageId", "()Ljava/lang/Integer;", "setHomepageId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getId", "setId", "getImgSize", "()I", "setImgSize", "(I)V", "getImgUrl", "()Ljava/lang/String;", "setImgUrl", "(Ljava/lang/String;)V", "getModuleId", "setModuleId", "getModuleVods", "()Ljava/util/List;", "setModuleVods", "(Ljava/util/List;)V", "getName", "setName", "getOrderNum", "setOrderNum", "getParamsSwitch", "setParamsSwitch", "getTargetType", "setTargetType", "getTargetValue", "setTargetValue", "getType", "setType", "getValidTime", "setValidTime", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;)Lcom/seven/movie/home/mvp/model/entity/rep/PageItem;", "describeContents", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes11.dex */
public final class PageItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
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
    /* loaded from: classes11.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(in, "in");
            Integer valueOf = in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null;
            Integer valueOf2 = in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null;
            int readInt = in.readInt();
            String readString = in.readString();
            Integer valueOf3 = in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null;
            if (in.readInt() != 0) {
                int readInt2 = in.readInt();
                arrayList = new ArrayList(readInt2);
                while (readInt2 != 0) {
                    arrayList.add((ModuleVod) ModuleVod.CREATOR.createFromParcel(in));
                    readInt2--;
                }
            } else {
                arrayList = null;
            }
            return new PageItem(valueOf, valueOf2, readInt, readString, valueOf3, arrayList, in.readString(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readString(), in.readInt(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new PageItem[i];
        }
    }

    public PageItem() {
        this(null, null, 0, null, null, null, null, null, null, null, 0, null, null, 8191, null);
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageItem)) {
            return false;
        }
        PageItem pageItem = (PageItem) obj;
        return Intrinsics.areEqual(this.homepageId, pageItem.homepageId) && Intrinsics.areEqual(this.id, pageItem.id) && this.imgSize == pageItem.imgSize && Intrinsics.areEqual(this.imgUrl, pageItem.imgUrl) && Intrinsics.areEqual(this.moduleId, pageItem.moduleId) && Intrinsics.areEqual(this.moduleVods, pageItem.moduleVods) && Intrinsics.areEqual(this.name, pageItem.name) && Intrinsics.areEqual(this.orderNum, pageItem.orderNum) && Intrinsics.areEqual(this.targetType, pageItem.targetType) && Intrinsics.areEqual(this.targetValue, pageItem.targetValue) && this.paramsSwitch == pageItem.paramsSwitch && Intrinsics.areEqual(this.type, pageItem.type) && Intrinsics.areEqual(this.validTime, pageItem.validTime);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        Integer num = this.homepageId;
        int i = 0;
        int hashCode3 = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.id;
        int hashCode4 = num2 != null ? num2.hashCode() : 0;
        hashCode = Integer.valueOf(this.imgSize).hashCode();
        int i2 = (((hashCode3 + hashCode4) * 31) + hashCode) * 31;
        String str = this.imgUrl;
        int hashCode5 = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num3 = this.moduleId;
        int hashCode6 = (hashCode5 + (num3 != null ? num3.hashCode() : 0)) * 31;
        List<ModuleVod> list = this.moduleVods;
        int hashCode7 = (hashCode6 + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.name;
        int hashCode8 = (hashCode7 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num4 = this.orderNum;
        int hashCode9 = (hashCode8 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.targetType;
        int hashCode10 = (hashCode9 + (num5 != null ? num5.hashCode() : 0)) * 31;
        String str3 = this.targetValue;
        int hashCode11 = str3 != null ? str3.hashCode() : 0;
        hashCode2 = Integer.valueOf(this.paramsSwitch).hashCode();
        int i3 = (((hashCode10 + hashCode11) * 31) + hashCode2) * 31;
        Integer num6 = this.type;
        int hashCode12 = (i3 + (num6 != null ? num6.hashCode() : 0)) * 31;
        String str4 = this.validTime;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode12 + i;
    }

    @NotNull
    public String toString() {
        return "PageItem(homepageId=" + this.homepageId + ", id=" + this.id + ", imgSize=" + this.imgSize + ", imgUrl=" + this.imgUrl + ", moduleId=" + this.moduleId + ", moduleVods=" + this.moduleVods + ", name=" + this.name + ", orderNum=" + this.orderNum + ", targetType=" + this.targetType + ", targetValue=" + this.targetValue + ", paramsSwitch=" + this.paramsSwitch + ", type=" + this.type + ", validTime=" + this.validTime + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Integer num = this.homepageId;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        Integer num2 = this.id;
        if (num2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.imgSize);
        parcel.writeString(this.imgUrl);
        Integer num3 = this.moduleId;
        if (num3 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        } else {
            parcel.writeInt(0);
        }
        List<ModuleVod> list = this.moduleVods;
        if (list != null) {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (ModuleVod moduleVod : list) {
                moduleVod.writeToParcel(parcel, 0);
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.name);
        Integer num4 = this.orderNum;
        if (num4 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
        } else {
            parcel.writeInt(0);
        }
        Integer num5 = this.targetType;
        if (num5 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num5.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.targetValue);
        parcel.writeInt(this.paramsSwitch);
        Integer num6 = this.type;
        if (num6 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num6.intValue());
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

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ PageItem(java.lang.Integer r16, java.lang.Integer r17, int r18, java.lang.String r19, java.lang.Integer r20, java.util.List r21, java.lang.String r22, java.lang.Integer r23, java.lang.Integer r24, java.lang.String r25, int r26, java.lang.Integer r27, java.lang.String r28, int r29, kotlin.jvm.internal.DefaultConstructorMarker r30) {
        /*
            r15 = this;
            r0 = r29
            r1 = r0 & 1
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            if (r1 == 0) goto L_0x000d
            r1 = r3
            goto L_0x000f
        L_0x000d:
            r1 = r16
        L_0x000f:
            r4 = r0 & 2
            if (r4 == 0) goto L_0x0015
            r4 = r3
            goto L_0x0017
        L_0x0015:
            r4 = r17
        L_0x0017:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x001c
            goto L_0x001e
        L_0x001c:
            r2 = r18
        L_0x001e:
            r5 = r0 & 8
            r6 = 0
            if (r5 == 0) goto L_0x0025
            r5 = r6
            goto L_0x0027
        L_0x0025:
            r5 = r19
        L_0x0027:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x002d
            r7 = r3
            goto L_0x002f
        L_0x002d:
            r7 = r20
        L_0x002f:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0039
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            goto L_0x003b
        L_0x0039:
            r8 = r21
        L_0x003b:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0041
            r9 = r6
            goto L_0x0043
        L_0x0041:
            r9 = r22
        L_0x0043:
            r10 = r0 & 128(0x80, float:1.794E-43)
            if (r10 == 0) goto L_0x0049
            r10 = r3
            goto L_0x004b
        L_0x0049:
            r10 = r23
        L_0x004b:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0051
            r11 = r3
            goto L_0x0053
        L_0x0051:
            r11 = r24
        L_0x0053:
            r12 = r0 & 512(0x200, float:7.175E-43)
            if (r12 == 0) goto L_0x0059
            r12 = r6
            goto L_0x005b
        L_0x0059:
            r12 = r25
        L_0x005b:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x0061
            r13 = 1
            goto L_0x0063
        L_0x0061:
            r13 = r26
        L_0x0063:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0068
            goto L_0x006a
        L_0x0068:
            r3 = r27
        L_0x006a:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x006f
            goto L_0x0071
        L_0x006f:
            r6 = r28
        L_0x0071:
            r16 = r15
            r17 = r1
            r18 = r4
            r19 = r2
            r20 = r5
            r21 = r7
            r22 = r8
            r23 = r9
            r24 = r10
            r25 = r11
            r26 = r12
            r27 = r13
            r28 = r3
            r29 = r6
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.model.entity.rep.PageItem.<init>(java.lang.Integer, java.lang.Integer, int, java.lang.String, java.lang.Integer, java.util.List, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, int, java.lang.Integer, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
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
