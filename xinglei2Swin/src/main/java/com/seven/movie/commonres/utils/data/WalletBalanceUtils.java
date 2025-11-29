package com.seven.movie.commonres.utils.data;

import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.api.ApiConstant.CACHE_KEY;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.user.bean.WalletBalancep;

public class WalletBalanceUtils {
    public static void saveWalletBalanceInfo(WalletBalancep walletBalancep) {
        SessionManager.getDefault().putCommonCache(CACHE_KEY.WALLET_BALANCE, GsonUtils.toJson(walletBalancep));
    }

    public static WalletBalancep getWalletBalanceInfo() {
        Object commonCache = SessionManager.getDefault().getCommonCache(CACHE_KEY.WALLET_BALANCE);
        if (TextUtils.isEmpty(commonCache)) {
            return new WalletBalancep();
        }
        WalletBalancep walletBalancep = (WalletBalancep) GsonUtils.fromJson(commonCache, WalletBalancep.class);
        if (walletBalancep != null) {
            return walletBalancep;
        }
        return new WalletBalancep();
    }

    public static void clearChannelInfo() {
        SessionManager.getDefault().putCommonCache(CACHE_KEY.WALLET_BALANCE, "");
    }

    public static double getWalletBalance() {
        return getWalletBalanceInfo().getWalletBalance();
    }

    public static int getAgentNumber() {
        return getWalletBalanceInfo().getAgentNumber();
    }

    public static double getSettlement() {
        return getWalletBalanceInfo().getSettlement();
    }
}
