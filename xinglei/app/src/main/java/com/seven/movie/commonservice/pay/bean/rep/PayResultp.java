package com.seven.movie.commonservice.pay.bean.rep;

import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.StringUtils;

/* loaded from: classes10.dex */
public class PayResultp implements Parcelable {
    public static final Parcelable.Creator<PayResultp> CREATOR = new Parcelable.Creator<PayResultp>() { // from class: com.seven.movie.commonservice.pay.bean.rep.PayResultp.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PayResultp createFromParcel(Parcel parcel) {
            return new PayResultp(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PayResultp[] newArray(int i) {
            return new PayResultp[i];
        }
    };
    public static final String HTML = "html";
    private String businessOrderId;
    private String payMethod;
    private String payType;
    private String payUrl;
    private int price;
    private String sdkOrderInfo;
    private String sdkType;
    private int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getPayMethod() {
        return this.payMethod;
    }

    public void setPayMethod(String str) {
        this.payMethod = str;
    }

    public String getSdkOrderInfo() {
        return this.sdkOrderInfo;
    }

    public void setSdkOrderInfo(String str) {
        this.sdkOrderInfo = str;
    }

    public String getSdkType() {
        return this.sdkType;
    }

    public void setSdkType(String str) {
        this.sdkType = str;
    }

    public String getPayType() {
        return this.payType;
    }

    public void setPayType(String str) {
        this.payType = str;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getBusinessOrderId() {
        return this.businessOrderId;
    }

    public void setBusinessOrderId(String str) {
        this.businessOrderId = str;
    }

    public String getPayUrl() {
        return StringUtils.emptyString(this.payUrl);
    }

    public void setPayUrl(String str) {
        this.payUrl = str;
    }

    public PayResultp() {
    }

    public boolean isHtml() {
        return !StringUtils.isEmpty(this.payMethod) && this.payMethod.equals(HTML);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.businessOrderId);
        parcel.writeString(this.payUrl);
        parcel.writeInt(this.type);
        parcel.writeInt(this.price);
        parcel.writeString(this.payType);
        parcel.writeString(this.sdkOrderInfo);
        parcel.writeString(this.sdkType);
    }

    protected PayResultp(Parcel parcel) {
        this.businessOrderId = parcel.readString();
        this.payUrl = parcel.readString();
        this.type = parcel.readInt();
        this.price = parcel.readInt();
        this.payType = parcel.readString();
        this.sdkOrderInfo = parcel.readString();
        this.sdkType = parcel.readString();
    }
}
