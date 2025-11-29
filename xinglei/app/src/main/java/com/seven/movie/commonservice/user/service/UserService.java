package com.seven.movie.commonservice.user.service;

import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.user.listener.OnInitConfigListener;
import com.seven.movie.commonservice.user.listener.OnInitPromotionListener;
import com.seven.movie.commonservice.user.listener.OnRefreshUserInfoListener;
import io.reactivex.ObservableTransformer;

/* loaded from: classes10.dex */
public interface UserService extends ModelService {
    void initAllInfo(ObservableTransformer observableTransformer, OnInitConfigListener onInitConfigListener, OnInitPromotionListener onInitPromotionListener, OnRefreshUserInfoListener onRefreshUserInfoListener);

    void initConfigInfo(ObservableTransformer observableTransformer);

    void initPromotionInfo(ObservableTransformer observableTransformer);

    void loginAndRegisterRefreshUserInfo(ObservableTransformer observableTransformer);

    void refreshLocalUserInfo();

    void refreshMoneyAndRedPoint(ObservableTransformer observableTransformer);

    void refreshRedPoint(ObservableTransformer observableTransformer);

    void refreshUserInfo(ObservableTransformer observableTransformer);

    void refreshUserInfoAndRedPoint(ObservableTransformer observableTransformer);
}
