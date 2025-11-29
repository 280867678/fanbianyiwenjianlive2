package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.PaymentDetailContract;
import com.seven.movie.agent.mvp.model.PaymentDetailModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.PaymentDetailModule */
/* loaded from: classes9.dex */
public abstract class PaymentDetailModule {
    @Binds
    abstract PaymentDetailContract.Model bindPaymentDetailModel(PaymentDetailModel paymentDetailModel);
}
