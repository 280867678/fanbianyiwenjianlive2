package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.CashInOderContract;
import com.seven.movie.pay.mvp.p097ui.activity.CashInOderActivity;
import com.seven.movie.pay.p096di.module.CashInOderModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {CashInOderModule.class})
@ActivityScope
/* renamed from: com.seven.movie.pay.di.component.CashInOderComponent */
/* loaded from: classes2.dex */
public interface CashInOderComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.CashInOderComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        CashInOderComponent build();

        @BindsInstance
        Builder view(CashInOderContract.View view);
    }

    void inject(CashInOderActivity cashInOderActivity);
}
