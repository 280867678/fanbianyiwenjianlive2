package com.hex.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class PayMake {
    @SerializedName("buycode")
    public String buycode;
    @SerializedName("chargeno")
    public String chargeno;
    @SerializedName("expired")
    public String expired;
    @SerializedName("payid")
    public int payid;
    @SerializedName("payurl")
    public String payurl;
    @SerializedName("payway")
    public int payway;
    @SerializedName("usesdk")
    public boolean usesdk = false;

    public String toString() {
        return "PayMake{payway=" + this.payway + ", chargeno='" + this.chargeno + "', payid=" + this.payid + ", buycode='" + this.buycode + "', expired='" + this.expired + "', payurl='" + this.payurl + "', usesdk=" + this.usesdk + '}';
    }
}
