package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.pay.di.module.OnlineRechargeModule;
import com.seven.movie.pay.mvp.contract.OnlineRechargeContract.View;
import com.seven.movie.pay.mvp.ui.fragment.OnlineRechargeFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {OnlineRechargeModule.class})
@FragmentScope
public interface OnlineRechargeComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        OnlineRechargeComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(OnlineRechargeFragment onlineRechargeFragment);
}
