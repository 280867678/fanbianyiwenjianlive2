package com.seven.movie.commonservice.wallet.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.seven.movie.commonservice.utils.MoneyUtils;

public class QuotaConversionWalletp implements Parcelable {
    public static final Creator<QuotaConversionWalletp> CREATOR = new Creator<QuotaConversionWalletp>() {
        public QuotaConversionWalletp createFromParcel(Parcel parcel) {
            return new QuotaConversionWalletp(parcel);
        }

        public QuotaConversionWalletp[] newArray(int i) {
            return new QuotaConversionWalletp[i];
        }
    };
    public static final double ERROR_VALUE = -2.0d;
    public static final int OPEN = 1;
    public static final int SHUTDOWN = 0;
    private Integer autoTransfer;
    private long balance;
    private String iconUrl;
    private int platformId;
    private String platformName;
    private boolean refreshError;
    private Long upgradeEndTime;
    private Long upgradeStartTime;

    public int describeContents() {
        return 0;
    }

    public Long getUpgradeEndTime() {
        Long l = this.upgradeEndTime;
        return l == null ? Long.valueOf(0) : l;
    }

    public void setUpgradeEndTime(Long l) {
        this.upgradeEndTime = l;
    }

    public Long getUpgradeStartTime() {
        Long l = this.upgradeStartTime;
        return l == null ? Long.valueOf(0) : l;
    }

    public void setUpgradeStartTime(Long l) {
        this.upgradeStartTime = l;
    }

    public boolean isRefreshError() {
        return this.refreshError;
    }

    public void setRefreshError(boolean z) {
        this.refreshError = z;
    }

    public int getAutoTransfer() {
        return this.autoTransfer.intValue();
    }

    public boolean isAutoTransfer() {
        Integer num = this.autoTransfer;
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public void setAutoTransfer(int i) {
        this.autoTransfer = Integer.valueOf(i);
    }

    public long getBalance() {
        return this.balance;
    }

    public String getHandleBalance() {
        return MoneyUtils.getRealMoneyCent(this.balance);
    }

    public void setBalance(long j) {
        this.balance = j;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public int getPlatformId() {
        return this.platformId;
    }

    public void setPlatformId(int i) {
        this.platformId = i;
    }

    public String getPlatformName() {
        return this.platformName;
    }

    public void setPlatformName(String str) {
        this.platformName = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.autoTransfer);
        parcel.writeLong(this.balance);
        parcel.writeString(this.iconUrl);
        parcel.writeInt(this.platformId);
        parcel.writeString(this.platformName);
        parcel.writeByte(this.refreshError);
    }

    protected QuotaConversionWalletp(Parcel parcel) {
        this.autoTransfer = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.balance = parcel.readLong();
        this.iconUrl = parcel.readString();
        this.platformId = parcel.readInt();
        this.platformName = parcel.readString();
        this.refreshError = parcel.readByte() != null ? true : null;
    }
}
