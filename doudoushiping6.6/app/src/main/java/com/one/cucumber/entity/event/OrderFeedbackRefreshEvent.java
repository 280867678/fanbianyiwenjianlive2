package com.one.cucumber.entity.event;

import com.one.cucumber.entity.OrderFeedbackBean;

/* loaded from: classes4.dex */
public class OrderFeedbackRefreshEvent {
    public OrderFeedbackBean orderFeedbackBean;

    public OrderFeedbackRefreshEvent(OrderFeedbackBean orderFeedbackBean) {
        this.orderFeedbackBean = orderFeedbackBean;
    }
}
