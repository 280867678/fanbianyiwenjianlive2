package com.seven.movie.commonservice.pay.bean.rep;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.mvp.p097ui.adapter.SelectPayAdapter;

/* loaded from: classes10.dex */
public class Payp {
    private PaymentTypep.DepositHelp depositHelp;
    private Integer giveDaySwitch;
    private boolean isEnable;
    private boolean isQuota;
    private boolean isSelect;
    private boolean isShowWalletMoney;
    private String name;
    private int resId;
    private String type;
    private int typeInt;
    private int vipGiveAwayDays;
    private int walletFirstBaseAmount;
    private int walletFirstPercentage;

    public PaymentTypep.DepositHelp getDepositHelp() {
        return this.depositHelp;
    }

    public void setDepositHelp(PaymentTypep.DepositHelp depositHelp) {
        this.depositHelp = depositHelp;
    }

    public boolean isShowWalletMoney() {
        return this.isShowWalletMoney;
    }

    public void setShowWalletMoney(boolean z) {
        this.isShowWalletMoney = z;
    }

    public int getWalletFirstBaseAmount() {
        return this.walletFirstBaseAmount;
    }

    public void setWalletFirstBaseAmount(int i) {
        this.walletFirstBaseAmount = i;
    }

    public int getWalletFirstPercentage() {
        return this.walletFirstPercentage;
    }

    public void setWalletFirstPercentage(int i) {
        this.walletFirstPercentage = i;
    }

    public Integer getGiveDaySwitch() {
        return this.giveDaySwitch;
    }

    public void setGiveDaySwitch(Integer num) {
        if (num == null) {
            this.giveDaySwitch = 0;
        } else {
            this.giveDaySwitch = num;
        }
    }

    public int getVipGiveAwayDays() {
        return this.vipGiveAwayDays;
    }

    public boolean isShowVipGiveAwayDays() {
        return this.vipGiveAwayDays != 0 && this.giveDaySwitch.intValue() == 1;
    }

    public boolean isAgentPay() {
        return StringUtils.emptyString(this.type).equals(SelectPayAdapter.AGENT);
    }

    public void setVipGiveAwayDays(int i) {
        this.vipGiveAwayDays = i;
    }

    public boolean isQuota() {
        return this.isQuota;
    }

    public void setQuota(boolean z) {
        this.isQuota = z;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public void setEnable(boolean z) {
        this.isEnable = z;
    }

    public int getTypeInt() {
        return this.typeInt;
    }

    public void setTypeInt(int i) {
        this.typeInt = i;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public int getResId() {
        return this.resId;
    }

    public void setResId(int i) {
        this.resId = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }
}
