package com.seven.movie.commonservice.community.bean.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b@\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 a2\u00020\u0001:\u0001aB»\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\u001d\u0010F\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0016HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\t\u0010S\u001a\u00020\u0005HÆ\u0003JÓ\u0001\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010U\u001a\u00020\u0005HÖ\u0001J\u0013\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010YHÖ\u0003J\t\u0010Z\u001a\u00020\u0005HÖ\u0001J\t\u0010[\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001e\"\u0004\b2\u0010 R.\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010\u001cR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001e\"\u0004\b:\u0010 R\u001a\u0010\u0014\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010 R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u001a\"\u0004\bB\u0010\u001c¨\u0006b"}, m104d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "Landroid/os/Parcelable;", "actAddr", "", "actAmount", "", "actCode", "actName", "actStatus", "aptStatus", "baseAmount", "bettingAmount", "brandId", "endTime", "id", "imgsPath", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "invitationCode", "peopleNum", "prizeUpId", "remainingSeconds", "", "startTime", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;ILjava/util/ArrayList;Ljava/lang/String;IIJLjava/lang/String;)V", "getActAddr", "()Ljava/lang/String;", "setActAddr", "(Ljava/lang/String;)V", "getActAmount", "()I", "setActAmount", "(I)V", "getActCode", "setActCode", "getActName", "setActName", "getActStatus", "setActStatus", "getAptStatus", "setAptStatus", "getBaseAmount", "setBaseAmount", "getBettingAmount", "setBettingAmount", "getBrandId", "setBrandId", "getEndTime", "setEndTime", "getId", "setId", "getImgsPath", "()Ljava/util/ArrayList;", "setImgsPath", "(Ljava/util/ArrayList;)V", "getInvitationCode", "setInvitationCode", "getPeopleNum", "setPeopleNum", "getPrizeUpId", "setPrizeUpId", "getRemainingSeconds", "()J", "setRemainingSeconds", "(J)V", "getStartTime", "setStartTime", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes10.dex */
public final class OneDollarResponse implements Parcelable {
    private static final int ACTIVITY_COMING_SOON = 0;
    @Nullable
    private String actAddr;
    private int actAmount;
    @Nullable
    private String actCode;
    @Nullable
    private String actName;
    private int actStatus;
    private int aptStatus;
    private int baseAmount;
    private int bettingAmount;
    private int brandId;
    @Nullable
    private String endTime;

