package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.VipBuyContract;
import com.seven.movie.pay.mvp.p097ui.fragment.VipBuyFragment;
import com.seven.movie.pay.p096di.module.VipBuyModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {VipBuyModule.class})
@ActivityScope
/* renamed from: com.seven.movie.pay.di.component.VipBuyComponent */
/* loaded from: classes2.dex */
public interface VipBuyComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.VipBuyComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        VipBuyComponent build();

        @BindsInstance
        Builder view(VipBuyContract.View view);
    }

    void inject(VipBuyFragment vipBuyFragment);
}
