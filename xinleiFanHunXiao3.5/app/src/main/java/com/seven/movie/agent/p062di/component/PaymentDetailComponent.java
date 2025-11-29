package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.PaymentDetailContract;
import com.seven.movie.agent.mvp.p063ui.activity.PaymentDetailActivity;
import com.seven.movie.agent.p062di.module.PaymentDetailModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {PaymentDetailModule.class})
@ActivityScope
/* renamed from: com.seven.movie.agent.di.component.PaymentDetailComponent */
/* loaded from: classes9.dex */
public interface PaymentDetailComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.PaymentDetailComponent$Builder */
    /* loaded from: classes9.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        PaymentDetailComponent build();

        @BindsInstance
        Builder view(PaymentDetailContract.View view);
    }

    void inject(PaymentDetailActivity paymentDetailActivity);
}
