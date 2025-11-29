package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.pay.mvp.contract.VipPayContract;
import com.seven.movie.pay.mvp.p097ui.fragment.VipPayFragment;
import com.seven.movie.pay.p096di.module.VipPayModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {VipPayModule.class})
/* renamed from: com.seven.movie.pay.di.component.VipPayComponent */
/* loaded from: classes2.dex */
public interface VipPayComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.VipPayComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        VipPayComponent build();

        @BindsInstance
        Builder view(VipPayContract.View view);
    }

    void inject(VipPayFragment vipPayFragment);
}
