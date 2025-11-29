package com.seven.movie.commonservice.pay.bean.req;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/seven/movie/commonservice/pay/bean/req/PayActivityMoneyq;", "", "activityId", "", "amount", "(II)V", "getActivityId", "()I", "setActivityId", "(I)V", "getAmount", "setAmount", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "CommonService_release"}, k = 1, mv = {1, 4, 0})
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
        if (this != obj) {
            if (obj instanceof PayActivityMoneyq) {
                PayActivityMoneyq payActivityMoneyq = (PayActivityMoneyq) obj;
                if (this.activityId == payActivityMoneyq.activityId && this.amount == payActivityMoneyq.amount) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.activityId * 31) + this.amount;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PayActivityMoneyq(activityId=");
        stringBuilder.append(this.activityId);
        stringBuilder.append(", amount=");
        stringBuilder.append(this.amount);
        stringBuilder.append(")");
        return stringBuilder.toString();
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
