package com.seven.movie.commonservice.user.service;

import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.user.listener.OnFindMyWalletListener;
import com.seven.movie.commonservice.user.listener.OnHistoryListener;
import com.seven.movie.commonservice.user.listener.OnInitNewPromotionListener;
import com.seven.movie.commonservice.user.listener.OnRefreshUserInfoListener;
import io.reactivex.ObservableTransformer;

/* loaded from: classes10.dex */
public interface UserNewService extends ModelService {
    void findWalletBalance(ObservableTransformer observableTransformer);

    void initAllInfo(ObservableTransformer observableTransformer, OnInitNewPromotionListener onInitNewPromotionListener, OnRefreshUserInfoListener onRefreshUserInfoListener);

    void loginAndRegisterRefreshUserInfo(ObservableTransformer observableTransformer);

    void queryAllHistory(ObservableTransformer observableTransformer);

    void reflushUserInfoFromKd(ObservableTransformer observableTransformer);

    void refreshLocalUserInfo();

    void refreshMoneyAndRedPoint(ObservableTransformer observableTransformer);

    void refreshOnlyUserInfo(ObservableTransformer observableTransformer);

    void refreshRedPoint(ObservableTransformer observableTransformer);

    void refreshUserInfo(ObservableTransformer observableTransformer);

    void setFindMyWalletListener(OnFindMyWalletListener onFindMyWalletListener);

    void setHistoryListener(OnHistoryListener onHistoryListener);
}
