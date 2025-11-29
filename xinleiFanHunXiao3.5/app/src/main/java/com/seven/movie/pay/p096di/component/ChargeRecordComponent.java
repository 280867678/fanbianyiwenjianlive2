package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.ChargeRecordContract;
import com.seven.movie.pay.mvp.p097ui.activity.ChargeRecordActivity;
import com.seven.movie.pay.p096di.module.ChargeRecordModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ChargeRecordModule.class})
@ActivityScope
/* renamed from: com.seven.movie.pay.di.component.ChargeRecordComponent */
/* loaded from: classes2.dex */
public interface ChargeRecordComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.ChargeRecordComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ChargeRecordComponent build();

        @BindsInstance
        Builder view(ChargeRecordContract.View view);
    }

    void inject(ChargeRecordActivity chargeRecordActivity);
}
