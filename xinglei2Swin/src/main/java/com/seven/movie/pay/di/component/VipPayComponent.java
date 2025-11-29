package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.pay.di.module.VipPayModule;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import com.seven.movie.pay.mvp.ui.fragment.VipPayFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {VipPayModule.class})
@FragmentScope
public interface VipPayComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        VipPayComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(VipPayFragment vipPayFragment);
}
