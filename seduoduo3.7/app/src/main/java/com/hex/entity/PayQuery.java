package com.hex.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class PayQuery {
    @SerializedName("expired")
    public String expired;
    @SerializedName("state")
    public int state;

    /* loaded from: classes2.dex */
    public enum paystate {
        pay_state_no,
        pay_state_inprocess,
        pay_state_canceled,
        pay_state_failed,
        pay_state_timeout,
        pay_state_finished
    }
}
