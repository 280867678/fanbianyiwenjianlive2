package com.seven.movie.pay.mvp.model.entity.proxy;

import java.util.List;

/* loaded from: classes2.dex */
public class OrderInfoResponse extends ProxyRechargeBase {
    private List<RechargeRecordp> data;

    public List<RechargeRecordp> getData() {
        return this.data;
    }

    public void setData(List<RechargeRecordp> list) {
        this.data = list;
    }
}
