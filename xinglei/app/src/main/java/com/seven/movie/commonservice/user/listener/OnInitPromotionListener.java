package com.seven.movie.commonservice.user.listener;

import com.seven.movie.commonservice.user.bean.WalletBalancep;

/* loaded from: classes10.dex */
public interface OnInitPromotionListener {
    void hideAdImageView();

    void setDialogMoney(String str);

    void setMoney(String str, String str2, String str3, int i);

    void setRecruitMoney(String str);

    void setWalletBalanceInfo(WalletBalancep walletBalancep);

    void showAdImageView(String str);

    void showPromotionInvite(boolean z);
}
