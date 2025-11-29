package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.VipBuyModule;
import com.seven.movie.pay.mvp.contract.VipBuyContract;
import com.seven.movie.pay.mvp.ui.fragment.VipBuyFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {VipBuyModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface VipBuyComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        VipBuyComponent build();

        @BindsInstance
        Builder view(VipBuyContract.View view);
    }

    void inject(VipBuyFragment vipBuyFragment);
}
