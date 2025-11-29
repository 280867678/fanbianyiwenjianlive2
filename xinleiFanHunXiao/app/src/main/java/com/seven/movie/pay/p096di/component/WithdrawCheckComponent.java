package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.WithdrawCheckContract;
import com.seven.movie.pay.mvp.p097ui.activity.WithdrawCheckActivity;
import com.seven.movie.pay.p096di.module.WithdrawCheckModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {WithdrawCheckModule.class})
@ActivityScope
/* renamed from: com.seven.movie.pay.di.component.WithdrawCheckComponent */
/* loaded from: classes2.dex */
public interface WithdrawCheckComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.WithdrawCheckComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WithdrawCheckComponent build();

        @BindsInstance
        Builder view(WithdrawCheckContract.View view);
    }

    void inject(WithdrawCheckActivity withdrawCheckActivity);
}
