package com.seven.movie.commonservice.community.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/seven/movie/commonservice/community/bean/ActivityMarqueep;", "", "actName", "", "bettingAmount", "", "nickName", "upId", "(Ljava/lang/String;ILjava/lang/String;I)V", "getActName", "()Ljava/lang/String;", "setActName", "(Ljava/lang/String;)V", "getBettingAmount", "()I", "setBettingAmount", "(I)V", "getNickName", "setNickName", "getUpId", "setUpId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class ActivityMarqueep {
    @NotNull
    private String actName;
    private int bettingAmount;
    @NotNull
    private String nickName;
    private int upId;

    public static /* synthetic */ ActivityMarqueep copy$default(ActivityMarqueep activityMarqueep, String str, int i, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = activityMarqueep.actName;
        }
        if ((i3 & 2) != 0) {
            i = activityMarqueep.bettingAmount;
        }
        if ((i3 & 4) != 0) {
            str2 = activityMarqueep.nickName;
        }
        if ((i3 & 8) != 0) {
            i2 = activityMarqueep.upId;
        }
        return activityMarqueep.copy(str, i, str2, i2);
    }

    @NotNull
    public final String component1() {
        return this.actName;
    }

    public final int component2() {
        return this.bettingAmount;
    }

    @NotNull
    public final String component3() {
        return this.nickName;
    }

    public final int component4() {
        return this.upId;
    }

    @NotNull
    public final ActivityMarqueep copy(@NotNull String str, int i, @NotNull String str2, int i2) {
        Intrinsics.checkNotNullParameter(str, "actName");
        Intrinsics.checkNotNullParameter(str2, "nickName");
        return new ActivityMarqueep(str, i, str2, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof ActivityMarqueep) {
                ActivityMarqueep activityMarqueep = (ActivityMarqueep) obj;
                if (Intrinsics.areEqual(this.actName, activityMarqueep.actName) && this.bettingAmount == activityMarqueep.bettingAmount && Intrinsics.areEqual(this.nickName, activityMarqueep.nickName) && this.upId == activityMarqueep.upId) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.actName;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.bettingAmount) * 31;
        String str2 = this.nickName;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((hashCode + i) * 31) + this.upId;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ActivityMarqueep(actName=");
        stringBuilder.append(this.actName);
        stringBuilder.append(", bettingAmount=");
        stringBuilder.append(this.bettingAmount);
        stringBuilder.append(", nickName=");
        stringBuilder.append(this.nickName);
        stringBuilder.append(", upId=");
        stringBuilder.append(this.upId);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public ActivityMarqueep(@NotNull String str, int i, @NotNull String str2, int i2) {
        Intrinsics.checkNotNullParameter(str, "actName");
        Intrinsics.checkNotNullParameter(str2, "nickName");
        this.actName = str;
        this.bettingAmount = i;
        this.nickName = str2;
        this.upId = i2;
    }

    @NotNull
    public final String getActName() {
        return this.actName;
    }

    public final void setActName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actName = str;
    }

    public final int getBettingAmount() {
        return this.bettingAmount;
    }

    public final void setBettingAmount(int i) {
        this.bettingAmount = i;
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    public final void setNickName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickName = str;
    }

    public final int getUpId() {
        return this.upId;
    }

    public final void setUpId(int i) {
        this.upId = i;
    }
}
