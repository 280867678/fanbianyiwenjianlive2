package com.seven.movie.commonservice.pay.bean.rep;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class BindBankAlipayInfop implements Parcelable {
    public static final Parcelable.Creator<BindBankAlipayInfop> CREATOR = new Parcelable.Creator<BindBankAlipayInfop>() { // from class: com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BindBankAlipayInfop createFromParcel(Parcel parcel) {
            return new BindBankAlipayInfop(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BindBankAlipayInfop[] newArray(int i) {
            return new BindBankAlipayInfop[i];
        }
    };
    private String alipayAccount;
    private String alipayName;
    private String bankAccount;
    private String bankCity;
    private String bankCode;
    private String bankName;
    private String bankOpen;
    private String bankProvince;
    private String bankTel;
    private String bankUserName;
    private String erc20;
    private String usdtHelp;
    private float usdtRate;
    private int userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getUsdtRate() {
        return this.usdtRate;
    }

    public void setUsdtRate(float f) {
        this.usdtRate = f;
    }

    public String getUsdtHelp() {
        return this.usdtHelp;
    }

    public void setUsdtHelp(String str) {
        this.usdtHelp = str;
    }

    public static List<String> getUsdtListData() {
        String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.USDT_CREATE_HELP);
        if (TextUtils.isEmpty(commonCache)) {
            return new ArrayList();
        }
        String[] split = commonCache.split(CommonUtils.COMMA_STR);
        ArrayList arrayList = new ArrayList();
        for (String str : split) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public static boolean isShowWalletTips() {
        return !TextUtils.isEmpty(SessionManager.getDefault().getCommonCache(ApiConstant.USDT_CREATE_HELP));
    }

    public String getErc20() {
        return this.erc20;
    }

    public void setErc20(String str) {
        this.erc20 = str;
    }

    public String getAlipayAccount() {
        return StringUtils.emptyString(this.alipayAccount);
    }

    public void setAlipayAccount(String str) {
        this.alipayAccount = str;
    }

    public String getAlipayName() {
        return StringUtils.emptyString(this.alipayName);
    }

    public void setAlipayName(String str) {
        this.alipayName = str;
    }

    public String getBankAccount() {
        return StringUtils.emptyString(this.bankAccount);
    }

    public void setBankAccount(String str) {
        this.bankAccount = str;
    }

    public String getBankCity() {
        return this.bankCity;
    }

    public void setBankCity(String str) {
        this.bankCity = str;
    }

    public String getBankCode() {
        return this.bankCode;
    }

    public void setBankCode(String str) {
        this.bankCode = str;
    }

    public String getBankName() {
        return StringUtils.emptyString(this.bankName);
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public String getBankOpen() {
        return this.bankOpen;
    }

    public void setBankOpen(String str) {
        this.bankOpen = str;
    }

    public String getBankProvince() {
        return this.bankProvince;
    }

    public void setBankProvince(String str) {
        this.bankProvince = str;
    }

    public String getBankTel() {
        return this.bankTel;
    }

    public void setBankTel(String str) {
        this.bankTel = str;
    }

    public String getBankUserName() {
        return this.bankUserName;
    }

    public void setBankUserName(String str) {
        this.bankUserName = str;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int i) {
        this.userId = i;
    }

    public BindBankAlipayInfop() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.alipayAccount);
        parcel.writeString(this.alipayName);
        parcel.writeString(this.bankAccount);
        parcel.writeString(this.bankCity);
        parcel.writeString(this.bankCode);
        parcel.writeString(this.bankName);
        parcel.writeString(this.bankOpen);
        parcel.writeString(this.bankProvince);
        parcel.writeString(this.bankTel);
        parcel.writeString(this.bankUserName);
        parcel.writeInt(this.userId);
        parcel.writeString(this.erc20);
        parcel.writeString(this.usdtHelp);
    }

    public void readFromParcel(Parcel parcel) {
        this.alipayAccount = parcel.readString();
        this.alipayName = parcel.readString();
        this.bankAccount = parcel.readString();
        this.bankCity = parcel.readString();
        this.bankCode = parcel.readString();
        this.bankName = parcel.readString();
        this.bankOpen = parcel.readString();
        this.bankProvince = parcel.readString();
        this.bankTel = parcel.readString();
        this.bankUserName = parcel.readString();
        this.userId = parcel.readInt();
        this.erc20 = parcel.readString();
        this.usdtHelp = parcel.readString();
    }

    protected BindBankAlipayInfop(Parcel parcel) {
        this.alipayAccount = parcel.readString();
        this.alipayName = parcel.readString();
        this.bankAccount = parcel.readString();
        this.bankCity = parcel.readString();
        this.bankCode = parcel.readString();
        this.bankName = parcel.readString();
        this.bankOpen = parcel.readString();
        this.bankProvince = parcel.readString();
        this.bankTel = parcel.readString();
        this.bankUserName = parcel.readString();
        this.userId = parcel.readInt();
        this.erc20 = parcel.readString();
        this.usdtHelp = parcel.readString();
    }
}
