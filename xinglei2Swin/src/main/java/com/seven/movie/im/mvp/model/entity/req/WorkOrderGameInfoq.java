package com.seven.movie.im.mvp.model.entity.req;

import defpackage.C$r8$java8methods$utility$Integer$hashCode$II;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/seven/movie/im/mvp/model/entity/req/WorkOrderGameInfoq;", "", "tradeAmount", "", "createTime", "", "platformName", "(ILjava/lang/String;Ljava/lang/String;)V", "getCreateTime", "()Ljava/lang/String;", "setCreateTime", "(Ljava/lang/String;)V", "getPlatformName", "setPlatformName", "getTradeAmount", "()I", "setTradeAmount", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class WorkOrderGameInfoq {
    @NotNull
    private String createTime;
    @NotNull
    private String platformName;
    private int tradeAmount;

    public static /* synthetic */ WorkOrderGameInfoq copy$default(WorkOrderGameInfoq workOrderGameInfoq, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = workOrderGameInfoq.tradeAmount;
        }
        if ((i2 & 2) != 0) {
            str = workOrderGameInfoq.createTime;
        }
        if ((i2 & 4) != 0) {
            str2 = workOrderGameInfoq.platformName;
        }
        return workOrderGameInfoq.copy(i, str, str2);
    }

    public final int component1() {
        return this.tradeAmount;
    }

    @NotNull
    public final String component2() {
        return this.createTime;
    }

    @NotNull
    public final String component3() {
        return this.platformName;
    }

    @NotNull
    public final WorkOrderGameInfoq copy(int i, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "createTime");
        Intrinsics.checkNotNullParameter(str2, "platformName");
        return new WorkOrderGameInfoq(i, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof WorkOrderGameInfoq) {
                WorkOrderGameInfoq workOrderGameInfoq = (WorkOrderGameInfoq) obj;
                if (this.tradeAmount == workOrderGameInfoq.tradeAmount && Intrinsics.areEqual(this.createTime, workOrderGameInfoq.createTime) && Intrinsics.areEqual(this.platformName, workOrderGameInfoq.platformName)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.tradeAmount) * 31;
        String str = this.createTime;
        int i = 0;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        str = this.platformName;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WorkOrderGameInfoq(tradeAmount=");
        stringBuilder.append(this.tradeAmount);
        stringBuilder.append(", createTime=");
        stringBuilder.append(this.createTime);
        stringBuilder.append(", platformName=");
        stringBuilder.append(this.platformName);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public WorkOrderGameInfoq(int i, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "createTime");
        Intrinsics.checkNotNullParameter(str2, "platformName");
        this.tradeAmount = i;
        this.createTime = str;
        this.platformName = str2;
    }

    public final int getTradeAmount() {
        return this.tradeAmount;
    }

    public final void setTradeAmount(int i) {
        this.tradeAmount = i;
    }

    @NotNull
    public final String getCreateTime() {
        return this.createTime;
    }

    public final void setCreateTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createTime = str;
    }

    @NotNull
    public final String getPlatformName() {
        return this.platformName;
    }

    public final void setPlatformName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.platformName = str;
    }
}
