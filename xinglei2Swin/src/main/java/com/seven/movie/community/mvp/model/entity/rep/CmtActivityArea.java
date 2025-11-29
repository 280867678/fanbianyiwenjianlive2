package com.seven.movie.community.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import defpackage.C$r8$java8methods$utility$Integer$hashCode$II;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b2\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\u000fJ\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003Jw\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0003J\u0012\u0010;\u001a\u00020\u00052\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0002J\t\u0010=\u001a\u00020\u0003HÖ\u0001J\u0006\u0010>\u001a\u00020?J\t\u0010@\u001a\u00020\u0005HÖ\u0001J\u0019\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010\n\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001a\u0010\f\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001a\u0010\r\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017¨\u0006F"}, d2 = {"Lcom/seven/movie/community/mvp/model/entity/rep/CmtActivityArea;", "Landroid/os/Parcelable;", "brandId", "", "gmtCreate", "", "gmtModified", "id", "imgUrl", "orderNum", "paramsSwitch", "state", "targetType", "targetValue", "title", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIILjava/lang/String;Ljava/lang/String;)V", "getBrandId", "()I", "setBrandId", "(I)V", "getGmtCreate", "()Ljava/lang/String;", "setGmtCreate", "(Ljava/lang/String;)V", "getGmtModified", "setGmtModified", "getId", "setId", "getImgUrl", "setImgUrl", "getOrderNum", "setOrderNum", "getParamsSwitch", "setParamsSwitch", "getState", "setState", "getTargetType", "setTargetType", "getTargetValue", "setTargetValue", "getTitle", "setTitle", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "getH5Url", "url", "hashCode", "toPBootADs", "Lcom/seven/movie/commonservice/ad/bean/PBootADs;", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CmtActivityArea implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    private int brandId;
    @NotNull
    private String gmtCreate;
    @NotNull
    private String gmtModified;
    private int id;
    @NotNull
    private String imgUrl;
    private int orderNum;
    private int paramsSwitch;
    private int state;
    private int targetType;
    @NotNull
    private String targetValue;
    @NotNull
    private String title;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new CmtActivityArea(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new CmtActivityArea[i];
        }
    }

    public static /* synthetic */ CmtActivityArea copy$default(CmtActivityArea cmtActivityArea, int i, String str, String str2, int i2, String str3, int i3, int i4, int i5, int i6, String str4, String str5, int i7, Object obj) {
        CmtActivityArea cmtActivityArea2 = cmtActivityArea;
        int i8 = i7;
        return cmtActivityArea.copy((i8 & 1) != 0 ? cmtActivityArea2.brandId : i, (i8 & 2) != 0 ? cmtActivityArea2.gmtCreate : str, (i8 & 4) != 0 ? cmtActivityArea2.gmtModified : str2, (i8 & 8) != 0 ? cmtActivityArea2.id : i2, (i8 & 16) != 0 ? cmtActivityArea2.imgUrl : str3, (i8 & 32) != 0 ? cmtActivityArea2.orderNum : i3, (i8 & 64) != 0 ? cmtActivityArea2.paramsSwitch : i4, (i8 & 128) != 0 ? cmtActivityArea2.state : i5, (i8 & 256) != 0 ? cmtActivityArea2.targetType : i6, (i8 & 512) != 0 ? cmtActivityArea2.targetValue : str4, (i8 & 1024) != 0 ? cmtActivityArea2.title : str5);
    }

    public final int component1() {
        return this.brandId;
    }

    @NotNull
    public final String component10() {
        return this.targetValue;
    }

    @NotNull
    public final String component11() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.gmtCreate;
    }

    @NotNull
    public final String component3() {
        return this.gmtModified;
    }

    public final int component4() {
        return this.id;
    }

    @NotNull
    public final String component5() {
        return this.imgUrl;
    }

    public final int component6() {
        return this.orderNum;
    }

    public final int component7() {
        return this.paramsSwitch;
    }

    public final int component8() {
        return this.state;
    }

    public final int component9() {
        return this.targetType;
    }

    @NotNull
    public final CmtActivityArea copy(int i, @NotNull String str, @NotNull String str2, int i2, @NotNull String str3, int i3, int i4, int i5, int i6, @NotNull String str4, @NotNull String str5) {
        String str6 = str;
        Intrinsics.checkNotNullParameter(str, "gmtCreate");
        String str7 = str2;
        Intrinsics.checkNotNullParameter(str7, "gmtModified");
        String str8 = str3;
        Intrinsics.checkNotNullParameter(str8, "imgUrl");
        String str9 = str4;
        Intrinsics.checkNotNullParameter(str9, "targetValue");
        String str10 = str5;
        Intrinsics.checkNotNullParameter(str10, "title");
        return new CmtActivityArea(i, str6, str7, i2, str8, i3, i4, i5, i6, str9, str10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof CmtActivityArea) {
                CmtActivityArea cmtActivityArea = (CmtActivityArea) obj;
                if (this.brandId == cmtActivityArea.brandId && Intrinsics.areEqual(this.gmtCreate, cmtActivityArea.gmtCreate) && Intrinsics.areEqual(this.gmtModified, cmtActivityArea.gmtModified) && this.id == cmtActivityArea.id && Intrinsics.areEqual(this.imgUrl, cmtActivityArea.imgUrl) && this.orderNum == cmtActivityArea.orderNum && this.paramsSwitch == cmtActivityArea.paramsSwitch && this.state == cmtActivityArea.state && this.targetType == cmtActivityArea.targetType && Intrinsics.areEqual(this.targetValue, cmtActivityArea.targetValue) && Intrinsics.areEqual(this.title, cmtActivityArea.title)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.brandId) * 31;
        String str = this.gmtCreate;
        int i = 0;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        str = this.gmtModified;
        hashCode = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.id)) * 31;
        str = this.imgUrl;
        hashCode = (((((((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.orderNum)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.paramsSwitch)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.state)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.targetType)) * 31;
        str = this.targetValue;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        str = this.title;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CmtActivityArea(brandId=");
        stringBuilder.append(this.brandId);
        stringBuilder.append(", gmtCreate=");
        stringBuilder.append(this.gmtCreate);
        stringBuilder.append(", gmtModified=");
        stringBuilder.append(this.gmtModified);
        stringBuilder.append(", id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", imgUrl=");
        stringBuilder.append(this.imgUrl);
        stringBuilder.append(", orderNum=");
        stringBuilder.append(this.orderNum);
        stringBuilder.append(", paramsSwitch=");
        stringBuilder.append(this.paramsSwitch);
        stringBuilder.append(", state=");
        stringBuilder.append(this.state);
        stringBuilder.append(", targetType=");
        stringBuilder.append(this.targetType);
        stringBuilder.append(", targetValue=");
        stringBuilder.append(this.targetValue);
        stringBuilder.append(", title=");
        stringBuilder.append(this.title);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.brandId);
        parcel.writeString(this.gmtCreate);
        parcel.writeString(this.gmtModified);
        parcel.writeInt(this.id);
        parcel.writeString(this.imgUrl);
        parcel.writeInt(this.orderNum);
        parcel.writeInt(this.paramsSwitch);
        parcel.writeInt(this.state);
        parcel.writeInt(this.targetType);
        parcel.writeString(this.targetValue);
        parcel.writeString(this.title);
    }

    public CmtActivityArea(int i, @NotNull String str, @NotNull String str2, int i2, @NotNull String str3, int i3, int i4, int i5, int i6, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "gmtCreate");
        Intrinsics.checkNotNullParameter(str2, "gmtModified");
        Intrinsics.checkNotNullParameter(str3, "imgUrl");
        Intrinsics.checkNotNullParameter(str4, "targetValue");
        Intrinsics.checkNotNullParameter(str5, "title");
        this.brandId = i;
        this.gmtCreate = str;
        this.gmtModified = str2;
        this.id = i2;
        this.imgUrl = str3;
        this.orderNum = i3;
        this.paramsSwitch = i4;
        this.state = i5;
        this.targetType = i6;
        this.targetValue = str4;
        this.title = str5;
    }

    public final int getBrandId() {
        return this.brandId;
    }

    public final void setBrandId(int i) {
        this.brandId = i;
    }

    @NotNull
    public final String getGmtCreate() {
        return this.gmtCreate;
    }

    public final void setGmtCreate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gmtCreate = str;
    }

    @NotNull
    public final String getGmtModified() {
        return this.gmtModified;
    }

    public final void setGmtModified(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gmtModified = str;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    @NotNull
    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final void setImgUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imgUrl = str;
    }

    public final int getOrderNum() {
        return this.orderNum;
    }

    public final void setOrderNum(int i) {
        this.orderNum = i;
    }

    public final int getParamsSwitch() {
        return this.paramsSwitch;
    }

    public final void setParamsSwitch(int i) {
        this.paramsSwitch = i;
    }

    public final int getState() {
        return this.state;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final int getTargetType() {
        return this.targetType;
    }

    public final void setTargetType(int i) {
        this.targetType = i;
    }

    @NotNull
    public final String getTargetValue() {
        return this.targetValue;
    }

    public final void setTargetValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetValue = str;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    @NotNull
    public final PBootADs toPBootADs() {
        PBootADs pBootADs = new PBootADs();
        pBootADs.setTargetType(this.targetType);
        pBootADs.setTargetValue(this.targetValue);
        pBootADs.setAndroidUrl(getH5Url(this.targetValue));
        pBootADs.setParamsSwitch(this.paramsSwitch);
        pBootADs.setTitle(this.title);
        pBootADs.setNoRecord(true);
        return pBootADs;
    }

    private final String getH5Url(String str) {
        String emptyString = StringUtils.emptyString(str);
        Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(url)");
        String str2 = null;
        if (StringsKt.startsWith$default(emptyString, "http", false, 2, null)) {
            return str != null ? str : "";
        } else {
            ISessionBrand iSessionBrand = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
            SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
            if (sessionBrand != null) {
                str2 = sessionBrand.getH5DownUrl();
            }
            return Intrinsics.stringPlus(str2, str);
        }
    }
}
