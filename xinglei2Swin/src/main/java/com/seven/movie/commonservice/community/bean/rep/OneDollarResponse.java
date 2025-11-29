package com.seven.movie.commonservice.community.bean.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b@\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 a2\u00020\u0001:\u0001aB»\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\u001d\u0010F\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0016HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\t\u0010S\u001a\u00020\u0005HÆ\u0003JÓ\u0001\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010U\u001a\u00020\u0005HÖ\u0001J\u0013\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010YHÖ\u0003J\t\u0010Z\u001a\u00020\u0005HÖ\u0001J\t\u0010[\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001a\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001a\u0010\t\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R\u001a\u0010\n\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R\u001a\u0010\u000b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R\u001a\u0010\f\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001e\"\u0004\b2\u0010 R.\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010\u001cR\u001a\u0010\u0013\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001e\"\u0004\b:\u0010 R\u001a\u0010\u0014\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010 R\u001a\u0010\u0015\u001a\u00020\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u001a\"\u0004\bB\u0010\u001c¨\u0006b"}, d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "Landroid/os/Parcelable;", "actAddr", "", "actAmount", "", "actCode", "actName", "actStatus", "aptStatus", "baseAmount", "bettingAmount", "brandId", "endTime", "id", "imgsPath", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "invitationCode", "peopleNum", "prizeUpId", "remainingSeconds", "", "startTime", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;ILjava/util/ArrayList;Ljava/lang/String;IIJLjava/lang/String;)V", "getActAddr", "()Ljava/lang/String;", "setActAddr", "(Ljava/lang/String;)V", "getActAmount", "()I", "setActAmount", "(I)V", "getActCode", "setActCode", "getActName", "setActName", "getActStatus", "setActStatus", "getAptStatus", "setAptStatus", "getBaseAmount", "setBaseAmount", "getBettingAmount", "setBettingAmount", "getBrandId", "setBrandId", "getEndTime", "setEndTime", "getId", "setId", "getImgsPath", "()Ljava/util/ArrayList;", "setImgsPath", "(Ljava/util/ArrayList;)V", "getInvitationCode", "setInvitationCode", "getPeopleNum", "setPeopleNum", "getPrizeUpId", "setPrizeUpId", "getRemainingSeconds", "()J", "setRemainingSeconds", "(J)V", "getStartTime", "setStartTime", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class OneDollarResponse implements Parcelable {
    private static final int ACTIVITY_AWARD = 1;
    private static final int ACTIVITY_COMING_SOON = 0;
    private static final int ACTIVITY_END = 5;
    private static final int ACTIVITY_PROCESSING = 4;
    private static final int ACTIVITY_REFUND = 2;
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    public static final Companion Companion = new Companion();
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
    private int id;
    @Nullable
    private ArrayList<String> imgsPath;
    @Nullable
    private String invitationCode;
    private int peopleNum;
    private int prizeUpId;
    private long remainingSeconds;
    @Nullable
    private String startTime;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse$Companion;", "", "()V", "ACTIVITY_AWARD", "", "getACTIVITY_AWARD", "()I", "ACTIVITY_COMING_SOON", "getACTIVITY_COMING_SOON", "ACTIVITY_END", "getACTIVITY_END", "ACTIVITY_PROCESSING", "getACTIVITY_PROCESSING", "ACTIVITY_REFUND", "getACTIVITY_REFUND", "CommonService_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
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

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "in");
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            int readInt4 = parcel.readInt();
            int readInt5 = parcel.readInt();
            int readInt6 = parcel.readInt();
            String readString4 = parcel.readString();
            int readInt7 = parcel.readInt();
            if (parcel.readInt() != 0) {
                int readInt8 = parcel.readInt();
                arrayList = new ArrayList(readInt8);
                while (readInt8 != 0) {
                    arrayList.add(parcel.readString());
                    readInt8--;
                }
            } else {
                arrayList = null;
            }
            return new OneDollarResponse(readString, readInt, readString2, readString3, readInt2, readInt3, readInt4, readInt5, readInt6, readString4, readInt7, arrayList, parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readString());
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new OneDollarResponse[i];
        }
    }

    public static /* synthetic */ OneDollarResponse copy$default(OneDollarResponse oneDollarResponse, String str, int i, String str2, String str3, int i2, int i3, int i4, int i5, int i6, String str4, int i7, ArrayList arrayList, String str5, int i8, int i9, long j, String str6, int i10, Object obj) {
        OneDollarResponse oneDollarResponse2 = oneDollarResponse;
        int i11 = i10;
        return oneDollarResponse.copy((i11 & 1) != 0 ? oneDollarResponse2.actAddr : str, (i11 & 2) != 0 ? oneDollarResponse2.actAmount : i, (i11 & 4) != 0 ? oneDollarResponse2.actCode : str2, (i11 & 8) != 0 ? oneDollarResponse2.actName : str3, (i11 & 16) != 0 ? oneDollarResponse2.actStatus : i2, (i11 & 32) != 0 ? oneDollarResponse2.aptStatus : i3, (i11 & 64) != 0 ? oneDollarResponse2.baseAmount : i4, (i11 & 128) != 0 ? oneDollarResponse2.bettingAmount : i5, (i11 & 256) != 0 ? oneDollarResponse2.brandId : i6, (i11 & 512) != 0 ? oneDollarResponse2.endTime : str4, (i11 & 1024) != 0 ? oneDollarResponse2.id : i7, (i11 & 2048) != 0 ? oneDollarResponse2.imgsPath : arrayList, (i11 & 4096) != 0 ? oneDollarResponse2.invitationCode : str5, (i11 & 8192) != 0 ? oneDollarResponse2.peopleNum : i8, (i11 & 16384) != 0 ? oneDollarResponse2.prizeUpId : i9, (i11 & 32768) != 0 ? oneDollarResponse2.remainingSeconds : j, (i11 & 65536) != 0 ? oneDollarResponse2.startTime : str6);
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
        return this.id;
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

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof OneDollarResponse) {
                OneDollarResponse oneDollarResponse = (OneDollarResponse) obj;
                if (Intrinsics.areEqual(this.actAddr, oneDollarResponse.actAddr) && this.actAmount == oneDollarResponse.actAmount && Intrinsics.areEqual(this.actCode, oneDollarResponse.actCode) && Intrinsics.areEqual(this.actName, oneDollarResponse.actName) && this.actStatus == oneDollarResponse.actStatus && this.aptStatus == oneDollarResponse.aptStatus && this.baseAmount == oneDollarResponse.baseAmount && this.bettingAmount == oneDollarResponse.bettingAmount && this.brandId == oneDollarResponse.brandId && Intrinsics.areEqual(this.endTime, oneDollarResponse.endTime) && this.id == oneDollarResponse.id && Intrinsics.areEqual(this.imgsPath, oneDollarResponse.imgsPath) && Intrinsics.areEqual(this.invitationCode, oneDollarResponse.invitationCode) && this.peopleNum == oneDollarResponse.peopleNum && this.prizeUpId == oneDollarResponse.prizeUpId && this.remainingSeconds == oneDollarResponse.remainingSeconds && Intrinsics.areEqual(this.startTime, oneDollarResponse.startTime)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.actAddr;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.actAmount) * 31;
        String str2 = this.actCode;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        str2 = this.actName;
        hashCode = (((((((((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.actStatus) * 31) + this.aptStatus) * 31) + this.baseAmount) * 31) + this.bettingAmount) * 31) + this.brandId) * 31;
        str2 = this.endTime;
        hashCode = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.id) * 31;
        ArrayList arrayList = this.imgsPath;
        hashCode = (hashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        str2 = this.invitationCode;
        hashCode = (((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.peopleNum) * 31) + this.prizeUpId) * 31;
        long j = this.remainingSeconds;
        hashCode = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        str2 = this.startTime;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OneDollarResponse(actAddr=");
        stringBuilder.append(this.actAddr);
        stringBuilder.append(", actAmount=");
        stringBuilder.append(this.actAmount);
        stringBuilder.append(", actCode=");
        stringBuilder.append(this.actCode);
        stringBuilder.append(", actName=");
        stringBuilder.append(this.actName);
        stringBuilder.append(", actStatus=");
        stringBuilder.append(this.actStatus);
        stringBuilder.append(", aptStatus=");
        stringBuilder.append(this.aptStatus);
        stringBuilder.append(", baseAmount=");
        stringBuilder.append(this.baseAmount);
        stringBuilder.append(", bettingAmount=");
        stringBuilder.append(this.bettingAmount);
        stringBuilder.append(", brandId=");
        stringBuilder.append(this.brandId);
        stringBuilder.append(", endTime=");
        stringBuilder.append(this.endTime);
        stringBuilder.append(", id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", imgsPath=");
        stringBuilder.append(this.imgsPath);
        stringBuilder.append(", invitationCode=");
        stringBuilder.append(this.invitationCode);
        stringBuilder.append(", peopleNum=");
        stringBuilder.append(this.peopleNum);
        stringBuilder.append(", prizeUpId=");
        stringBuilder.append(this.prizeUpId);
        stringBuilder.append(", remainingSeconds=");
        stringBuilder.append(this.remainingSeconds);
        stringBuilder.append(", startTime=");
        stringBuilder.append(this.startTime);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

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
        parcel.writeInt(this.id);
        Collection<String> collection = this.imgsPath;
        if (collection != null) {
            parcel.writeInt(1);
            parcel.writeInt(collection.size());
            for (String writeString : collection) {
                parcel.writeString(writeString);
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
        this.id = i7;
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
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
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
        int i11 = i10;
        this((i11 & 1) != 0 ? null : str, i, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, i2, i3, i4, i5, i6, (i11 & 512) != 0 ? null : str4, i7, (i11 & 2048) != 0 ? null : arrayList, (i11 & 4096) != 0 ? null : str5, i8, i9, j, (i11 & 65536) != 0 ? null : str6);
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    public final void setStartTime(@Nullable String str) {
        this.startTime = str;
    }
}
