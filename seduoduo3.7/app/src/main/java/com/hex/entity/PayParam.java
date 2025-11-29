package com.hex.entity;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class PayParam implements Cloneable {
    @SerializedName("memo")
    public String memo;
    @SerializedName("payid")
    public int payid;
    @SerializedName("price")
    public int price;
    @SerializedName("ratio")
    public int ratio;
    @SerializedName("vipduring")
    public int vipduring;
    @SerializedName("original")
    public int originalPrice = 200;
    public boolean isSelect = false;

    public PayParam getNewInstance() {
        PayParam payParam = new PayParam();
        payParam.payid = this.payid;
        payParam.memo = this.memo;
        payParam.price = this.price;
        payParam.ratio = this.ratio;
        payParam.vipduring = this.vipduring;
        payParam.isSelect = this.isSelect;
        payParam.originalPrice = this.originalPrice;
        return payParam;
    }

    public String toString() {
        return "PayParam{payid=" + this.payid + ", memo='" + this.memo + "', price=" + this.price + ", ratio=" + this.ratio + ", vipduring=" + this.vipduring + ", isSelect=" + this.isSelect + '}';
    }

    @NonNull
    public PayParam clone() throws CloneNotSupportedException {
        return (PayParam) super.clone();
    }
}
