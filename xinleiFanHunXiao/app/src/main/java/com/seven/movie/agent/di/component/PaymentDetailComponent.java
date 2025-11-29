package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.PaymentDetailModule;
import com.seven.movie.agent.mvp.contract.PaymentDetailContract;
import com.seven.movie.agent.mvp.ui.activity.PaymentDetailActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {PaymentDetailModule.class})
@ActivityScope
/* loaded from: classes8.dex */
public interface PaymentDetailComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        PaymentDetailComponent build();

        @BindsInstance
        Builder view(PaymentDetailContract.View view);
    }

    void inject(PaymentDetailActivity paymentDetailActivity);
}
