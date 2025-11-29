package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.CashInOderNewModule;
import com.seven.movie.pay.mvp.contract.CashInOderNewContract;
import com.seven.movie.pay.mvp.ui.activity.CashInOderNewActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {CashInOderNewModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface CashInOderNewComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        CashInOderNewComponent build();

        @BindsInstance
        Builder view(CashInOderNewContract.View view);
    }

    void inject(CashInOderNewActivity cashInOderNewActivity);
}
