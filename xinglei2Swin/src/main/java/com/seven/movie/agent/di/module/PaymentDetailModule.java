package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.PaymentDetailContract$Model;
import com.seven.movie.agent.mvp.model.PaymentDetailModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class PaymentDetailModule {
    @Binds
    abstract PaymentDetailContract$Model bindPaymentDetailModel(PaymentDetailModel paymentDetailModel);
}
