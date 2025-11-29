package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.WithdrawCheckModule;
import com.seven.movie.pay.mvp.contract.WithdrawCheckContract.View;
import com.seven.movie.pay.mvp.ui.activity.WithdrawCheckActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {WithdrawCheckModule.class})
public interface WithdrawCheckComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WithdrawCheckComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(WithdrawCheckActivity withdrawCheckActivity);
}
