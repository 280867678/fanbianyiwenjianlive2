package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.WithdrawCheckModule;
import com.seven.movie.pay.mvp.contract.WithdrawCheckContract;
import com.seven.movie.pay.mvp.ui.activity.WithdrawCheckActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {WithdrawCheckModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface WithdrawCheckComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WithdrawCheckComponent build();

        @BindsInstance
        Builder view(WithdrawCheckContract.View view);
    }

    void inject(WithdrawCheckActivity withdrawCheckActivity);
}
