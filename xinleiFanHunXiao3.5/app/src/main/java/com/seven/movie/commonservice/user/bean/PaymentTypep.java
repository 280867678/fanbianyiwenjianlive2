package com.seven.movie.commonservice.user.bean;

import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class PaymentTypep {
    private int cancelDepositOrderSeconds;
    private List<NewPayTypesBean> newPayTypes;
    private List<PayChannelsBean> payChannels;
    private List<String> payTypes;
    private List<PayTypesConfigBean> payTypesConfig;
    private String usdtHelp;
    private int wallet;

    /* loaded from: classes10.dex */
    public enum Payment {
        AGENT,
        ALIPAY,
        WECHAT,
        BALANCE,
        QQPAY,
        JDPAY,
        TOMATO,
        CLOUDFLASHPAY,
        DCPAY
    }

    public List<NewPayTypesBean> getNewPayTypes() {
        return this.newPayTypes;
    }

    public void setNewPayTypes(List<NewPayTypesBean> list) {
        this.newPayTypes = list;
    }

    public String getUsdtHelp() {
        return this.usdtHelp;
    }

    public void setUsdtHelp(String str) {
        this.usdtHelp = str;
    }

    public static List<String> getUsdtListData() {
        String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.USDT_WITHDRAW_HELP);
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

    public int getWallet() {
        return this.wallet;
    }

    public void setWallet(int i) {
        this.wallet = i;
    }

    public int getCancelDepositOrderSeconds() {
        return this.cancelDepositOrderSeconds;
    }

    public void setCancelDepositOrderSeconds(int i) {
        this.cancelDepositOrderSeconds = i;
    }

    public List<PayTypesConfigBean> getPayTypesConfig() {
        return this.payTypesConfig;
    }

    public void setPayTypesConfig(List<PayTypesConfigBean> list) {
        this.payTypesConfig = list;
    }

    public List<PayChannelsBean> getPayChannels() {
        return this.payChannels;
    }

    public void setPayChannels(List<PayChannelsBean> list) {
        this.payChannels = list;
    }

    public List<String> getPayTypes() {
        return this.payTypes;
    }

    public void setPayTypes(List<String> list) {
        this.payTypes = list;
    }

    /* loaded from: classes10.dex */
    public static class PayChannelsBean {
        private String newPayType;
        private List<Integer> payFixedLimit;
        private String payType;
        private int singleMaxPayLimit;
        private int singleMinPayLimit;

        public String getPayType() {
            return StringUtils.emptyString(this.newPayType).toUpperCase();
        }

        public void setPayType(String str) {
            this.payType = str;
        }

        public int getSingleMaxPayLimit() {
            return this.singleMaxPayLimit / 100;
        }

        public void setSingleMaxPayLimit(int i) {
            this.singleMaxPayLimit = i;
        }

        public int getSingleMinPayLimit() {
            return this.singleMinPayLimit / 100;
        }

        public void setSingleMinPayLimit(int i) {
            this.singleMinPayLimit = i;
        }

        public List<Integer> getPayFixedLimit() {
            return this.payFixedLimit;
        }

        public void setPayFixedLimit(List<Integer> list) {
            this.payFixedLimit = list;
        }
    }

    /* loaded from: classes10.dex */
    public static class PayTypesConfigBean {
        private int agentInterval;
        private int giveDaySwitch;
        private String newPayType;
        private String payType;
        private int walletFirstBaseAmount;
        private int walletFirstPercentage;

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

        public int getAgentInterval() {
            return this.agentInterval;
        }

        public void setAgentInterval(int i) {
            this.agentInterval = i;
        }

        public String getPayType() {
            return StringUtils.emptyString(this.newPayType).toUpperCase();
        }

        public void setPayType(String str) {
            this.payType = str;
        }

        public int getGiveDaySwitch() {
            return this.giveDaySwitch;
        }

        public void setGiveDaySwitch(int i) {
            this.giveDaySwitch = i;
        }
    }

    /* loaded from: classes10.dex */
    public static class NewPayTypesBean {
        private DepositHelp depositHelp;
        private String newPayType;
        private int payWay;
        private String showName;

        public DepositHelp getDepositHelp() {
            return this.depositHelp;
        }

        public void setDepositHelp(DepositHelp depositHelp) {
            this.depositHelp = depositHelp;
        }

        public int getPayWay() {
            return this.payWay;
        }

        public void setPayWay(int i) {
            this.payWay = i;
        }

        public String getPayType() {
            return StringUtils.emptyString(this.newPayType).toUpperCase();
        }

        public void setPayType(String str) {
            this.newPayType = str;
        }

        public String getShowName() {
            return this.showName;
        }

        public void setShowName(String str) {
            this.showName = str;
        }
    }

    /* loaded from: classes10.dex */
    public static class DepositHelp {
        private String fileAddress;
        private int payWay;
        private String textDesc;
        private String webAddress;

        public String getFileAddress() {
            return this.fileAddress;
        }

        public void setFileAddress(String str) {
            this.fileAddress = str;
        }

        public int getPayWay() {
            return this.payWay;
        }

        public void setPayWay(int i) {
            this.payWay = i;
        }

        public String getTextDesc() {
            return this.textDesc;
        }

        public void setTextDesc(String str) {
            this.textDesc = str;
        }

        public String getWebAddress() {
            return this.webAddress;
        }

        public String getText() {
            if (!TextUtils.isEmpty(this.textDesc) && !TextUtils.isEmpty(this.webAddress)) {
                return this.textDesc;
            }
            if (!TextUtils.isEmpty(this.textDesc)) {
                return this.textDesc;
            }
            return !TextUtils.isEmpty(this.webAddress) ? this.webAddress : "";
        }

        public void setWebAddress(String str) {
            this.webAddress = str;
        }
    }
}
