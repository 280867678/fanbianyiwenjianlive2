package com.seven.movie.commonservice.pay.listener;

import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/commonservice/pay/listener/PaymentListListener;", "", "alipay", "", "payInfo", "", "balancePay", "refreshData", "", "jcPay", ApiConstant.PRICE, "", "id", "otherPay", "payResultp", "Lcom/seven/movie/commonservice/pay/bean/rep/PayResultp;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public interface PaymentListListener {
    void alipay(@NotNull String str);

    void balancePay(boolean z);

    void jcPay(int i, int i2);

    void otherPay(@NotNull PayResultp payResultp);
}
