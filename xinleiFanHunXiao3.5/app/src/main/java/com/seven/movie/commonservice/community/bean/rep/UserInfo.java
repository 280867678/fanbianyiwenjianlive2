package com.seven.movie.commonservice.community.bean.rep;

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
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u0006\u0010%\u001a\u00020\nJ\u000e\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u0003J\u0006\u0010(\u001a\u00020\nJ\u0006\u0010)\u001a\u00020\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010/\u001a\u00020\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJl\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00103J\t\u00104\u001a\u00020\u0003HÖ\u0001J\u0013\u00105\u001a\u00020\n2\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020\u0003HÖ\u0001J\t\u00109\u001a\u00020\u0005HÖ\u0001J\u0019\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0011R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011¨\u0006?"}, m104d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "Landroid/os/Parcelable;", "upUid", "", "nickName", "", "avatarUrl", "relation", "attestType", "createFlag", "", "gender", "vipType", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Integer;)V", "getAttestType", "()Ljava/lang/Integer;", "setAttestType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "getCreateFlag", "()Z", "setCreateFlag", "(Z)V", "getGender", "setGender", "getNickName", "setNickName", "getRelation", "setRelation", "getUpUid", "setUpUid", "getVipType", "setVipType", "checkFellow", "checkSelf", "id", "checkShowFellow", "checkVip", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Integer;)Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "describeContents", "equals", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes10.dex */
public final class UserInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private Integer attestType;
    @Nullable
    private String avatarUrl;
    private boolean createFlag;
    @Nullable
    private String gender;
    @Nullable
    private String nickName;
    @Nullable
    private Integer relation;
    @Nullable
    private Integer upUid;
    @Nullable
    private Integer vipType;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new UserInfo(in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readString(), in.readString(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt() != 0, in.readString(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new UserInfo[i];
        }
    }

    @Nullable
    public final Integer component1() {
        return this.upUid;
    }

    @Nullable
    public final String component2() {
        return this.nickName;
    }

    @Nullable
    public final String component3() {
        return this.avatarUrl;
    }

    @Nullable
    public final Integer component4() {
        return this.relation;
    }

    @Nullable
    public final Integer component5() {
        return this.attestType;
    }

    public final boolean component6() {
        return this.createFlag;
    }

    @Nullable
    public final String component7() {
        return this.gender;
    }

    @Nullable
    public final Integer component8() {
        return this.vipType;
    }

    @NotNull
    public final UserInfo copy(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Integer num2, @Nullable Integer num3, boolean z, @Nullable String str3, @Nullable Integer num4) {
        return new UserInfo(num, str, str2, num2, num3, z, str3, num4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) obj;
        return Intrinsics.areEqual(this.upUid, userInfo.upUid) && Intrinsics.areEqual(this.nickName, userInfo.nickName) && Intrinsics.areEqual(this.avatarUrl, userInfo.avatarUrl) && Intrinsics.areEqual(this.relation, userInfo.relation) && Intrinsics.areEqual(this.attestType, userInfo.attestType) && this.createFlag == userInfo.createFlag && Intrinsics.areEqual(this.gender, userInfo.gender) && Intrinsics.areEqual(this.vipType, userInfo.vipType);
    }

    public int hashCode() {
        Integer num = this.upUid;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.nickName;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.avatarUrl;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num2 = this.relation;
        int hashCode4 = (hashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.attestType;
        int hashCode5 = (hashCode4 + (num3 != null ? num3.hashCode() : 0)) * 31;
        boolean z = this.createFlag;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = (hashCode5 + i2) * 31;
        String str3 = this.gender;
        int hashCode6 = (i4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num4 = this.vipType;
        if (num4 != null) {
            i = num4.hashCode();
        }
        return hashCode6 + i;
    }

    @NotNull
    public String toString() {
        return "UserInfo(upUid=" + this.upUid + ", nickName=" + this.nickName + ", avatarUrl=" + this.avatarUrl + ", relation=" + this.relation + ", attestType=" + this.attestType + ", createFlag=" + this.createFlag + ", gender=" + this.gender + ", vipType=" + this.vipType + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Integer num = this.upUid;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.nickName);
        parcel.writeString(this.avatarUrl);
        Integer num2 = this.relation;
        if (num2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        } else {
            parcel.writeInt(0);
        }
        Integer num3 = this.attestType;
        if (num3 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.createFlag ? 1 : 0);
        parcel.writeString(this.gender);
        Integer num4 = this.vipType;
        if (num4 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
            return;
        }
        parcel.writeInt(0);
    }

    public UserInfo(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Integer num2, @Nullable Integer num3, boolean z, @Nullable String str3, @Nullable Integer num4) {
        this.upUid = num;
        this.nickName = str;
        this.avatarUrl = str2;
        this.relation = num2;
        this.attestType = num3;
        this.createFlag = z;
        this.gender = str3;
        this.vipType = num4;
    }

    @Nullable
    public final Integer getUpUid() {
        return this.upUid;
    }

    public final void setUpUid(@Nullable Integer num) {
        this.upUid = num;
    }

    @Nullable
    public final String getNickName() {
        return this.nickName;
    }

    public final void setNickName(@Nullable String str) {
        this.nickName = str;
    }

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final void setAvatarUrl(@Nullable String str) {
        this.avatarUrl = str;
    }

    @Nullable
    public final Integer getRelation() {
        return this.relation;
    }

    public final void setRelation(@Nullable Integer num) {
        this.relation = num;
    }

    @Nullable
    public final Integer getAttestType() {
        return this.attestType;
    }

    public final void setAttestType(@Nullable Integer num) {
        this.attestType = num;
    }

    public final boolean getCreateFlag() {
        return this.createFlag;
    }

    public final void setCreateFlag(boolean z) {
        this.createFlag = z;
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    public final void setGender(@Nullable String str) {
        this.gender = str;
    }

    public /* synthetic */ UserInfo(Integer num, String str, String str2, Integer num2, Integer num3, boolean z, String str3, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3, z, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : num4);
    }

    @Nullable
    public final Integer getVipType() {
        return this.vipType;
    }

    public final void setVipType(@Nullable Integer num) {
        this.vipType = num;
    }

    public final int checkVip() {
        Integer num = this.vipType;
        if ((num != null && num.intValue() == 1) || ((num != null && num.intValue() == 2) || ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 6)))) {
            return 1;
        }
        if ((num != null && num.intValue() == 7) || (num != null && num.intValue() == 8)) {
            return 2;
        }
        if (num != null && num.intValue() == 9) {
            return 3;
        }
        return (num != null && num.intValue() == 10) ? 3 : 0;
    }

    public final boolean checkFellow() {
        Integer num = this.relation;
        if (num != null && num.intValue() == -1) {
            return true;
        }
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return num != null && num.intValue() == 3;
    }

    public final boolean checkShowFellow() {
        Integer num = this.relation;
        return (num == null || num.intValue() != -1) && (num == null || num.intValue() != 1) && (num == null || num.intValue() != 3);
    }

    public final boolean checkSelf(int i) {
        Integer num = this.upUid;
        return num == null || num.intValue() != i;
    }
}
