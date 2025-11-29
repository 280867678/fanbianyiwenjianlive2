package com.seven.movie.live.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.live.di.module.ChargeSuccessOrderModule;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract;
import com.seven.movie.live.mvp.ui.activity.ChargeSuccessOrderActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ChargeSuccessOrderModule.class})
@ActivityScope
/* loaded from: classes13.dex */
public interface ChargeSuccessOrderComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ChargeSuccessOrderComponent build();

        @BindsInstance
        Builder view(ChargeSuccessOrderContract.View view);
    }

    void inject(ChargeSuccessOrderActivity chargeSuccessOrderActivity);
}
