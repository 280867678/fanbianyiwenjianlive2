package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.ChargeRecordModule;
import com.seven.movie.pay.mvp.contract.ChargeRecordContract.View;
import com.seven.movie.pay.mvp.ui.activity.ChargeRecordActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {ChargeRecordModule.class})
public interface ChargeRecordComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ChargeRecordComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(ChargeRecordActivity chargeRecordActivity);
}
