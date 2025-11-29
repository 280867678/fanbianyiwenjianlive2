package com.seven.movie.commonres.utils.data;

import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.api.ApiConstant.CACHE_KEY;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.commonservice.wallet.bean.Walletp;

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
        return MoneyUtils.getRealMoneyCent((long) getFindMyWalletInfo().getUnusedIncome());
    }

    public static void saveWalletInfo(Walletp walletp) {
        SessionManager.getDefault().putCommonCache(CACHE_KEY.WALLET, GsonUtils.toJson(walletp));
    }

    public static Walletp getWalletInfo() {
        Object commonCache = SessionManager.getDefault().getCommonCache(CACHE_KEY.WALLET);
        if (TextUtils.isEmpty(commonCache)) {
            return new Walletp();
        }
        Walletp walletp = (Walletp) GsonUtils.fromJson(commonCache, Walletp.class);
        if (walletp != null) {
            return walletp;
        }
        return new Walletp();
    }

    public static void saveMoneyInfo(int i) {
        FindMyWalletp findMyWalletInfo = getFindMyWalletInfo();
        findMyWalletInfo.setBalance((double) i);
        saveFindMyWalletInfo(findMyWalletInfo);
    }

    public static void saveFindMyWalletInfo(FindMyWalletp findMyWalletp) {
        SessionManager.getDefault().putCommonCache(CACHE_KEY.FIND_WALLET, GsonUtils.toJson(findMyWalletp));
    }

    public static FindMyWalletp getFindMyWalletInfo() {
        Object commonCache = SessionManager.getDefault().getCommonCache(CACHE_KEY.FIND_WALLET);
        if (TextUtils.isEmpty(commonCache)) {
            return new FindMyWalletp();
        }
        FindMyWalletp findMyWalletp = (FindMyWalletp) GsonUtils.fromJson(commonCache, FindMyWalletp.class);
        if (findMyWalletp != null) {
            return findMyWalletp;
        }
        return new FindMyWalletp();
    }
}
