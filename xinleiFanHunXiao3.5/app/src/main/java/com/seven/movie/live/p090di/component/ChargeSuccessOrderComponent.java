package com.seven.movie.live.p090di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract;
import com.seven.movie.live.mvp.p091ui.activity.ChargeSuccessOrderActivity;
import com.seven.movie.live.p090di.module.ChargeSuccessOrderModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ChargeSuccessOrderModule.class})
@ActivityScope
/* renamed from: com.seven.movie.live.di.component.ChargeSuccessOrderComponent */
/* loaded from: classes13.dex */
public interface ChargeSuccessOrderComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.live.di.component.ChargeSuccessOrderComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ChargeSuccessOrderComponent build();

        @BindsInstance
        Builder view(ChargeSuccessOrderContract.View view);
    }

    void inject(ChargeSuccessOrderActivity chargeSuccessOrderActivity);
}
