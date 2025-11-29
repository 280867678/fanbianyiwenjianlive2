package com.seven.movie.pay.mvp.model.entity.rep;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class LiveIncomeResponse implements Parcelable {
    public static final Parcelable.Creator<LiveIncomeResponse> CREATOR = new Parcelable.Creator<LiveIncomeResponse>() { // from class: com.seven.movie.pay.mvp.model.entity.rep.LiveIncomeResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveIncomeResponse createFromParcel(Parcel parcel) {
            return new LiveIncomeResponse(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveIncomeResponse[] newArray(int i) {
            return new LiveIncomeResponse[i];
        }
    };
    private int bankSwitch;
    private String customerServiceLink;
    private Double income;
    private int isOpen;
    private int perCardinalNumber;
    private int perFrequency;
    private int perMaxAmount;
    private int perMinAmount;
    private int perTaxRate;
    private int perTotalAmount;
    private int totalIncome;
    private int totalWithdraw;
    private String withdrawAccount;
    private Double withdrawAmount;
    private String withdrawFullname;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getBankSwitch() {
        return this.bankSwitch;
    }

    public void setBankSwitch(int i) {
        this.bankSwitch = i;
    }

    public String getCustomerServiceLink() {
        return this.customerServiceLink;
    }

    public void setCustomerServiceLink(String str) {
        this.customerServiceLink = str;
    }

    public Double getIncome() {
        return Double.valueOf(this.income.doubleValue() / 100.0d);
    }

    public void setIncome(Double d) {
        this.income = d;
    }

    public int getIsOpen() {
        return this.isOpen;
    }

    public boolean isOpen() {
        return this.isOpen == 1;
    }

    public boolean isBank() {
        return this.bankSwitch == 1;
    }

    public void setIsOpen(int i) {
        this.isOpen = i;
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

    public void setPerMinAmount(int i) {
        this.perMinAmount = i;
    }

    public int getPerTaxRate() {
        return this.perTaxRate;
    }

    public void setPerTaxRate(int i) {
        this.perTaxRate = i;
    }

    public int getPerTotalAmount() {
        return this.perTotalAmount;
    }

    public void setPerTotalAmount(int i) {
        this.perTotalAmount = i;
    }

    public int getTotalIncome() {
        return this.totalIncome;
    }

    public void setTotalIncome(int i) {
        this.totalIncome = i;
    }

    public int getTotalWithdraw() {
        return this.totalWithdraw;
    }

    public void setTotalWithdraw(int i) {
        this.totalWithdraw = i;
    }

    public String getWithdrawAccount() {
        return this.withdrawAccount;
    }

    public void setWithdrawAccount(String str) {
        this.withdrawAccount = str;
    }

    public Double getWithdrawAmount() {
        return Double.valueOf(this.withdrawAmount.doubleValue() / 100.0d);
    }

    public void setWithdrawAmount(Double d) {
        this.withdrawAmount = d;
    }

    public String getWithdrawFullname() {
        return this.withdrawFullname;
    }

    public void setWithdrawFullname(String str) {
        this.withdrawFullname = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.customerServiceLink);
        parcel.writeDouble(this.income.doubleValue());
        parcel.writeInt(this.isOpen);
        parcel.writeInt(this.perCardinalNumber);
        parcel.writeInt(this.perFrequency);
        parcel.writeInt(this.perMaxAmount);
        parcel.writeInt(this.perMinAmount);
        parcel.writeInt(this.perTaxRate);
        parcel.writeInt(this.perTotalAmount);
        parcel.writeInt(this.totalIncome);
        parcel.writeInt(this.totalWithdraw);
        parcel.writeString(this.withdrawAccount);
        parcel.writeDouble(this.withdrawAmount.doubleValue());
        parcel.writeString(this.withdrawFullname);
    }

    public LiveIncomeResponse() {
    }

    protected LiveIncomeResponse(Parcel parcel) {
        this.customerServiceLink = parcel.readString();
        this.income = Double.valueOf(parcel.readDouble());
        this.isOpen = parcel.readInt();
        this.perCardinalNumber = parcel.readInt();
        this.perFrequency = parcel.readInt();
        this.perMaxAmount = parcel.readInt();
        this.perMinAmount = parcel.readInt();
        this.perTaxRate = parcel.readInt();
        this.perTotalAmount = parcel.readInt();
        this.totalIncome = parcel.readInt();
        this.totalWithdraw = parcel.readInt();
        this.withdrawAccount = parcel.readString();
        this.withdrawAmount = Double.valueOf(parcel.readDouble());
        this.withdrawFullname = parcel.readString();
    }
}
