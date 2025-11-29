package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.VipBuyModule;
import com.seven.movie.pay.mvp.contract.VipBuyContract.View;
import com.seven.movie.pay.mvp.ui.fragment.VipBuyFragment;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {VipBuyModule.class})
public interface VipBuyComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        VipBuyComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(VipBuyFragment vipBuyFragment);
}
