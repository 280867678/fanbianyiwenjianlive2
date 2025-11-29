package com.seven.movie.pay.mvp.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.user.bean.PaymentTypep.PayChannelsBean;
import com.seven.movie.commonservice.user.bean.PaymentTypep.PayTypesConfigBean;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.ExChangeInfop;
import com.seven.movie.pay.mvp.model.entity.rep.ExchangeCodep;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse.AmountListBean;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.ui.adapter.SelectPayAdapter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class PayUtils {
    Map<String, Payp> map = new HashMap();

    public PayUtils(Context context) {
        initPayment(context);
    }

    public void initPayment(Context context) {
        String[] stringArray = context.getResources().getStringArray(R.array.payment_name);
        String[] stringArray2 = context.getResources().getStringArray(R.array.payment_type);
        context = context.getResources().getIntArray(R.array.pay_type);
        for (int i = 0; i < stringArray.length; i++) {
            Payp payp = new Payp();
            payp.setName(stringArray[i]);
            payp.setType(stringArray2[i]);
            payp.setTypeInt(context[i]);
            if (stringArray2[i].contains("_")) {
                payp.setQuota(true);
            }
            this.map.put(stringArray2[i], payp);
        }
    }

    public Payp getPay(String str) {
        return (Payp) this.map.get(str);
    }

    public static boolean isPay(List<String> list) {
        if (list != null) {
            if (list.size() != 0) {
                int i = 0;
                while (i < list.size()) {
                    if (!((String) list.get(i)).equals("ALIPAY")) {
                        if (!((String) list.get(i)).equals("WECHAT")) {
                            i++;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isAgentPay(List<String> list) {
        if (list != null) {
            if (list.size() != 0) {
                for (int i = 0; i < list.size(); i++) {
                    if (((String) list.get(i)).equals(SelectPayAdapter.AGENT)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public Map<String, String> getTypeMap() {
        Map<String, String> hashMap = new HashMap();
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
        if (paymentTypep.getPayTypes() != null) {
            if (paymentTypep.getPayTypes().size() != 0) {
                PaymentTypep paymentTypep2 = new PaymentTypep();
                paymentTypep2.setPayChannels(paymentTypep.getPayChannels());
                paymentTypep2.setPayTypesConfig(paymentTypep.getPayTypesConfig());
                paymentTypep2.setCancelDepositOrderSeconds(paymentTypep.getCancelDepositOrderSeconds());
                List arrayList = new ArrayList();
                for (int i = 0; i < paymentTypep.getPayTypes().size(); i++) {
                    if (isQuota(paymentTypep.getPayChannels(), (String) paymentTypep.getPayTypes().get(i))) {
                        arrayList.add(getTypeMap().get(paymentTypep.getPayTypes().get(i)));
                        if (isNormalType(paymentTypep.getPayChannels(), (String) paymentTypep.getPayTypes().get(i))) {
                            arrayList.add(paymentTypep.getPayTypes().get(i));
                        }
                    } else {
                        arrayList.add(paymentTypep.getPayTypes().get(i));
                    }
                }
                paymentTypep2.setPayTypes(arrayList);
                return paymentTypep2;
            }
        }
        return paymentTypep;
    }

    public int getAgentDelayTime(PaymentTypep paymentTypep) {
        if (paymentTypep.getPayTypesConfig() != null) {
            if (paymentTypep.getPayTypesConfig().size() != 0) {
                paymentTypep = paymentTypep.getPayTypesConfig();
                for (int i = 0; i < paymentTypep.size(); i++) {
                    if (StringUtils.emptyString(((PayTypesConfigBean) paymentTypep.get(i)).getPayType()).equals(SelectPayAdapter.AGENT)) {
                        return ((PayTypesConfigBean) paymentTypep.get(i)).getAgentInterval();
                    }
                }
            }
        }
        return 0;
    }

    public boolean isNumPay(List<Integer> list, int i) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i <= ((Integer) list.get(i2)).intValue() / 100 && i > 0) {
                return true;
            }
        }
        return false;
    }

    public boolean enableSelect(List<PayChannelsBean> list, String str, int i) {
        boolean z = false;
        if (str.equals(SelectPayAdapter.TYPE_BALANCE)) {
            if (((double) i) <= MoneyDataHelper.getRealBalance() && i > 0) {
                z = true;
            }
            return z;
        }
        if (list != null) {
            int i2 = 0;
            while (i2 < list.size()) {
                if (str.contains(((PayChannelsBean) list.get(i2)).getPayType()) && str.contains("_")) {
                    if (isNumPay(((PayChannelsBean) list.get(i2)).getPayFixedLimit(), i)) {
                        return true;
                    }
                } else if (str.equals(((PayChannelsBean) list.get(i2)).getPayType()) && i >= ((PayChannelsBean) list.get(i2)).getSingleMinPayLimit() && i <= ((PayChannelsBean) list.get(i2)).getSingleMaxPayLimit() && i > 0) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public boolean isQuota(List<PayChannelsBean> list, String str) {
        int i = 0;
        while (i < list.size()) {
            if (str.equals(((PayChannelsBean) list.get(i)).getPayType()) && ((PayChannelsBean) list.get(i)).getPayFixedLimit() != null && ((PayChannelsBean) list.get(i)).getPayFixedLimit().size() > 0) {
                return true;
            }
            i++;
        }
        return false;
    }

    public boolean isNormalType(List<PayChannelsBean> list, String str) {
        int i = 0;
        while (i < list.size()) {
            if (str.equals(((PayChannelsBean) list.get(i)).getPayType()) && (((PayChannelsBean) list.get(i)).getSingleMinPayLimit() != 0 || ((PayChannelsBean) list.get(i)).getSingleMaxPayLimit() != 0)) {
                return true;
            }
            i++;
        }
        return false;
    }

    public Integer getQuotaMoney(List<PayChannelsBean> list, String str, double d) {
        List arrayList = new ArrayList();
        int i = 0;
        while (i < list.size()) {
            if (str.contains(((PayChannelsBean) list.get(i)).getPayType()) && ((PayChannelsBean) list.get(i)).getPayFixedLimit() != null && ((PayChannelsBean) list.get(i)).getPayFixedLimit().size() > 0) {
                int intValue = getQuotaNewMoney(((PayChannelsBean) list.get(i)).getPayFixedLimit(), d).intValue();
                if (intValue != -1) {
                    arrayList.add(Integer.valueOf(intValue));
                }
            }
            i++;
        }
        Collections.sort(arrayList);
        return arrayList.size() > null ? (Integer) arrayList.get(0) : Integer.valueOf(0);
    }

    private Integer getQuotaNewMoney(List<Integer> list, double d) {
        for (int i = 0; i < list.size(); i++) {
            double intValue = (double) (((Integer) list.get(i)).intValue() / 100);
            Double.isNaN(intValue);
            if (intValue - d >= 0.0d) {
                return Integer.valueOf(((Integer) list.get(i)).intValue() / 100);
            }
        }
        return Integer.valueOf(-1);
    }

    public List<Payp> setPaymentData(PaymentTypep paymentTypep, int i, int i2) {
        List arrayList = new ArrayList();
        Map payTypesConfigBean = getPayTypesConfigBean(paymentTypep);
        for (int i3 = 0; i3 < paymentTypep.getPayTypes().size(); i3++) {
            Payp pay = getPay((String) paymentTypep.getPayTypes().get(i3));
            if (pay != null) {
                pay.setEnable(enableSelect(paymentTypep.getPayChannels(), (String) paymentTypep.getPayTypes().get(i3), i));
                pay.setVipGiveAwayDays(i2);
                if (payTypesConfigBean != null && payTypesConfigBean.size() > 0) {
                    PayTypesConfigBean payTypesConfigBean2 = (PayTypesConfigBean) payTypesConfigBean.get(paymentTypep.getPayTypes().get(i3));
                    if (payTypesConfigBean2 != null) {
                        pay.setGiveDaySwitch(Integer.valueOf(payTypesConfigBean2.getGiveDaySwitch()));
                        pay.setWalletFirstBaseAmount(payTypesConfigBean2.getWalletFirstBaseAmount());
                        pay.setWalletFirstPercentage(payTypesConfigBean2.getWalletFirstPercentage());
                        boolean z = i >= payTypesConfigBean2.getWalletFirstBaseAmount() && payTypesConfigBean2.getWalletFirstPercentage() > 0;
                        pay.setShowWalletMoney(z);
                    }
                }
                arrayList.add(pay);
            }
        }
        return getPaymentData(arrayList);
    }

    public Map<String, PayTypesConfigBean> getPayTypesConfigBean(PaymentTypep paymentTypep) {
        paymentTypep = paymentTypep.getPayTypesConfig();
        Map<String, PayTypesConfigBean> hashMap = new HashMap();
        if (paymentTypep != null) {
            if (paymentTypep.size() != 0) {
                for (int i = 0; i < paymentTypep.size(); i++) {
                    hashMap.put(((PayTypesConfigBean) paymentTypep.get(i)).getPayType(), paymentTypep.get(i));
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(((PayTypesConfigBean) paymentTypep.get(i)).getPayType());
                    stringBuilder.append("_D");
                    hashMap.put(stringBuilder.toString(), paymentTypep.get(i));
                }
            }
        }
        return hashMap;
    }

    public List<Payp> getPaymentData(List<Payp> list) {
        List<Payp> arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (((Payp) list.get(i)).isEnable()) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    public boolean isOldType(PaymentTypep paymentTypep, int i, String str) {
        int i2 = 0;
        while (i2 < paymentTypep.getPayTypes().size()) {
            Payp pay = getPay((String) paymentTypep.getPayTypes().get(i2));
            if (pay == null) {
                return false;
            }
            boolean enableSelect = enableSelect(paymentTypep.getPayChannels(), (String) paymentTypep.getPayTypes().get(i2), i);
            pay.setEnable(enableSelect);
            if (enableSelect && ((String) paymentTypep.getPayTypes().get(i2)).equals(str)) {
                return true;
            }
            i2++;
        }
        return false;
    }

    public List<WalletPayNewp> handleWalletPayData(WalletPayp walletPayp, PaymentTypep paymentTypep) {
        if (!(walletPayp == null || walletPayp.getPrices() == null)) {
            if (walletPayp.getPrices().size() != 0) {
                List<WalletPayNewp> arrayList = new ArrayList();
                paymentTypep = getWalletPayQuota(paymentTypep);
                walletPayp = removeDuplicateData(walletPayp, paymentTypep);
                String vipGiveAwayDays = walletPayp.getVipGiveAwayDays();
                for (int i = 0; i < walletPayp.getPrices().size(); i++) {
                    WalletPayNewp walletPayNewp = new WalletPayNewp();
                    walletPayNewp.setGoodsId(walletPayp.getGoodsId());
                    walletPayNewp.setGiftCounts(walletPayp.getGiftCounts());
                    walletPayNewp.setGiftType(walletPayp.getGiftType());
                    walletPayNewp.setGoodsName(walletPayp.getGoodsName());
                    walletPayNewp.setStatus(walletPayp.getStatus());
                    walletPayNewp.setPrices(Integer.valueOf(((Integer) walletPayp.getPrices().get(i)).intValue() / 100));
                    walletPayNewp.setHasFirstPay(walletPayp.isHasFirstPay());
                    walletPayNewp.setFirstMinLimit(walletPayp.getFirstMinLimit());
                    walletPayNewp.setVipGiveAwayDays(getWalletPrice(((Integer) walletPayp.getPrices().get(i)).intValue() / 100, vipGiveAwayDays));
                    arrayList.add(walletPayNewp);
                }
                arrayList.addAll(setQuotaWalletPayData(walletPayp, paymentTypep));
                Collections.sort(arrayList, -$$Lambda$PayUtils$jBnDJck8WZ8vpigNHkoCD-gFY-g.INSTANCE);
                return arrayList;
            }
        }
        return null;
    }

    public List<Integer> getWalletPayQuota(PaymentTypep paymentTypep) {
        Set hashSet = new HashSet();
        if (paymentTypep != null) {
            if (paymentTypep.getPayChannels() != null) {
                int i = 0;
                while (i < paymentTypep.getPayChannels().size()) {
                    if (!(paymentTypep.getPayChannels().get(i) == null || ((PayChannelsBean) paymentTypep.getPayChannels().get(i)).getPayFixedLimit() == null || ((PayChannelsBean) paymentTypep.getPayChannels().get(i)).getPayFixedLimit().size() <= 0)) {
                        for (int i2 = 0; i2 < ((PayChannelsBean) paymentTypep.getPayChannels().get(i)).getPayFixedLimit().size(); i2++) {
                            hashSet.add(((PayChannelsBean) paymentTypep.getPayChannels().get(i)).getPayFixedLimit().get(i2));
                        }
                    }
                    i++;
                }
                return setToListData(hashSet);
            }
        }
        return null;
    }

    public List<Integer> setToListData(Set<Integer> set) {
        List<Integer> arrayList = new ArrayList();
        for (Object add : set) {
            arrayList.add(add);
        }
        return arrayList;
    }

    public List<WalletPayNewp> setQuotaWalletPayData(WalletPayp walletPayp, List<Integer> list) {
        List<WalletPayNewp> arrayList = new ArrayList();
        String vipGiveAwayDays = walletPayp.getVipGiveAwayDays();
        for (int i = 0; i < list.size(); i++) {
            WalletPayNewp walletPayNewp = new WalletPayNewp();
            walletPayNewp.setGoodsId(walletPayp.getGoodsId());
            walletPayNewp.setGiftCounts(walletPayp.getGiftCounts());
            walletPayNewp.setGiftType(walletPayp.getGiftType());
            walletPayNewp.setGoodsName(walletPayp.getGoodsName());
            walletPayNewp.setStatus(walletPayp.getStatus());
            walletPayNewp.setPrices(Integer.valueOf(((Integer) list.get(i)).intValue() / 100));
            walletPayNewp.setHasFirstPay(walletPayp.isHasFirstPay());
            walletPayNewp.setFirstMinLimit(walletPayp.getFirstMinLimit());
            walletPayNewp.setQuota(true);
            walletPayNewp.setVipGiveAwayDays(getWalletPrice(((Integer) list.get(i)).intValue() / 100, vipGiveAwayDays));
            arrayList.add(walletPayNewp);
        }
        return arrayList;
    }

    public WalletPayp removeDuplicateData(WalletPayp walletPayp, List<Integer> list) {
        List prices = walletPayp.getPrices();
        List arrayList = new ArrayList();
        if (prices != null) {
            if (prices.size() != 0) {
                for (int i = 0; i < prices.size(); i++) {
                    Object obj;
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        if (((Integer) prices.get(i)).intValue() == ((Integer) list.get(i2)).intValue()) {
                            obj = 1;
                            break;
                        }
                    }
                    obj = null;
                    if (obj == null) {
                        arrayList.add(prices.get(i));
                    }
                }
                walletPayp.setPrices(arrayList);
            }
        }
        return walletPayp;
    }

    public ExChangeInfop getHandleExchangeInfo(ExChangeInfop exChangeInfop) {
        if (!(exChangeInfop == null || exChangeInfop.getAgentGoodsDTOList() == null)) {
            for (int i = 0; i < exChangeInfop.getAgentGoodsDTOList().size(); i++) {
                ((ExchangeCodep) exChangeInfop.getAgentGoodsDTOList().get(i)).setHasFirstPay(exChangeInfop.isHasFirstPay());
            }
        }
        return exChangeInfop;
    }

    public VIPListInfop getHandleVipListInfo(VIPListInfop vIPListInfop) {
        if (!(vIPListInfop == null || vIPListInfop.getVipDTOList() == null)) {
            for (int i = 0; i < vIPListInfop.getVipDTOList().size(); i++) {
                ((VIPInfop) vIPListInfop.getVipDTOList().get(i)).setHasFirstPay(vIPListInfop.isHasFirstPay());
            }
        }
        return vIPListInfop;
    }

    public LiveConfigResponse getHandleLiveConfigInfo(LiveConfigResponse liveConfigResponse) {
        if (!(liveConfigResponse == null || liveConfigResponse.getAmountList() == null)) {
            for (int i = 0; i < liveConfigResponse.getAmountList().size(); i++) {
                ((AmountListBean) liveConfigResponse.getAmountList().get(i)).setHasFirstPay(liveConfigResponse.isHasFirstPay());
            }
        }
        return liveConfigResponse;
    }

    private ArrayMap<Integer, List<Integer>> getWalletPriceMap(String str) {
        ArrayMap<Integer, List<Integer>> arrayMap = new ArrayMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            str = str.split(",");
            if (str != null && str.length > 0) {
                for (String split : str) {
                    String[] split2 = split.split(":");
                    if (split2.length >= 2) {
                        arrayList.add(Integer.valueOf(split2[0]));
                        arrayList2.add(Integer.valueOf(split2[1]));
                    }
                }
            }
        }
        if (arrayList.size() > null) {
            arrayMap.put(Integer.valueOf(0), arrayList);
            arrayMap.put(Integer.valueOf(1), arrayList2);
        }
        return arrayMap;
    }

    public int getWalletPrice(int i, String str) {
        str = getWalletPriceMap(str);
        if (str.size() > 0) {
            List list = (List) str.get(Integer.valueOf(0));
            List list2 = (List) str.get(Integer.valueOf(1));
            for (int size = list.size() - 1; size >= 0; size--) {
                if (i >= ((Integer) list.get(size)).intValue()) {
                    return ((Integer) list2.get(size)).intValue();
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
            return new BigDecimal(Double.toString(d)).setScale(i, 2.0E-323d).doubleValue();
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