    /* renamed from: id */
    private int f1921id;
    @Nullable
    private ArrayList<String> imgsPath;
    @Nullable
    private String invitationCode;
    private int peopleNum;
    private int prizeUpId;
    private long remainingSeconds;
    @Nullable
    private String startTime;
    public static final Companion Companion = new Companion(null);
    private static final int ACTIVITY_AWARD = 1;
    private static final int ACTIVITY_REFUND = 2;
    private static final int ACTIVITY_PROCESSING = 4;
    private static final int ACTIVITY_END = 5;
    public static final Parcelable.Creator CREATOR = new Creator();

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(in, "in");
            String readString = in.readString();
            int readInt = in.readInt();
            String readString2 = in.readString();
            String readString3 = in.readString();
            int readInt2 = in.readInt();
            int readInt3 = in.readInt();
            int readInt4 = in.readInt();
            int readInt5 = in.readInt();
            int readInt6 = in.readInt();
            String readString4 = in.readString();
            int readInt7 = in.readInt();
            if (in.readInt() != 0) {
                int readInt8 = in.readInt();
                arrayList = new ArrayList(readInt8);
                while (readInt8 != 0) {
                    arrayList.add(in.readString());
                    readInt8--;
                }
            } else {
                arrayList = null;
            }
            return new OneDollarResponse(readString, readInt, readString2, readString3, readInt2, readInt3, readInt4, readInt5, readInt6, readString4, readInt7, arrayList, in.readString(), in.readInt(), in.readInt(), in.readLong(), in.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new OneDollarResponse[i];
        }
    }

    @Nullable
    public final String component1() {
        return this.actAddr;
    }

    @Nullable
    public final String component10() {
        return this.endTime;
    }

    public final int component11() {
        return this.f1921id;
    }

    @Nullable
    public final ArrayList<String> component12() {
        return this.imgsPath;
    }

    @Nullable
    public final String component13() {
        return this.invitationCode;
    }

    public final int component14() {
        return this.peopleNum;
    }

    public final int component15() {
        return this.prizeUpId;
    }

    public final long component16() {
        return this.remainingSeconds;
    }

    @Nullable
    public final String component17() {
        return this.startTime;
    }

    public final int component2() {
        return this.actAmount;
    }

    @Nullable
    public final String component3() {
        return this.actCode;
    }

    @Nullable
    public final String component4() {
        return this.actName;
    }

    public final int component5() {
        return this.actStatus;
    }

    public final int component6() {
        return this.aptStatus;
    }

    public final int component7() {
        return this.baseAmount;
    }

    public final int component8() {
        return this.bettingAmount;
    }

    public final int component9() {
        return this.brandId;
    }

    @NotNull
    public final OneDollarResponse copy(@Nullable String str, int i, @Nullable String str2, @Nullable String str3, int i2, int i3, int i4, int i5, int i6, @Nullable String str4, int i7, @Nullable ArrayList<String> arrayList, @Nullable String str5, int i8, int i9, long j, @Nullable String str6) {
        return new OneDollarResponse(str, i, str2, str3, i2, i3, i4, i5, i6, str4, i7, arrayList, str5, i8, i9, j, str6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OneDollarResponse)) {
            return false;
        }
        OneDollarResponse oneDollarResponse = (OneDollarResponse) obj;
        return Intrinsics.areEqual(this.actAddr, oneDollarResponse.actAddr) && this.actAmount == oneDollarResponse.actAmount && Intrinsics.areEqual(this.actCode, oneDollarResponse.actCode) && Intrinsics.areEqual(this.actName, oneDollarResponse.actName) && this.actStatus == oneDollarResponse.actStatus && this.aptStatus == oneDollarResponse.aptStatus && this.baseAmount == oneDollarResponse.baseAmount && this.bettingAmount == oneDollarResponse.bettingAmount && this.brandId == oneDollarResponse.brandId && Intrinsics.areEqual(this.endTime, oneDollarResponse.endTime) && this.f1921id == oneDollarResponse.f1921id && Intrinsics.areEqual(this.imgsPath, oneDollarResponse.imgsPath) && Intrinsics.areEqual(this.invitationCode, oneDollarResponse.invitationCode) && this.peopleNum == oneDollarResponse.peopleNum && this.prizeUpId == oneDollarResponse.prizeUpId && this.remainingSeconds == oneDollarResponse.remainingSeconds && Intrinsics.areEqual(this.startTime, oneDollarResponse.startTime);
    }

    public int hashCode() {
        String str = this.actAddr;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.actAmount) * 31;
        String str2 = this.actCode;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.actName;
        int hashCode3 = (((((((((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.actStatus) * 31) + this.aptStatus) * 31) + this.baseAmount) * 31) + this.bettingAmount) * 31) + this.brandId) * 31;
        String str4 = this.endTime;
        int hashCode4 = (((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.f1921id) * 31;
        ArrayList<String> arrayList = this.imgsPath;
        int hashCode5 = (hashCode4 + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        String str5 = this.invitationCode;
        int hashCode6 = str5 != null ? str5.hashCode() : 0;
        long j = this.remainingSeconds;
        int i2 = (((((((hashCode5 + hashCode6) * 31) + this.peopleNum) * 31) + this.prizeUpId) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str6 = this.startTime;
        if (str6 != null) {
            i = str6.hashCode();
        }
        return i2 + i;
    }

    @NotNull
    public String toString() {
        return "OneDollarResponse(actAddr=" + this.actAddr + ", actAmount=" + this.actAmount + ", actCode=" + this.actCode + ", actName=" + this.actName + ", actStatus=" + this.actStatus + ", aptStatus=" + this.aptStatus + ", baseAmount=" + this.baseAmount + ", bettingAmount=" + this.bettingAmount + ", brandId=" + this.brandId + ", endTime=" + this.endTime + ", id=" + this.f1921id + ", imgsPath=" + this.imgsPath + ", invitationCode=" + this.invitationCode + ", peopleNum=" + this.peopleNum + ", prizeUpId=" + this.prizeUpId + ", remainingSeconds=" + this.remainingSeconds + ", startTime=" + this.startTime + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.actAddr);
        parcel.writeInt(this.actAmount);
        parcel.writeString(this.actCode);
        parcel.writeString(this.actName);
        parcel.writeInt(this.actStatus);
        parcel.writeInt(this.aptStatus);
        parcel.writeInt(this.baseAmount);
        parcel.writeInt(this.bettingAmount);
        parcel.writeInt(this.brandId);
        parcel.writeString(this.endTime);
        parcel.writeInt(this.f1921id);
        ArrayList<String> arrayList = this.imgsPath;
        if (arrayList != null) {
            parcel.writeInt(1);
            parcel.writeInt(arrayList.size());
            for (String str : arrayList) {
                parcel.writeString(str);
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.invitationCode);
        parcel.writeInt(this.peopleNum);
        parcel.writeInt(this.prizeUpId);
        parcel.writeLong(this.remainingSeconds);
        parcel.writeString(this.startTime);
    }

    public OneDollarResponse(@Nullable String str, int i, @Nullable String str2, @Nullable String str3, int i2, int i3, int i4, int i5, int i6, @Nullable String str4, int i7, @Nullable ArrayList<String> arrayList, @Nullable String str5, int i8, int i9, long j, @Nullable String str6) {
        this.actAddr = str;
        this.actAmount = i;
        this.actCode = str2;
        this.actName = str3;
        this.actStatus = i2;
        this.aptStatus = i3;
        this.baseAmount = i4;
        this.bettingAmount = i5;
        this.brandId = i6;
        this.endTime = str4;
        this.f1921id = i7;
        this.imgsPath = arrayList;
        this.invitationCode = str5;
        this.peopleNum = i8;
        this.prizeUpId = i9;
        this.remainingSeconds = j;
        this.startTime = str6;
    }

    @Nullable
    public final String getActAddr() {
        return this.actAddr;
    }

    public final void setActAddr(@Nullable String str) {
        this.actAddr = str;
    }

    public final int getActAmount() {
        return this.actAmount;
    }

    public final void setActAmount(int i) {
        this.actAmount = i;
    }

    @Nullable
    public final String getActCode() {
        return this.actCode;
    }

    public final void setActCode(@Nullable String str) {
        this.actCode = str;
    }

    @Nullable
    public final String getActName() {
        return this.actName;
    }

    public final void setActName(@Nullable String str) {
        this.actName = str;
    }

    public final int getActStatus() {
        return this.actStatus;
    }

    public final void setActStatus(int i) {
        this.actStatus = i;
    }

    public final int getAptStatus() {
        return this.aptStatus;
    }

    public final void setAptStatus(int i) {
        this.aptStatus = i;
    }

    public final int getBaseAmount() {
        return this.baseAmount;
    }

    public final void setBaseAmount(int i) {
        this.baseAmount = i;
    }

    public final int getBettingAmount() {
        return this.bettingAmount;
    }

    public final void setBettingAmount(int i) {
        this.bettingAmount = i;
    }

    public final int getBrandId() {
        return this.brandId;
    }

    public final void setBrandId(int i) {
        this.brandId = i;
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    public final void setEndTime(@Nullable String str) {
        this.endTime = str;
    }

    public final int getId() {
        return this.f1921id;
    }

    public final void setId(int i) {
        this.f1921id = i;
    }

    @Nullable
    public final ArrayList<String> getImgsPath() {
        return this.imgsPath;
    }

    public final void setImgsPath(@Nullable ArrayList<String> arrayList) {
        this.imgsPath = arrayList;
    }

    @Nullable
    public final String getInvitationCode() {
        return this.invitationCode;
    }

    public final void setInvitationCode(@Nullable String str) {
        this.invitationCode = str;
    }

    public final int getPeopleNum() {
        return this.peopleNum;
    }

    public final void setPeopleNum(int i) {
        this.peopleNum = i;
    }

    public final int getPrizeUpId() {
        return this.prizeUpId;
    }

    public final void setPrizeUpId(int i) {
        this.prizeUpId = i;
    }

    public final long getRemainingSeconds() {
        return this.remainingSeconds;
    }

    public final void setRemainingSeconds(long j) {
        this.remainingSeconds = j;
    }

    public /* synthetic */ OneDollarResponse(String str, int i, String str2, String str3, int i2, int i3, int i4, int i5, int i6, String str4, int i7, ArrayList arrayList, String str5, int i8, int i9, long j, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, i, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, i2, i3, i4, i5, i6, (i10 & 512) != 0 ? null : str4, i7, (i10 & 2048) != 0 ? null : arrayList, (i10 & 4096) != 0 ? null : str5, i8, i9, j, (i10 & 65536) != 0 ? null : str6);
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    public final void setStartTime(@Nullable String str) {
        this.startTime = str;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse$Companion;", "", "()V", "ACTIVITY_AWARD", "", "getACTIVITY_AWARD", "()I", "ACTIVITY_COMING_SOON", "getACTIVITY_COMING_SOON", "ACTIVITY_END", "getACTIVITY_END", "ACTIVITY_PROCESSING", "getACTIVITY_PROCESSING", "ACTIVITY_REFUND", "getACTIVITY_REFUND", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getACTIVITY_COMING_SOON() {
            return OneDollarResponse.ACTIVITY_COMING_SOON;
        }

        public final int getACTIVITY_AWARD() {
            return OneDollarResponse.ACTIVITY_AWARD;
        }

        public final int getACTIVITY_REFUND() {
            return OneDollarResponse.ACTIVITY_REFUND;
        }

        public final int getACTIVITY_PROCESSING() {
            return OneDollarResponse.ACTIVITY_PROCESSING;
        }

        public final int getACTIVITY_END() {
            return OneDollarResponse.ACTIVITY_END;
        }
    }
}
