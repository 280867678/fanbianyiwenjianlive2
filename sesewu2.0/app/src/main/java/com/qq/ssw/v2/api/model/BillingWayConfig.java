package com.qq.ssw.v2.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: PayConfig.kt */
/* renamed from: com.qq.ssw.v2.api.model.BillingWayConfig */
/* loaded from: classes.dex */
public final class BillingWayConfig implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final int minPrice;
    private int payPlatformType;
    private int payWay;
    private final int thirdPayId;

    /* compiled from: PayConfig.kt */
    /* renamed from: com.qq.ssw.v2.api.model.BillingWayConfig$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<BillingWayConfig> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BillingWayConfig createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new BillingWayConfig(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BillingWayConfig[] newArray(int i) {
            return new BillingWayConfig[i];
        }
    }

    public BillingWayConfig(int i, int i2, int i3, int i4) {
        this.minPrice = i;
        this.thirdPayId = i2;
        this.payWay = i3;
        this.payPlatformType = i4;
    }

    public static /* synthetic */ BillingWayConfig copy$default(BillingWayConfig billingWayConfig, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = billingWayConfig.minPrice;
        }
        if ((i5 & 2) != 0) {
            i2 = billingWayConfig.thirdPayId;
        }
        if ((i5 & 4) != 0) {
            i3 = billingWayConfig.payWay;
        }
        if ((i5 & 8) != 0) {
            i4 = billingWayConfig.payPlatformType;
        }
        return billingWayConfig.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.minPrice;
    }

    public final int component2() {
        return this.thirdPayId;
    }

    public final int component3() {
        return this.payWay;
    }

    public final int component4() {
        return this.payPlatformType;
    }

    public final BillingWayConfig copy(int i, int i2, int i3, int i4) {
        return new BillingWayConfig(i, i2, i3, i4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BillingWayConfig)) {
            return false;
        }
        BillingWayConfig billingWayConfig = (BillingWayConfig) obj;
        return this.minPrice == billingWayConfig.minPrice && this.thirdPayId == billingWayConfig.thirdPayId && this.payWay == billingWayConfig.payWay && this.payPlatformType == billingWayConfig.payPlatformType;
    }

    public final int getMinPrice() {
        return this.minPrice;
    }

    public final int getPayPlatformType() {
        return this.payPlatformType;
    }

    public final int getPayWay() {
        return this.payWay;
    }

    public final int getThirdPayId() {
        return this.thirdPayId;
    }

    public int hashCode() {
        return Integer.hashCode(this.payPlatformType) + outline.m3637b(this.payWay, outline.m3637b(this.thirdPayId, Integer.hashCode(this.minPrice) * 31, 31), 31);
    }

    public final void setPayPlatformType(int i) {
        this.payPlatformType = i;
    }

    public final void setPayWay(int i) {
        this.payWay = i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BillingWayConfig(minPrice=");
        T.append(this.minPrice);
        T.append(", thirdPayId=");
        T.append(this.thirdPayId);
        T.append(", payWay=");
        T.append(this.payWay);
        T.append(", payPlatformType=");
        return outline.m3658H(T, this.payPlatformType, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.minPrice);
        parcel.writeInt(this.thirdPayId);
        parcel.writeInt(this.payWay);
        parcel.writeInt(this.payPlatformType);
    }

    public /* synthetic */ BillingWayConfig(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker fVar) {
        this(i, i2, (i5 & 4) != 0 ? -1 : i3, (i5 & 8) != 0 ? PayConfigKt.getPAY_WAY_CODE() : i4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BillingWayConfig(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        C5964j.m2153e(parcel, "parcel");
    }
}
