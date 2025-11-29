package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.pay.mvp.contract.OnlineRechargeContract;
import com.seven.movie.pay.mvp.p097ui.fragment.OnlineRechargeFragment;
import com.seven.movie.pay.p096di.module.OnlineRechargeModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {OnlineRechargeModule.class})
/* renamed from: com.seven.movie.pay.di.component.OnlineRechargeComponent */
/* loaded from: classes2.dex */
public interface OnlineRechargeComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.OnlineRechargeComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        OnlineRechargeComponent build();

        @BindsInstance
        Builder view(OnlineRechargeContract.View view);
    }

    void inject(OnlineRechargeFragment onlineRechargeFragment);
}
