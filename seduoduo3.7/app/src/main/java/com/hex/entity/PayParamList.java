package com.hex.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public class PayParamList {
    @SerializedName("enabled3pay")
    public List<Integer> enabled3pay;
    @SerializedName("items")
    public List<PayParam> items;
    @SerializedName("prices")
    public List<PayPlatform> platformMinPrices;
    @SerializedName("states")
    public List<PayParamStates> states;
    @SerializedName("3dwxpay")
    public List<PayPlatform> wxPayPlatforms;
}
