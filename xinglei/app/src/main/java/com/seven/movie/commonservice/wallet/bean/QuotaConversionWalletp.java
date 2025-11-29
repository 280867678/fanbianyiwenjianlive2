package com.seven.movie.commonservice.wallet.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.utils.MoneyUtils;

/* loaded from: classes10.dex */
public class QuotaConversionWalletp implements Parcelable {
    public static final Parcelable.Creator<QuotaConversionWalletp> CREATOR = new Parcelable.Creator<QuotaConversionWalletp>() { // from class: com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QuotaConversionWalletp createFromParcel(Parcel parcel) {
            return new QuotaConversionWalletp(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Long getUpgradeEndTime() {
        Long l = this.upgradeEndTime;
        if (l == null) {
            return 0L;
        }
        return l;
    }

    public void setUpgradeEndTime(Long l) {
        this.upgradeEndTime = l;
    }

    public Long getUpgradeStartTime() {
        Long l = this.upgradeStartTime;
        if (l == null) {
            return 0L;
        }
        return l;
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
        return num != null && num.intValue() == 1;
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

    public QuotaConversionWalletp() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.autoTransfer);
        parcel.writeLong(this.balance);
        parcel.writeString(this.iconUrl);
        parcel.writeInt(this.platformId);
        parcel.writeString(this.platformName);
        parcel.writeByte(this.refreshError ? (byte) 1 : (byte) 0);
    }

    protected QuotaConversionWalletp(Parcel parcel) {
        this.autoTransfer = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.balance = parcel.readLong();
        this.iconUrl = parcel.readString();
        this.platformId = parcel.readInt();
        this.platformName = parcel.readString();
        this.refreshError = parcel.readByte() != 0;
    }
}
