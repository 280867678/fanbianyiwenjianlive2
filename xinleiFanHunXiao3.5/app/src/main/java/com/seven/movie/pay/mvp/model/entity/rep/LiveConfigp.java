package com.seven.movie.pay.mvp.model.entity.rep;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class LiveConfigp implements Parcelable {
    public static final Parcelable.Creator<LiveConfigp> CREATOR = new Parcelable.Creator<LiveConfigp>() { // from class: com.seven.movie.pay.mvp.model.entity.rep.LiveConfigp.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveConfigp createFromParcel(Parcel parcel) {
            return new LiveConfigp(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveConfigp[] newArray(int i) {
            return new LiveConfigp[i];
        }
    };
    private int isSwitch;
    private int perCardinalNumber;
    private int perFrequency;
    private int perMaxAmount;
    private int perMinAmount;
    private Float perTaxRate;
    private int perTotalAmount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isSwitch() {
        return this.isSwitch == 1;
    }

    public int getIsSwitch() {
        return this.isSwitch;
    }

    public void setIsSwitch(int i) {
        this.isSwitch = i;
    }

    public int getPerCardinalNumber() {
        return this.perCardinalNumber;
    }

    public void setPerCardinalNumber(int i) {
        this.perCardinalNumber = i;
    }

    public int getPerFrequency() {
        return this.perFrequency;
    }

    public void setPerFrequency(int i) {
        this.perFrequency = i;
    }

    public int getPerMaxAmount() {
        return this.perMaxAmount;
    }

    public void setPerMaxAmount(int i) {
        this.perMaxAmount = i;
    }

    public int getPerMinAmount() {
        return this.perMinAmount;
    }

    public int getPerMinAmountDollar() {
        return this.perMinAmount / 100;
    }

    public int getPerMaxAmountDollar() {
        return this.perMaxAmount / 100;
    }

    public int getPerCardinalNumberDollar() {
        return this.perCardinalNumber / 100;
    }

    public void setPerMinAmount(int i) {
        this.perMinAmount = i;
    }

    public int getPerTaxRate() {
        return Math.round(this.perTaxRate.floatValue());
    }

    public float getFPerTaxRate() {
        return this.perTaxRate.floatValue();
    }

    public void setPerTaxRate(Float f) {
        this.perTaxRate = f;
    }

    public int getPerTotalAmount() {
        return this.perTotalAmount;
    }

    public int getPerTotalAmountDollar() {
        return this.perTotalAmount / 100;
    }

    public void setPerTotalAmount(int i) {
        this.perTotalAmount = i;
    }

    public boolean isMinAndMaxBetween(int i) {
        return this.perMaxAmount - i >= 0 && i - this.perMinAmount >= 0;
    }

    public boolean isBaseTimesMoney(int i) {
        int i2 = this.perCardinalNumber;
        return (i2 == 0 || i % i2 == 0) ? false : true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.isSwitch);
        parcel.writeInt(this.perCardinalNumber);
        parcel.writeInt(this.perFrequency);
        parcel.writeInt(this.perMaxAmount);
        parcel.writeInt(this.perMinAmount);
        parcel.writeFloat(this.perTaxRate.floatValue());
        parcel.writeInt(this.perTotalAmount);
    }

    public LiveConfigp() {
    }

    protected LiveConfigp(Parcel parcel) {
        this.isSwitch = parcel.readInt();
        this.perCardinalNumber = parcel.readInt();
        this.perFrequency = parcel.readInt();
        this.perMaxAmount = parcel.readInt();
        this.perMinAmount = parcel.readInt();
        this.perTaxRate = Float.valueOf(parcel.readFloat());
        this.perTotalAmount = parcel.readInt();
    }
}
