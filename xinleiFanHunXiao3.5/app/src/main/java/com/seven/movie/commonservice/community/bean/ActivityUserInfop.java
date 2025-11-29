package com.seven.movie.commonservice.community.bean;

import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/commonservice/community/bean/ActivityUserInfop;", "", "bettingAmount", "", "peopleNum", "(II)V", "getBettingAmount", "()I", "setBettingAmount", "(I)V", "getPeopleNum", "setPeopleNum", "component1", "component2", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class ActivityUserInfop {
    private int bettingAmount;
    private int peopleNum;

    public static /* synthetic */ ActivityUserInfop copy$default(ActivityUserInfop activityUserInfop, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = activityUserInfop.bettingAmount;
        }
        if ((i3 & 2) != 0) {
            i2 = activityUserInfop.peopleNum;
        }
        return activityUserInfop.copy(i, i2);
    }

    public final int component1() {
        return this.bettingAmount;
    }

    public final int component2() {
        return this.peopleNum;
    }

    @NotNull
    public final ActivityUserInfop copy(int i, int i2) {
        return new ActivityUserInfop(i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityUserInfop)) {
            return false;
        }
        ActivityUserInfop activityUserInfop = (ActivityUserInfop) obj;
        return this.bettingAmount == activityUserInfop.bettingAmount && this.peopleNum == activityUserInfop.peopleNum;
    }

    public int hashCode() {
        return (this.bettingAmount * 31) + this.peopleNum;
    }

    @NotNull
    public String toString() {
        return "ActivityUserInfop(bettingAmount=" + this.bettingAmount + ", peopleNum=" + this.peopleNum + ")";
    }

    public ActivityUserInfop(int i, int i2) {
        this.bettingAmount = i;
        this.peopleNum = i2;
    }

    public final int getBettingAmount() {
        return this.bettingAmount;
    }

    public final void setBettingAmount(int i) {
        this.bettingAmount = i;
    }

    public final int getPeopleNum() {
        return this.peopleNum;
    }

    public final void setPeopleNum(int i) {
        this.peopleNum = i;
    }
}
