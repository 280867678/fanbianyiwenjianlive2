package com.seven.movie.commonservice.net.service;

import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.net.bean.CaptchaCodep;
import io.reactivex.ObservableTransformer;

/* loaded from: classes10.dex */
public interface NetModelService extends ModelService {
    public static final String VALIDATE_CHECK_USER_CODE = "validate_check_user_code";

    void getCaptchaCode(ObservableTransformer observableTransformer, NetModelCallback<CaptchaCodep> netModelCallback);

    void queryApiAddr(ObservableTransformer observableTransformer, NetModelCallback netModelCallback);

    void retryToken(ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback);

    void retryToken(ObservableTransformer observableTransformer, boolean z, NetModelCallback<Boolean> netModelCallback);

    void showPatternLock(boolean z, NetModelCallback netModelCallback);

    void startup(ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback);

    void startup(String str, ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback);

    void startup(boolean z, ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback);
}
