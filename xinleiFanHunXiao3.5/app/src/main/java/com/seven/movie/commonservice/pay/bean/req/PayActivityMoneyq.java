package com.seven.movie.commonservice.pay.bean.req;

import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/commonservice/pay/bean/req/PayActivityMoneyq;", "", "activityId", "", "amount", "(II)V", "getActivityId", "()I", "setActivityId", "(I)V", "getAmount", "setAmount", "component1", "component2", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class PayActivityMoneyq {
    private int activityId;
    private int amount;

    public static /* synthetic */ PayActivityMoneyq copy$default(PayActivityMoneyq payActivityMoneyq, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = payActivityMoneyq.activityId;
        }
        if ((i3 & 2) != 0) {
            i2 = payActivityMoneyq.amount;
        }
        return payActivityMoneyq.copy(i, i2);
    }

    public final int component1() {
        return this.activityId;
    }

    public final int component2() {
        return this.amount;
    }

    @NotNull
    public final PayActivityMoneyq copy(int i, int i2) {
        return new PayActivityMoneyq(i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayActivityMoneyq)) {
            return false;
        }
        PayActivityMoneyq payActivityMoneyq = (PayActivityMoneyq) obj;
        return this.activityId == payActivityMoneyq.activityId && this.amount == payActivityMoneyq.amount;
    }

    public int hashCode() {
        return (this.activityId * 31) + this.amount;
    }

    @NotNull
    public String toString() {
        return "PayActivityMoneyq(activityId=" + this.activityId + ", amount=" + this.amount + ")";
    }

    public PayActivityMoneyq(int i, int i2) {
        this.activityId = i;
        this.amount = i2;
    }

    public final int getActivityId() {
        return this.activityId;
    }

    public final void setActivityId(int i) {
        this.activityId = i;
    }

    public final int getAmount() {
        return this.amount;
    }

    public final void setAmount(int i) {
        this.amount = i;
    }
}
