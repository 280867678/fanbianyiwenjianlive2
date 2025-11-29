package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.CashInOderNewModule;
import com.seven.movie.pay.mvp.contract.CashInOderNewContract.View;
import com.seven.movie.pay.mvp.ui.activity.CashInOderNewActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {CashInOderNewModule.class})
public interface CashInOderNewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        CashInOderNewComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(CashInOderNewActivity cashInOderNewActivity);
}
