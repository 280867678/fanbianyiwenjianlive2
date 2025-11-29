package com.seven.movie.commonservice.wallet.service;

import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.wallet.listener.OnChatListener;
import com.seven.movie.commonservice.wallet.listener.OnPromotionGamesListener;
import com.seven.movie.commonservice.wallet.listener.OnWalletBalanceListener;
import com.seven.movie.commonservice.wallet.listener.OnWalletInfoListener;
import io.reactivex.ObservableTransformer;

/* loaded from: classes10.dex */
public interface WalletService extends ModelService {
    void findCustomer(ObservableTransformer observableTransformer);

    void findWalletBalance(ObservableTransformer observableTransformer);

    void getCusetomerData(ObservableTransformer observableTransformer);

    void getPromotionGames(ObservableTransformer observableTransformer);

    void getWalletInfo(ObservableTransformer observableTransformer);

    void initListener(OnPromotionGamesListener onPromotionGamesListener);

    void setOnChatListener(OnChatListener onChatListener);

    void setOnWalletBalanceListener(OnWalletBalanceListener onWalletBalanceListener);

    void setOnWalletListener(OnWalletInfoListener onWalletInfoListener);
}
