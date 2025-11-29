package com.seven.movie.commonservice.community.bean;

import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006\u001f"}, m104d2 = {"Lcom/seven/movie/commonservice/community/bean/ActivityMarqueep;", "", "actName", "", "bettingAmount", "", "nickName", "upId", "(Ljava/lang/String;ILjava/lang/String;I)V", "getActName", "()Ljava/lang/String;", "setActName", "(Ljava/lang/String;)V", "getBettingAmount", "()I", "setBettingAmount", "(I)V", "getNickName", "setNickName", "getUpId", "setUpId", "component1", "component2", "component3", "component4", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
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
    public final ActivityMarqueep copy(@NotNull String actName, int i, @NotNull String nickName, int i2) {
        Intrinsics.checkNotNullParameter(actName, "actName");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        return new ActivityMarqueep(actName, i, nickName, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityMarqueep)) {
            return false;
        }
        ActivityMarqueep activityMarqueep = (ActivityMarqueep) obj;
        return Intrinsics.areEqual(this.actName, activityMarqueep.actName) && this.bettingAmount == activityMarqueep.bettingAmount && Intrinsics.areEqual(this.nickName, activityMarqueep.nickName) && this.upId == activityMarqueep.upId;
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
        return "ActivityMarqueep(actName=" + this.actName + ", bettingAmount=" + this.bettingAmount + ", nickName=" + this.nickName + ", upId=" + this.upId + ")";
    }

    public ActivityMarqueep(@NotNull String actName, int i, @NotNull String nickName, int i2) {
        Intrinsics.checkNotNullParameter(actName, "actName");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        this.actName = actName;
        this.bettingAmount = i;
        this.nickName = nickName;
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
