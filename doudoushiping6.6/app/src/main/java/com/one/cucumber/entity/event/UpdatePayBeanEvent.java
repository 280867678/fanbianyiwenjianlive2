package com.one.cucumber.entity.event;

import com.one.cucumber.entity.main.PayBean;

/* loaded from: classes4.dex */
public class UpdatePayBeanEvent {
    public PayBean payBean;

    public UpdatePayBeanEvent(PayBean payBean) {
        this.payBean = payBean;
    }

    public UpdatePayBeanEvent() {
    }
}
