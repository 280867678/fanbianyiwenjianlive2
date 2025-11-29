package com.seven.movie.pay.mvp.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.rep.ExChangeInfop;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.p097ui.adapter.SelectPayAdapter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class PayUtils {
    Map<String, Payp> map = new HashMap();

    public PayUtils(Context context) {
    }

    public void initPayment(Context context) {
        String[] stringArray = context.getResources().getStringArray(C5080R.array.payment_name);
        String[] stringArray2 = context.getResources().getStringArray(C5080R.array.payment_type);
        int[] intArray = context.getResources().getIntArray(C5080R.array.pay_type);
        for (int i = 0; i < stringArray.length; i++) {
            Payp payp = new Payp();
            payp.setName(stringArray[i]);
            payp.setType(stringArray2[i]);
            payp.setTypeInt(intArray[i]);
            if (stringArray2[i].contains("_")) {
                payp.setQuota(true);
            }
            this.map.put(stringArray2[i], payp);
        }
    }

    public void initPayment(List<PaymentTypep.NewPayTypesBean> list) {
        if (!(list == null && list.size() == 0)) {
            for (int i = 0; i < list.size(); i++) {
                PaymentTypep.NewPayTypesBean newPayTypesBean = list.get(i);
                Payp payp = new Payp();
                payp.setName(StringUtils.emptyString(newPayTypesBean.getShowName()));
                payp.setTypeInt(newPayTypesBean.getPayWay());
                payp.setType(StringUtils.emptyString(newPayTypesBean.getPayType()));
                payp.setDepositHelp(newPayTypesBean.getDepositHelp());
                this.map.put(StringUtils.emptyString(newPayTypesBean.getPayType()), payp);
                if (!StringUtils.emptyString(newPayTypesBean.getPayType()).equals(SelectPayAdapter.AGENT) && !StringUtils.emptyString(newPayTypesBean.getPayType()).equals("WALLET")) {
                    Payp payp2 = new Payp();
                    payp2.setName(StringUtils.emptyString(newPayTypesBean.getShowName()) + "定额");
                    payp2.setTypeInt(newPayTypesBean.getPayWay());
                    payp2.setType(StringUtils.emptyString(newPayTypesBean.getPayType()) + "_D");
                    payp2.setDepositHelp(newPayTypesBean.getDepositHelp());
                    payp2.setQuota(true);
                    this.map.put(payp2.getType(), payp2);
                }
            }
        }
    }

    public Payp getPay(String str) {
        return this.map.get(str);
    }

    public static boolean isPay(List<String> list) {
        if (!(list == null || list.size() == 0)) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).equals("ALIPAY") || list.get(i).equals("WECHAT")) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isAgentPay(List<String> list) {
        if (!(list == null || list.size() == 0)) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).equals(SelectPayAdapter.AGENT)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Map<String, String> getTypeMap(List<PaymentTypep.NewPayTypesBean> list) {
        HashMap hashMap = new HashMap();
        if (list == null && list.size() == 0) {
            return hashMap;
        }
        for (int i = 0; i < list.size(); i++) {
            PaymentTypep.NewPayTypesBean newPayTypesBean = list.get(i);
            if (!StringUtils.emptyString(newPayTypesBean.getPayType()).equals(SelectPayAdapter.AGENT) && !StringUtils.emptyString(newPayTypesBean.getPayType()).equals("WALLET")) {
                String emptyString = StringUtils.emptyString(newPayTypesBean.getPayType());
                hashMap.put(emptyString, StringUtils.emptyString(newPayTypesBean.getPayType()) + "_D");
            }
        }
        return hashMap;
    }

    public Map<String, String> getTypeMap() {
        HashMap hashMap = new HashMap();
        hashMap.put("ALIPAY", "ALIPAY_D");
        hashMap.put("WECHAT", "WECHAT_D");
        hashMap.put("UNIONPAY", "UNIONPAY_D");
        hashMap.put("QQPAY", "QQPAY_D");
        hashMap.put("JDPAY", "JDPAY_D");
        hashMap.put("TOMATO", "TOMATO_D");
        hashMap.put("CLOUDFLASHPAY", "CLOUDFLASHPAY_D");
        hashMap.put("DCPAY", "DCPAY_D");
        return hashMap;
    }

    public PaymentTypep getPaymentType(PaymentTypep paymentTypep) {
        if (paymentTypep.getPayTypes() == null || paymentTypep.getPayTypes().size() == 0) {
            return paymentTypep;
        }
        initPayment(paymentTypep.getNewPayTypes());
        PaymentTypep paymentTypep2 = new PaymentTypep();
        paymentTypep2.setPayChannels(paymentTypep.getPayChannels());
        paymentTypep2.setPayTypesConfig(paymentTypep.getPayTypesConfig());
        paymentTypep2.setCancelDepositOrderSeconds(paymentTypep.getCancelDepositOrderSeconds());
        ArrayList arrayList = new ArrayList();
        Map<String, String> typeMap = getTypeMap(paymentTypep.getNewPayTypes());
        List<String> payTypes = getPayTypes(paymentTypep.getNewPayTypes());
        for (int i = 0; i < payTypes.size(); i++) {
            if (isQuota(paymentTypep.getPayChannels(), payTypes.get(i))) {
                arrayList.add(typeMap.get(payTypes.get(i)));
                if (isNormalType(paymentTypep.getPayChannels(), payTypes.get(i))) {
                    arrayList.add(payTypes.get(i));
                }
            } else {
                arrayList.add(payTypes.get(i));
            }
        }
        paymentTypep2.setPayTypes(arrayList);
        return paymentTypep2;
    }

    public List<String> getPayTypes(List<PaymentTypep.NewPayTypesBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null && list.size() == 0) {
            return arrayList;
        }
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(StringUtils.emptyString(list.get(i).getPayType()));
        }
        return arrayList;
    }

    public int getAgentDelayTime(PaymentTypep paymentTypep) {
        if (!(paymentTypep.getPayTypesConfig() == null || paymentTypep.getPayTypesConfig().size() == 0)) {
            List<PaymentTypep.PayTypesConfigBean> payTypesConfig = paymentTypep.getPayTypesConfig();
            for (int i = 0; i < payTypesConfig.size(); i++) {
                if (StringUtils.emptyString(payTypesConfig.get(i).getPayType()).equals(SelectPayAdapter.AGENT)) {
                    return payTypesConfig.get(i).getAgentInterval();
                }
            }
        }
        return 0;
    }

    public boolean isNumPay(List<Integer> list, int i) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i <= list.get(i2).intValue() / 100 && i > 0) {
                return true;
            }
        }
        return false;
    }

    public boolean enableSelect(List<PaymentTypep.PayChannelsBean> list, String str, int i) {
        if (str.equals("WALLET")) {
            return ((double) i) <= MoneyDataHelper.getRealBalance() && i > 0;
        }
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (!str.contains(list.get(i2).getPayType()) || !str.contains("_")) {
                    if (str.equals(list.get(i2).getPayType()) && i >= list.get(i2).getSingleMinPayLimit() && i <= list.get(i2).getSingleMaxPayLimit() && i > 0) {
                        return true;
                    }
                } else if (isNumPay(list.get(i2).getPayFixedLimit(), i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isQuota(List<PaymentTypep.PayChannelsBean> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            if (str.equals(list.get(i).getPayType()) && list.get(i).getPayFixedLimit() != null && list.get(i).getPayFixedLimit().size() > 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isNormalType(List<PaymentTypep.PayChannelsBean> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            if (str.equals(list.get(i).getPayType()) && !(list.get(i).getSingleMinPayLimit() == 0 && list.get(i).getSingleMaxPayLimit() == 0)) {
                return true;
            }
        }
        return false;
    }

    public Integer getQuotaMoney(List<PaymentTypep.PayChannelsBean> list, String str, double d) {
        int intValue;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (str.contains(list.get(i).getPayType()) && list.get(i).getPayFixedLimit() != null && list.get(i).getPayFixedLimit().size() > 0 && (intValue = getQuotaNewMoney(list.get(i).getPayFixedLimit(), d).intValue()) != -1) {
                arrayList.add(Integer.valueOf(intValue));
            }
        }
        Collections.sort(arrayList);
        if (arrayList.size() > 0) {
            return (Integer) arrayList.get(0);
        }
        return 0;
    }

    private Integer getQuotaNewMoney(List<Integer> list, double d) {
        for (int i = 0; i < list.size(); i++) {
            double intValue = list.get(i).intValue() / 100;
            Double.isNaN(intValue);
            if (intValue - d >= 0.0d) {
                return Integer.valueOf(list.get(i).intValue() / 100);
            }
        }
        return -1;
    }

    public List<Payp> setPaymentData(PaymentTypep paymentTypep, int i, int i2) {
        PaymentTypep.PayTypesConfigBean payTypesConfigBean;
        ArrayList arrayList = new ArrayList();
        Map<String, PaymentTypep.PayTypesConfigBean> payTypesConfigBean2 = getPayTypesConfigBean(paymentTypep);
        for (int i3 = 0; i3 < paymentTypep.getPayTypes().size(); i3++) {
            Payp pay = getPay(paymentTypep.getPayTypes().get(i3));
            if (pay != null) {
                pay.setEnable(enableSelect(paymentTypep.getPayChannels(), paymentTypep.getPayTypes().get(i3), i));
                pay.setVipGiveAwayDays(i2);
                if (!(payTypesConfigBean2 == null || payTypesConfigBean2.size() <= 0 || (payTypesConfigBean = payTypesConfigBean2.get(paymentTypep.getPayTypes().get(i3))) == null)) {
                    pay.setGiveDaySwitch(Integer.valueOf(payTypesConfigBean.getGiveDaySwitch()));
                    pay.setWalletFirstBaseAmount(payTypesConfigBean.getWalletFirstBaseAmount());
                    pay.setWalletFirstPercentage(payTypesConfigBean.getWalletFirstPercentage());
                    pay.setShowWalletMoney(i >= payTypesConfigBean.getWalletFirstBaseAmount() && payTypesConfigBean.getWalletFirstPercentage() > 0);
                }
                arrayList.add(pay);
            }
        }
        return getPaymentData(arrayList);
    }

    public Map<String, PaymentTypep.PayTypesConfigBean> getPayTypesConfigBean(PaymentTypep paymentTypep) {
        List<PaymentTypep.PayTypesConfigBean> payTypesConfig = paymentTypep.getPayTypesConfig();
        HashMap hashMap = new HashMap();
        if (!(payTypesConfig == null || payTypesConfig.size() == 0)) {
            for (int i = 0; i < payTypesConfig.size(); i++) {
                hashMap.put(payTypesConfig.get(i).getPayType(), payTypesConfig.get(i));
                hashMap.put(payTypesConfig.get(i).getPayType() + "_D", payTypesConfig.get(i));
            }
        }
        return hashMap;
    }

    public List<Payp> getPaymentData(List<Payp> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).isEnable()) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    public boolean isOldType(PaymentTypep paymentTypep, int i, String str) {
        Payp pay;
        for (int i2 = 0; i2 < paymentTypep.getPayTypes().size() && (pay = getPay(paymentTypep.getPayTypes().get(i2))) != null; i2++) {
            boolean enableSelect = enableSelect(paymentTypep.getPayChannels(), paymentTypep.getPayTypes().get(i2), i);
            pay.setEnable(enableSelect);
            if (enableSelect && paymentTypep.getPayTypes().get(i2).equals(str)) {
                return true;
            }
        }
        return false;
    }

    public List<WalletPayNewp> handleWalletPayData(WalletPayp walletPayp, PaymentTypep paymentTypep) {
        if (walletPayp == null || walletPayp.getPrices() == null || walletPayp.getPrices().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<Integer> walletPayQuota = getWalletPayQuota(paymentTypep);
        WalletPayp removeDuplicateData = removeDuplicateData(walletPayp, walletPayQuota);
        String vipGiveAwayDays = removeDuplicateData.getVipGiveAwayDays();
        for (int i = 0; i < removeDuplicateData.getPrices().size(); i++) {
            WalletPayNewp walletPayNewp = new WalletPayNewp();
            walletPayNewp.setGoodsId(removeDuplicateData.getGoodsId());
            walletPayNewp.setGiftCounts(removeDuplicateData.getGiftCounts());
            walletPayNewp.setGiftType(removeDuplicateData.getGiftType());
            walletPayNewp.setGoodsName(removeDuplicateData.getGoodsName());
            walletPayNewp.setStatus(removeDuplicateData.getStatus());
            walletPayNewp.setPrices(Integer.valueOf(removeDuplicateData.getPrices().get(i).intValue() / 100));
            walletPayNewp.setHasFirstPay(removeDuplicateData.isHasFirstPay());
            walletPayNewp.setFirstMinLimit(removeDuplicateData.getFirstMinLimit());
            walletPayNewp.setVipGiveAwayDays(getWalletPrice(removeDuplicateData.getPrices().get(i).intValue() / 100, vipGiveAwayDays));
            arrayList.add(walletPayNewp);
        }
        arrayList.addAll(setQuotaWalletPayData(removeDuplicateData, walletPayQuota));
        Collections.sort(arrayList, $$Lambda$PayUtils$jBnDJck8WZ8vpigNHkoCDgFYg.INSTANCE);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int lambda$handleWalletPayData$0(WalletPayNewp walletPayNewp, WalletPayNewp walletPayNewp2) {
        return walletPayNewp.getPrices().intValue() - walletPayNewp2.getPrices().intValue();
    }

    public List<Integer> getWalletPayQuota(PaymentTypep paymentTypep) {
        Set<Integer> hashSet = new HashSet<>();
        if (paymentTypep == null || paymentTypep.getPayChannels() == null) {
            return null;
        }
        for (int i = 0; i < paymentTypep.getPayChannels().size(); i++) {
            if (!(paymentTypep.getPayChannels().get(i) == null || paymentTypep.getPayChannels().get(i).getPayFixedLimit() == null || paymentTypep.getPayChannels().get(i).getPayFixedLimit().size() <= 0)) {
                for (int i2 = 0; i2 < paymentTypep.getPayChannels().get(i).getPayFixedLimit().size(); i2++) {
                    hashSet.add(paymentTypep.getPayChannels().get(i).getPayFixedLimit().get(i2));
                }
            }
        }
        return setToListData(hashSet);
    }

    public List<Integer> setToListData(Set<Integer> set) {
        ArrayList arrayList = new ArrayList();
        for (Integer num : set) {
            arrayList.add(num);
        }
        return arrayList;
    }

    public List<WalletPayNewp> setQuotaWalletPayData(WalletPayp walletPayp, List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        String vipGiveAwayDays = walletPayp.getVipGiveAwayDays();
        for (int i = 0; i < list.size(); i++) {
            WalletPayNewp walletPayNewp = new WalletPayNewp();
            walletPayNewp.setGoodsId(walletPayp.getGoodsId());
            walletPayNewp.setGiftCounts(walletPayp.getGiftCounts());
            walletPayNewp.setGiftType(walletPayp.getGiftType());
            walletPayNewp.setGoodsName(walletPayp.getGoodsName());
            walletPayNewp.setStatus(walletPayp.getStatus());
            walletPayNewp.setPrices(Integer.valueOf(list.get(i).intValue() / 100));
            walletPayNewp.setHasFirstPay(walletPayp.isHasFirstPay());
            walletPayNewp.setFirstMinLimit(walletPayp.getFirstMinLimit());
            walletPayNewp.setQuota(true);
            walletPayNewp.setVipGiveAwayDays(getWalletPrice(list.get(i).intValue() / 100, vipGiveAwayDays));
            arrayList.add(walletPayNewp);
        }
        return arrayList;
    }

    public WalletPayp removeDuplicateData(WalletPayp walletPayp, List<Integer> list) {
        boolean z;
        List<Integer> prices = walletPayp.getPrices();
        ArrayList arrayList = new ArrayList();
        if (!(prices == null || prices.size() == 0)) {
            for (int i = 0; i < prices.size(); i++) {
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        z = false;
                        break;
                    } else if (prices.get(i).intValue() == list.get(i2).intValue()) {
                        z = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (!z) {
                    arrayList.add(prices.get(i));
                }
            }
            walletPayp.setPrices(arrayList);
        }
        return walletPayp;
    }

    public ExChangeInfop getHandleExchangeInfo(ExChangeInfop exChangeInfop) {
        if (!(exChangeInfop == null || exChangeInfop.getAgentGoodsDTOList() == null)) {
            for (int i = 0; i < exChangeInfop.getAgentGoodsDTOList().size(); i++) {
                exChangeInfop.getAgentGoodsDTOList().get(i).setHasFirstPay(exChangeInfop.isHasFirstPay());
            }
        }
        return exChangeInfop;
    }

    public VIPListInfop getHandleVipListInfo(VIPListInfop vIPListInfop) {
        if (!(vIPListInfop == null || vIPListInfop.getVipDTOList() == null)) {
            for (int i = 0; i < vIPListInfop.getVipDTOList().size(); i++) {
                vIPListInfop.getVipDTOList().get(i).setHasFirstPay(vIPListInfop.isHasFirstPay());
            }
        }
        return vIPListInfop;
    }

    public LiveConfigResponse getHandleLiveConfigInfo(LiveConfigResponse liveConfigResponse) {
        if (!(liveConfigResponse == null || liveConfigResponse.getAmountList() == null)) {
            for (int i = 0; i < liveConfigResponse.getAmountList().size(); i++) {
                liveConfigResponse.getAmountList().get(i).setHasFirstPay(liveConfigResponse.isHasFirstPay());
            }
        }
        return liveConfigResponse;
    }

    private ArrayMap<Integer, List<Integer>> getWalletPriceMap(String str) {
        String[] split;
        ArrayMap<Integer, List<Integer>> arrayMap = new ArrayMap<>();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!TextUtils.isEmpty(str) && (split = str.split(CommonUtils.COMMA_STR)) != null && split.length > 0) {
            for (String str2 : split) {
                String[] split2 = str2.split(":");
                if (split2.length >= 2) {
                    arrayList.add(Integer.valueOf(split2[0]));
                    arrayList2.add(Integer.valueOf(split2[1]));
                }
            }
        }
        if (arrayList.size() > 0) {
            arrayMap.put(0, arrayList);
            arrayMap.put(1, arrayList2);
        }
        return arrayMap;
    }

    public int getWalletPrice(int i, String str) {
        ArrayMap<Integer, List<Integer>> walletPriceMap = getWalletPriceMap(str);
        if (walletPriceMap.size() > 0) {
            List<Integer> list = walletPriceMap.get(0);
            List<Integer> list2 = walletPriceMap.get(1);
            for (int size = list.size() - 1; size >= 0; size--) {
                if (i >= list.get(size).intValue()) {
                    return list2.get(size).intValue();
                }
            }
        }
        return 0;
    }

    public static String add(String str, String str2, int i) {
        if (i >= 0) {
            return new BigDecimal(str).add(new BigDecimal(str2)).setScale(i, 4).toString();
        }
        throw new IllegalArgumentException("保留的小数位数必须大于零");
    }

    public static String sub(String str, String str2, int i) {
        if (i >= 0) {
            return new BigDecimal(str).subtract(new BigDecimal(str2)).setScale(i, 4).toString();
        }
        throw new IllegalArgumentException("保留的小数位数必须大于零");
    }

    public static String mul(double d, double d2, int i) {
        if (i >= 0) {
            return new BigDecimal(d).multiply(new BigDecimal(d2)).setScale(i, 4).toString();
        }
        throw new IllegalArgumentException("保留的小数位数必须大于零");
    }

    public static String div(double d, double d2, int i) {
        if (i >= 0) {
            return new BigDecimal(d).divide(new BigDecimal(d2), i, 4).toString();
        }
        throw new IllegalArgumentException("保留的小数位数必须大于零");
    }

    public static double round(double d, int i) {
        if (i >= 0) {
            return new BigDecimal(Double.toString(d)).setScale(i, 4).doubleValue();
        }
        throw new IllegalArgumentException("保留的小数位数必须大于零");
    }

    public static String round(String str, int i) {
        if (i >= 0) {
            return new BigDecimal(str).setScale(i, 4).toString();
        }
        throw new IllegalArgumentException("保留的小数位数必须大于零");
    }
}
