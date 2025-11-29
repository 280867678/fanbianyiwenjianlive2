package com.seven.movie.commonservice.pay.bean.rep;

import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.StringUtils;
import java.util.List;

/* loaded from: classes10.dex */
public class VIPInfop implements Parcelable {
    public static final Parcelable.Creator<VIPInfop> CREATOR = new Parcelable.Creator<VIPInfop>() { // from class: com.seven.movie.commonservice.pay.bean.rep.VIPInfop.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VIPInfop createFromParcel(Parcel parcel) {
            return new VIPInfop(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VIPInfop[] newArray(int i) {
            return new VIPInfop[i];
        }
    };
    public static final int SSVIP = 3;
    public static final int SSVIP_ID = 410;
    public static final int SSVIP_VIP_ID = 420;
    public static final int SVIP = 2;
    public static final int SVIP_HALF_YEAR_ID = 810;
    public static final int SVIP_YEAR_ID = 820;
    public static final int VIP = 1;
    public static final int VIP_HALF_YEAR = 5;
    public static final int VIP_HALF_YEAR_ID = 700;
    public static final int VIP_MONETH_ID = 600;
    public static final int VIP_MONTH = 7;
    public static final int VIP_THREE_MONETH_ID = 650;
    public static final int VIP_THREE_MONTH = 6;
    public static final int VIP_YEAR = 4;
    public static final int VIP_YEAR_ID = 800;
    private int buyPrice;
    private int countdownTime;
    private String defaultDepositWay;
    private String functionDTOListStr;
    private List<FunctionLevelData> functionLevelList;
    private int giveAwayQuantity;
    private int giveAwayType;
    private boolean hasFirstPay;

    /* renamed from: id */
    private int f1956id;
    private boolean isSelect;
    private int level;
    private String name;
    private String payType;
    private int rate;
    private int salePrice;
    private String subtitle;
    private int type;
    private int vipGiveAwayDays;
    private String vipRemark;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<FunctionLevelData> getFunctionLevelList() {
        return this.functionLevelList;
    }

    public void setFunctionLevelList(List<FunctionLevelData> list) {
        this.functionLevelList = list;
    }

    public int getRate() {
        return this.rate;
    }

    public void setRate(int i) {
        this.rate = i;
    }

    public int getCountdownTime() {
        return this.countdownTime;
    }

    public void setCountdownTime(int i) {
        this.countdownTime = i;
    }

    public String getVipRemark() {
        return this.vipRemark;
    }

    public void setVipRemark(String str) {
        this.vipRemark = str;
    }

    public int getVipGiveAwayDays() {
        return this.vipGiveAwayDays;
    }

    public void setVipGiveAwayDays(int i) {
        this.vipGiveAwayDays = i;
    }

    public boolean isHasFirstPay() {
        return this.hasFirstPay;
    }

    public void setHasFirstPay(boolean z) {
        this.hasFirstPay = z;
    }

    public int getGiveAwayType() {
        return this.giveAwayType;
    }

    public void setGiveAwayType(int i) {
        this.giveAwayType = i;
    }

    public int getGiveAwayQuantity() {
        return this.giveAwayQuantity;
    }

    public void setGiveAwayQuantity(int i) {
        this.giveAwayQuantity = i;
    }

    public boolean isMoney() {
        return this.giveAwayType == 2;
    }

    public int getSalePrice() {
        return this.salePrice;
    }

    public void setSalePrice(int i) {
        this.salePrice = i;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public int getBuyPrice() {
        return this.buyPrice;
    }

    public void setBuyPrice(int i) {
        this.buyPrice = i;
    }

    public String getFunctionDTOListStr() {
        return this.functionDTOListStr;
    }

    public void setFunctionDTOListStr(String str) {
        this.functionDTOListStr = str;
    }

    public int getId() {
        return this.f1956id;
    }

    public void setId(int i) {
        this.f1956id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getPayType() {
        return this.payType;
    }

    public void setPayType(String str) {
        this.payType = str;
    }

    public String getDefaultDepositWay() {
        return this.defaultDepositWay;
    }

    public void setDefaultDepositWay(String str) {
        this.defaultDepositWay = str;
    }

    public boolean isSvip() {
        int i = this.level;
        return i == 810 || i == 820;
    }

    public boolean isSSvip() {
        int i = this.level;
        return i == 410 || i == 420;
    }

    public boolean isVipAndHalfYearSvip() {
        int i = this.level;
        return (i == 410 || i == 420) ? false : true;
    }

    public int getVipStatus() {
        int i = this.level;
        if (i == 410 || i == 420) {
            return 3;
        }
        if (i == 650) {
            return 6;
        }
        if (i == 700) {
            return 5;
        }
        if (i != 800) {
            return (i == 810 || i == 820) ? 2 : 7;
        }
        return 4;
    }

    public int getDiscount() {
        List<FunctionLevelData> list = this.functionLevelList;
        if (!(list == null || list.size() == 0)) {
            for (int i = 0; i < this.functionLevelList.size(); i++) {
                if (StringUtils.emptyString(this.functionLevelList.get(i).getFunctionName()).equals("付费视频折扣")) {
                    return this.functionLevelList.get(i).getDayNum() / 10;
                }
            }
        }
        return 10;
    }

    public VIPInfop() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.buyPrice);
        parcel.writeString(this.functionDTOListStr);
        parcel.writeInt(this.f1956id);
        parcel.writeString(this.name);
        parcel.writeInt(this.level);
        parcel.writeString(this.payType);
        parcel.writeString(this.defaultDepositWay);
        parcel.writeInt(this.type);
    }

    protected VIPInfop(Parcel parcel) {
        this.buyPrice = parcel.readInt();
        this.functionDTOListStr = parcel.readString();
        this.f1956id = parcel.readInt();
        this.name = parcel.readString();
        this.level = parcel.readInt();
        this.payType = parcel.readString();
        this.defaultDepositWay = parcel.readString();
        this.type = parcel.readInt();
    }
}
