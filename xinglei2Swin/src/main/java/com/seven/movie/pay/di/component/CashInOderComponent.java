package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.CashInOderModule;
import com.seven.movie.pay.mvp.contract.CashInOderContract.View;
import com.seven.movie.pay.mvp.ui.activity.CashInOderActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {CashInOderModule.class})
public interface CashInOderComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        CashInOderComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(CashInOderActivity cashInOderActivity);
}
