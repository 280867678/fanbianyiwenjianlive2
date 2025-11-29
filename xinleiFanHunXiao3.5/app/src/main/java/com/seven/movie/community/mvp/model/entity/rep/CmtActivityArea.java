package com.seven.movie.community.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.alipay.sdk.widget.C1065j;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b2\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\u000fJ\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003Jw\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0003J\u0012\u0010;\u001a\u00020\u00052\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0002J\t\u0010=\u001a\u00020\u0003HÖ\u0001J\u0006\u0010>\u001a\u00020?J\t\u0010@\u001a\u00020\u0005HÖ\u0001J\u0019\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017¨\u0006F"}, m104d2 = {"Lcom/seven/movie/community/mvp/model/entity/rep/CmtActivityArea;", "Landroid/os/Parcelable;", "brandId", "", "gmtCreate", "", "gmtModified", "id", "imgUrl", "orderNum", "paramsSwitch", TransferTable.COLUMN_STATE, "targetType", "targetValue", "title", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIILjava/lang/String;Ljava/lang/String;)V", "getBrandId", "()I", "setBrandId", "(I)V", "getGmtCreate", "()Ljava/lang/String;", "setGmtCreate", "(Ljava/lang/String;)V", "getGmtModified", "setGmtModified", "getId", "setId", "getImgUrl", "setImgUrl", "getOrderNum", "setOrderNum", "getParamsSwitch", "setParamsSwitch", "getState", "setState", "getTargetType", "setTargetType", "getTargetValue", "setTargetValue", "getTitle", C1065j.f695d, "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "getH5Url", "url", "hashCode", "toPBootADs", "Lcom/seven/movie/commonservice/ad/bean/PBootADs;", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes11.dex */
public final class CmtActivityArea implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    private int brandId;
    @NotNull
    private String gmtCreate;
    @NotNull
    private String gmtModified;

    /* renamed from: id */
    private int f2013id;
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

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new CmtActivityArea(in.readInt(), in.readString(), in.readString(), in.readInt(), in.readString(), in.readInt(), in.readInt(), in.readInt(), in.readInt(), in.readString(), in.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new CmtActivityArea[i];
        }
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
        return this.f2013id;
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
    public final CmtActivityArea copy(int i, @NotNull String gmtCreate, @NotNull String gmtModified, int i2, @NotNull String imgUrl, int i3, int i4, int i5, int i6, @NotNull String targetValue, @NotNull String title) {
        Intrinsics.checkNotNullParameter(gmtCreate, "gmtCreate");
        Intrinsics.checkNotNullParameter(gmtModified, "gmtModified");
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        Intrinsics.checkNotNullParameter(targetValue, "targetValue");
        Intrinsics.checkNotNullParameter(title, "title");
        return new CmtActivityArea(i, gmtCreate, gmtModified, i2, imgUrl, i3, i4, i5, i6, targetValue, title);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmtActivityArea)) {
            return false;
        }
        CmtActivityArea cmtActivityArea = (CmtActivityArea) obj;
        return this.brandId == cmtActivityArea.brandId && Intrinsics.areEqual(this.gmtCreate, cmtActivityArea.gmtCreate) && Intrinsics.areEqual(this.gmtModified, cmtActivityArea.gmtModified) && this.f2013id == cmtActivityArea.f2013id && Intrinsics.areEqual(this.imgUrl, cmtActivityArea.imgUrl) && this.orderNum == cmtActivityArea.orderNum && this.paramsSwitch == cmtActivityArea.paramsSwitch && this.state == cmtActivityArea.state && this.targetType == cmtActivityArea.targetType && Intrinsics.areEqual(this.targetValue, cmtActivityArea.targetValue) && Intrinsics.areEqual(this.title, cmtActivityArea.title);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        hashCode = Integer.valueOf(this.brandId).hashCode();
        int i = hashCode * 31;
        String str = this.gmtCreate;
        int i2 = 0;
        int hashCode7 = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.gmtModified;
        int hashCode8 = str2 != null ? str2.hashCode() : 0;
        hashCode2 = Integer.valueOf(this.f2013id).hashCode();
        int i3 = (((hashCode7 + hashCode8) * 31) + hashCode2) * 31;
        String str3 = this.imgUrl;
        int hashCode9 = str3 != null ? str3.hashCode() : 0;
        hashCode3 = Integer.valueOf(this.orderNum).hashCode();
        hashCode4 = Integer.valueOf(this.paramsSwitch).hashCode();
        hashCode5 = Integer.valueOf(this.state).hashCode();
        hashCode6 = Integer.valueOf(this.targetType).hashCode();
        int i4 = (((((((((i3 + hashCode9) * 31) + hashCode3) * 31) + hashCode4) * 31) + hashCode5) * 31) + hashCode6) * 31;
        String str4 = this.targetValue;
        int hashCode10 = (i4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.title;
        if (str5 != null) {
            i2 = str5.hashCode();
        }
        return hashCode10 + i2;
    }

    @NotNull
    public String toString() {
        return "CmtActivityArea(brandId=" + this.brandId + ", gmtCreate=" + this.gmtCreate + ", gmtModified=" + this.gmtModified + ", id=" + this.f2013id + ", imgUrl=" + this.imgUrl + ", orderNum=" + this.orderNum + ", paramsSwitch=" + this.paramsSwitch + ", state=" + this.state + ", targetType=" + this.targetType + ", targetValue=" + this.targetValue + ", title=" + this.title + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.brandId);
        parcel.writeString(this.gmtCreate);
        parcel.writeString(this.gmtModified);
        parcel.writeInt(this.f2013id);
        parcel.writeString(this.imgUrl);
        parcel.writeInt(this.orderNum);
        parcel.writeInt(this.paramsSwitch);
        parcel.writeInt(this.state);
        parcel.writeInt(this.targetType);
        parcel.writeString(this.targetValue);
        parcel.writeString(this.title);
    }

    public CmtActivityArea(int i, @NotNull String gmtCreate, @NotNull String gmtModified, int i2, @NotNull String imgUrl, int i3, int i4, int i5, int i6, @NotNull String targetValue, @NotNull String title) {
        Intrinsics.checkNotNullParameter(gmtCreate, "gmtCreate");
        Intrinsics.checkNotNullParameter(gmtModified, "gmtModified");
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        Intrinsics.checkNotNullParameter(targetValue, "targetValue");
        Intrinsics.checkNotNullParameter(title, "title");
        this.brandId = i;
        this.gmtCreate = gmtCreate;
        this.gmtModified = gmtModified;
        this.f2013id = i2;
        this.imgUrl = imgUrl;
        this.orderNum = i3;
        this.paramsSwitch = i4;
        this.state = i5;
        this.targetType = i6;
        this.targetValue = targetValue;
        this.title = title;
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
        return this.f2013id;
    }

    public final void setId(int i) {
        this.f2013id = i;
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
        boolean startsWith$default;
        String emptyString = StringUtils.emptyString(str);
        Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(url)");
        String str2 = null;
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(emptyString, "http", false, 2, null);
        if (startsWith$default) {
            return str != null ? str : "";
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        if (sessionBrand != null) {
            str2 = sessionBrand.getH5DownUrl();
        }
        return Intrinsics.stringPlus(str2, str);
    }
}
