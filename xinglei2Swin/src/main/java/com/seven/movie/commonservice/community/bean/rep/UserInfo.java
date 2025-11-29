package com.seven.movie.commonservice.community.bean.rep;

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
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u0006\u0010%\u001a\u00020\nJ\u000e\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u0003J\u0006\u0010(\u001a\u00020\nJ\u0006\u0010)\u001a\u00020\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010/\u001a\u00020\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJl\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00103J\t\u00104\u001a\u00020\u0003HÖ\u0001J\u0013\u00105\u001a\u00020\n2\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020\u0003HÖ\u0001J\t\u00109\u001a\u00020\u0005HÖ\u0001J\u0019\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0011R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011¨\u0006?"}, d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "Landroid/os/Parcelable;", "upUid", "", "nickName", "", "avatarUrl", "relation", "attestType", "createFlag", "", "gender", "vipType", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Integer;)V", "getAttestType", "()Ljava/lang/Integer;", "setAttestType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "getCreateFlag", "()Z", "setCreateFlag", "(Z)V", "getGender", "setGender", "getNickName", "setNickName", "getRelation", "setRelation", "getUpUid", "setUpUid", "getVipType", "setVipType", "checkFellow", "checkSelf", "id", "checkShowFellow", "checkVip", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Integer;)Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class UserInfo implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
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

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new UserInfo(parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0, parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new UserInfo[i];
        }
    }

    public static /* synthetic */ UserInfo copy$default(UserInfo userInfo, Integer num, String str, String str2, Integer num2, Integer num3, boolean z, String str3, Integer num4, int i, Object obj) {
        UserInfo userInfo2 = userInfo;
        int i2 = i;
        return userInfo.copy((i2 & 1) != 0 ? userInfo2.upUid : num, (i2 & 2) != 0 ? userInfo2.nickName : str, (i2 & 4) != 0 ? userInfo2.avatarUrl : str2, (i2 & 8) != 0 ? userInfo2.relation : num2, (i2 & 16) != 0 ? userInfo2.attestType : num3, (i2 & 32) != 0 ? userInfo2.createFlag : z, (i2 & 64) != 0 ? userInfo2.gender : str3, (i2 & 128) != 0 ? userInfo2.vipType : num4);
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

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof UserInfo) {
                UserInfo userInfo = (UserInfo) obj;
                if (Intrinsics.areEqual(this.upUid, userInfo.upUid) && Intrinsics.areEqual(this.nickName, userInfo.nickName) && Intrinsics.areEqual(this.avatarUrl, userInfo.avatarUrl) && Intrinsics.areEqual(this.relation, userInfo.relation) && Intrinsics.areEqual(this.attestType, userInfo.attestType) && this.createFlag == userInfo.createFlag && Intrinsics.areEqual(this.gender, userInfo.gender) && Intrinsics.areEqual(this.vipType, userInfo.vipType)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.upUid;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.nickName;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        str = this.avatarUrl;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        Integer num2 = this.relation;
        hashCode = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        num2 = this.attestType;
        hashCode = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        int i2 = this.createFlag;
        if (i2 != 0) {
            i2 = 1;
        }
        hashCode = (hashCode + i2) * 31;
        str = this.gender;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        num2 = this.vipType;
        if (num2 != null) {
            i = num2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UserInfo(upUid=");
        stringBuilder.append(this.upUid);
        stringBuilder.append(", nickName=");
        stringBuilder.append(this.nickName);
        stringBuilder.append(", avatarUrl=");
        stringBuilder.append(this.avatarUrl);
        stringBuilder.append(", relation=");
        stringBuilder.append(this.relation);
        stringBuilder.append(", attestType=");
        stringBuilder.append(this.attestType);
        stringBuilder.append(", createFlag=");
        stringBuilder.append(this.createFlag);
        stringBuilder.append(", gender=");
        stringBuilder.append(this.gender);
        stringBuilder.append(", vipType=");
        stringBuilder.append(this.vipType);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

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
        num = this.relation;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        num = this.attestType;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.createFlag);
        parcel.writeString(this.gender);
        num = this.vipType;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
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
        int i2 = i;
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? null : num3, z, (i2 & 64) != 0 ? null : str3, (i2 & 128) != 0 ? null : num4);
    }

    @Nullable
    public final Integer getVipType() {
        return this.vipType;
    }

    public final void setVipType(@Nullable Integer num) {
        this.vipType = num;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int checkVip() {
        /*
        r6 = this;
        r0 = r6.vipType;
        r1 = 3;
        r2 = 2;
        r3 = 1;
        if (r0 != 0) goto L_0x0008;
    L_0x0007:
        goto L_0x000f;
    L_0x0008:
        r4 = r0.intValue();
        if (r4 != r3) goto L_0x000f;
    L_0x000e:
        goto L_0x002d;
    L_0x000f:
        if (r0 != 0) goto L_0x0012;
    L_0x0011:
        goto L_0x0019;
    L_0x0012:
        r4 = r0.intValue();
        if (r4 != r2) goto L_0x0019;
    L_0x0018:
        goto L_0x002d;
    L_0x0019:
        if (r0 != 0) goto L_0x001c;
    L_0x001b:
        goto L_0x0023;
    L_0x001c:
        r4 = r0.intValue();
        if (r4 != r1) goto L_0x0023;
    L_0x0022:
        goto L_0x002d;
    L_0x0023:
        if (r0 != 0) goto L_0x0026;
    L_0x0025:
        goto L_0x002f;
    L_0x0026:
        r4 = r0.intValue();
        r5 = 6;
        if (r4 != r5) goto L_0x002f;
    L_0x002d:
        r1 = 1;
        goto L_0x0060;
    L_0x002f:
        if (r0 != 0) goto L_0x0032;
    L_0x0031:
        goto L_0x003a;
    L_0x0032:
        r3 = r0.intValue();
        r4 = 7;
        if (r3 != r4) goto L_0x003a;
    L_0x0039:
        goto L_0x0045;
    L_0x003a:
        if (r0 != 0) goto L_0x003d;
    L_0x003c:
        goto L_0x0047;
    L_0x003d:
        r3 = r0.intValue();
        r4 = 8;
        if (r3 != r4) goto L_0x0047;
    L_0x0045:
        r1 = 2;
        goto L_0x0060;
    L_0x0047:
        if (r0 != 0) goto L_0x004a;
    L_0x0049:
        goto L_0x0053;
    L_0x004a:
        r2 = r0.intValue();
        r3 = 9;
        if (r2 != r3) goto L_0x0053;
    L_0x0052:
        goto L_0x0060;
    L_0x0053:
        if (r0 != 0) goto L_0x0056;
    L_0x0055:
        goto L_0x005f;
    L_0x0056:
        r0 = r0.intValue();
        r2 = 10;
        if (r0 != r2) goto L_0x005f;
    L_0x005e:
        goto L_0x0060;
    L_0x005f:
        r1 = 0;
    L_0x0060:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.community.bean.rep.UserInfo.checkVip():int");
    }

    public final boolean checkFellow() {
        Integer num = this.relation;
        if (num != null) {
            if (num.intValue() == -1) {
                return true;
            }
        }
        if (num != null) {
            if (num.intValue() == 1) {
                return true;
            }
        }
        if (num != null) {
            if (num.intValue() == 3) {
                return true;
            }
        }
        return false;
    }

    public final boolean checkShowFellow() {
        Integer num = this.relation;
        if (num != null) {
            if (num.intValue() == -1) {
                return false;
            }
        }
        if (num != null) {
            if (num.intValue() == 1) {
                return false;
            }
        }
        if (num == null) {
            return true;
        }
        if (num.intValue() != 3) {
            return true;
        }
        return false;
    }

    public final boolean checkSelf(int i) {
        Integer num = this.upUid;
        if (num != null) {
            if (num.intValue() == i) {
                return false;
            }
        }
        return true;
    }
}
