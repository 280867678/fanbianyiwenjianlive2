package com.seven.movie.commonres.utils.data;

import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.user.bean.WalletBalancep;

/* loaded from: classes10.dex */
public class WalletBalanceUtils {
    public static void saveWalletBalanceInfo(WalletBalancep walletBalancep) {
        SessionManager.getDefault().putCommonCache(ApiConstant.CACHE_KEY.WALLET_BALANCE, GsonUtils.toJson(walletBalancep));
    }

    public static WalletBalancep getWalletBalanceInfo() {
        String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.CACHE_KEY.WALLET_BALANCE);
        if (TextUtils.isEmpty(commonCache)) {
            return new WalletBalancep();
        }
        WalletBalancep walletBalancep = (WalletBalancep) GsonUtils.fromJson(commonCache, (Class<Object>) WalletBalancep.class);
        return walletBalancep != null ? walletBalancep : new WalletBalancep();
    }

    public static void clearChannelInfo() {
        SessionManager.getDefault().putCommonCache(ApiConstant.CACHE_KEY.WALLET_BALANCE, "");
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
