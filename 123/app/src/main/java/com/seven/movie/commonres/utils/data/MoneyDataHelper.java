package com.seven.movie.commonres.utils.data;

import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.commonservice.wallet.bean.Walletp;

/* loaded from: classes10.dex */
public class MoneyDataHelper {
    public static double getBalance() {
        return getFindMyWalletInfo().getBalance();
    }

    public static double getRealBalance() {
        return getFindMyWalletInfo().getBalance() / 100.0d;
    }

    public static String getTwoDecimalBalance() {
        return MoneyUtils.getRealMoneyCent(getBalance());
    }

    public static String getTwoDecimalUnUseMoney() {
        return MoneyUtils.getRealMoneyCent(getFindMyWalletInfo().getUnusedIncome());
    }

    public static void saveWalletInfo(Walletp walletp) {
        SessionManager.getDefault().putCommonCache(ApiConstant.CACHE_KEY.WALLET, GsonUtils.toJson(walletp));
    }

    public static Walletp getWalletInfo() {
        String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.CACHE_KEY.WALLET);
        if (TextUtils.isEmpty(commonCache)) {
            return new Walletp();
        }
        Walletp walletp = (Walletp) GsonUtils.fromJson(commonCache, (Class<Object>) Walletp.class);
        return walletp != null ? walletp : new Walletp();
    }

    public static void saveMoneyInfo(int i) {
        FindMyWalletp findMyWalletInfo = getFindMyWalletInfo();
        findMyWalletInfo.setBalance(i);
        saveFindMyWalletInfo(findMyWalletInfo);
    }

    public static void saveFindMyWalletInfo(FindMyWalletp findMyWalletp) {
        SessionManager.getDefault().putCommonCache(ApiConstant.CACHE_KEY.FIND_WALLET, GsonUtils.toJson(findMyWalletp));
    }

    public static FindMyWalletp getFindMyWalletInfo() {
        String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.CACHE_KEY.FIND_WALLET);
        if (TextUtils.isEmpty(commonCache)) {
            return new FindMyWalletp();
        }
        FindMyWalletp findMyWalletp = (FindMyWalletp) GsonUtils.fromJson(commonCache, (Class<Object>) FindMyWalletp.class);
        return findMyWalletp != null ? findMyWalletp : new FindMyWalletp();
    }
}
