package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.pay.di.module.OnlineRechargeModule;
import com.seven.movie.pay.mvp.contract.OnlineRechargeContract;
import com.seven.movie.pay.mvp.ui.fragment.OnlineRechargeFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {OnlineRechargeModule.class})
/* loaded from: classes2.dex */
public interface OnlineRechargeComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        OnlineRechargeComponent build();

        @BindsInstance
        Builder view(OnlineRechargeContract.View view);
    }

    void inject(OnlineRechargeFragment onlineRechargeFragment);
}
