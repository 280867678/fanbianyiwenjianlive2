package com.seven.movie.live.p090di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.live.mvp.contract.ChargePayContract;
import com.seven.movie.live.mvp.p091ui.activity.ChargePayActivity;
import com.seven.movie.live.p090di.module.ChargePayModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ChargePayModule.class})
@ActivityScope
/* renamed from: com.seven.movie.live.di.component.ChargePayComponent */
/* loaded from: classes13.dex */
public interface ChargePayComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.live.di.component.ChargePayComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ChargePayComponent build();

        @BindsInstance
        Builder view(ChargePayContract.View view);
    }

    void inject(ChargePayActivity chargePayActivity);
}
