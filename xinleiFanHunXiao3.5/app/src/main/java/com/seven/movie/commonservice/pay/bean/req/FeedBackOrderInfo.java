package com.seven.movie.commonservice.pay.bean.req;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\b¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/commonservice/pay/bean/req/FeedBackOrderInfo;", "", "()V", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "orderAmount", "getOrderAmount", "setOrderAmount", "orderId", "getOrderId", "setOrderId", "orderStatus", "getOrderStatus", "setOrderStatus", "orderStatusInt", "", "getOrderStatusInt", "()I", "setOrderStatusInt", "(I)V", "orderTime", "getOrderTime", "setOrderTime", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class FeedBackOrderInfo {
    @Nullable
    private String name;
    @Nullable
    private String orderAmount;
    @Nullable
    private String orderId;
    @Nullable
    private String orderStatus;
    private int orderStatusInt;
    @Nullable
    private String orderTime;

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    @Nullable
    public final String getOrderAmount() {
        return this.orderAmount;
    }

    public final void setOrderAmount(@Nullable String str) {
        this.orderAmount = str;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    public final void setOrderId(@Nullable String str) {
        this.orderId = str;
    }

    @Nullable
    public final String getOrderStatus() {
        return this.orderStatus;
    }

    public final void setOrderStatus(@Nullable String str) {
        this.orderStatus = str;
    }

    @Nullable
    public final String getOrderTime() {
        return this.orderTime;
    }

    public final void setOrderTime(@Nullable String str) {
        this.orderTime = str;
    }

    public final int getOrderStatusInt() {
        return this.orderStatusInt;
    }

    public final void setOrderStatusInt(int i) {
        this.orderStatusInt = i;
    }
}
