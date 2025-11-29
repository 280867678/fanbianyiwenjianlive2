package com.seven.movie.live.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.live.di.module.ChargePayModule;
import com.seven.movie.live.mvp.contract.ChargePayContract.View;
import com.seven.movie.live.mvp.ui.activity.ChargePayActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {ChargePayModule.class})
public interface ChargePayComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ChargePayComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(ChargePayActivity chargePayActivity);
}
