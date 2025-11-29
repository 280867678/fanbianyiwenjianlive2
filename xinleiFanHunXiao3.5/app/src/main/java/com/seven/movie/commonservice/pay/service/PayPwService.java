package com.seven.movie.commonservice.pay.service;

import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/commonservice/pay/service/PayPwService;", "Lcom/seven/movie/commonservice/common/BizService;", "onPwLFOnClick", "", "payPwListener", "Lcom/seven/movie/commonservice/pay/listener/PayPwListener;", "onPwOnClick", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface PayPwService extends BizService {
    void onPwLFOnClick(@NotNull PayPwListener payPwListener);

    void onPwOnClick(@NotNull PayPwListener payPwListener);
}
