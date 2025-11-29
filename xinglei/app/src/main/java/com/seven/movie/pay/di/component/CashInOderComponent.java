package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.CashInOderModule;
import com.seven.movie.pay.mvp.contract.CashInOderContract;
import com.seven.movie.pay.mvp.ui.activity.CashInOderActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {CashInOderModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface CashInOderComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        CashInOderComponent build();

        @BindsInstance
        Builder view(CashInOderContract.View view);
    }

    void inject(CashInOderActivity cashInOderActivity);
}
