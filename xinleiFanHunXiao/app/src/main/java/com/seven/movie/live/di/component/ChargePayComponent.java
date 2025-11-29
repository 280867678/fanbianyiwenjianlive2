package com.seven.movie.live.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.live.di.module.ChargePayModule;
import com.seven.movie.live.mvp.contract.ChargePayContract;
import com.seven.movie.live.mvp.ui.activity.ChargePayActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ChargePayModule.class})
@ActivityScope
/* loaded from: classes13.dex */
public interface ChargePayComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ChargePayComponent build();

        @BindsInstance
        Builder view(ChargePayContract.View view);
    }

    void inject(ChargePayActivity chargePayActivity);
}
