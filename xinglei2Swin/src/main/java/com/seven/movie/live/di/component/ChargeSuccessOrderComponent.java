package com.seven.movie.live.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.live.di.module.ChargeSuccessOrderModule;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract.View;
import com.seven.movie.live.mvp.ui.activity.ChargeSuccessOrderActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {ChargeSuccessOrderModule.class})
public interface ChargeSuccessOrderComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ChargeSuccessOrderComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(ChargeSuccessOrderActivity chargeSuccessOrderActivity);
}
