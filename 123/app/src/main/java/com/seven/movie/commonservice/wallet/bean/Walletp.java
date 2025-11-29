package com.seven.movie.commonservice.wallet.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.utils.MoneyUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class Walletp implements Parcelable {
    public static final Parcelable.Creator<Walletp> CREATOR = new Parcelable.Creator<Walletp>() { // from class: com.seven.movie.commonservice.wallet.bean.Walletp.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Walletp createFromParcel(Parcel parcel) {
            return new Walletp(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Walletp[] newArray(int i) {
            return new Walletp[i];
        }
    };
    private double allTotalSettlement;
    private double balance;
    private String coin;
    private String coinType;
    private double currentSettlement;
    private double monthIncome;
    private int monthNumber;
    private String otcName;
    private int promotionNumber;
    private List<Integer> promotionNumbers;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getMonthIncome() {
        return this.monthIncome;
    }

    public String getMonthIncomeString() {
        return MoneyUtils.getRealMoney(this.monthIncome);
    }

    public void setMonthIncome(double d) {
        this.monthIncome = d;
    }

    public int getMonthNumber() {
        return this.monthNumber;
    }

    public void setMonthNumber(int i) {
        this.monthNumber = i;
    }

    public List<Integer> getPromotionNumbers() {
        return this.promotionNumbers;
    }

    public void setPromotionNumbers(List<Integer> list) {
        this.promotionNumbers = list;
    }

    public String getOtcName() {
        return this.otcName;
    }

    public void setOtcName(String str) {
        this.otcName = str;
    }

    public double getCurrentSettlement() {
        return this.currentSettlement;
    }

    public String getCurrentSettlementString() {
        return MoneyUtils.getRealMoney(this.currentSettlement);
    }

    public void setCurrentSettlement(double d) {
        this.currentSettlement = d;
    }

    public String getCoinType() {
        return this.coinType;
    }

    public void setCoinType(String str) {
        this.coinType = str;
    }

    public double getAllTotalSettlement() {
        return this.allTotalSettlement;
    }

    public String getAllTotalSettlementString() {
        return MoneyUtils.getRealMoney(this.allTotalSettlement);
    }

    public void setAllTotalSettlement(double d) {
        this.allTotalSettlement = d;
    }

    public double getBalance() {
        return this.balance;
    }

    public String getBalanceString() {
        return MoneyUtils.getRealMoney(this.balance);
    }

    public void setBalance(double d) {
        this.balance = d;
    }

    public String getCoin() {
        return this.coin;
    }

    public void setCoin(String str) {
        this.coin = str;
    }

    public int getPromotionNumber() {
        return this.promotionNumber;
    }

    public void setPromotionNumber(int i) {
        this.promotionNumber = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.allTotalSettlement);
        parcel.writeDouble(this.balance);
        parcel.writeString(this.coin);
        parcel.writeInt(this.promotionNumber);
        parcel.writeString(this.coinType);
        parcel.writeDouble(this.currentSettlement);
        parcel.writeString(this.otcName);
        parcel.writeDouble(this.monthIncome);
        parcel.writeInt(this.monthNumber);
        parcel.writeList(this.promotionNumbers);
    }

    public Walletp() {
    }

    protected Walletp(Parcel parcel) {
        this.allTotalSettlement = parcel.readDouble();
        this.balance = parcel.readDouble();
        this.coin = parcel.readString();
        this.promotionNumber = parcel.readInt();
        this.coinType = parcel.readString();
        this.currentSettlement = parcel.readDouble();
        this.otcName = parcel.readString();
        this.monthIncome = parcel.readDouble();
        this.monthNumber = parcel.readInt();
        this.promotionNumbers = new ArrayList();
        parcel.readList(this.promotionNumbers, Integer.class.getClassLoader());
    }
}
