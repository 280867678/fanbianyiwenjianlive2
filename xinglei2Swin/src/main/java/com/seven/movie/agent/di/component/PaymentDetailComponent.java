package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.PaymentDetailModule;
import com.seven.movie.agent.mvp.contract.PaymentDetailContract$View;
import com.seven.movie.agent.mvp.ui.activity.PaymentDetailActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {PaymentDetailModule.class})
public interface PaymentDetailComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        PaymentDetailComponent build();

        @BindsInstance
        Builder view(PaymentDetailContract$View paymentDetailContract$View);
    }

    void inject(PaymentDetailActivity paymentDetailActivity);
}
