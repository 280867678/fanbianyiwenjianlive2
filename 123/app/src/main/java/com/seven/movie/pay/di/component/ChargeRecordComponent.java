package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.ChargeRecordModule;
import com.seven.movie.pay.mvp.contract.ChargeRecordContract;
import com.seven.movie.pay.mvp.ui.activity.ChargeRecordActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ChargeRecordModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface ChargeRecordComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ChargeRecordComponent build();

        @BindsInstance
        Builder view(ChargeRecordContract.View view);
    }

    void inject(ChargeRecordActivity chargeRecordActivity);
}
