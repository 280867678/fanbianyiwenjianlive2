package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.user.mvp.contract.RedemptionMyCodeContract;
import com.seven.movie.user.mvp.p113ui.fragment.RedemptionMyCodeFragment;
import com.seven.movie.user.p112di.module.RedemptionMyCodeModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {RedemptionMyCodeModule.class})
/* renamed from: com.seven.movie.user.di.component.RedemptionMyCodeComponent */
/* loaded from: classes5.dex */
public interface RedemptionMyCodeComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.RedemptionMyCodeComponent$Builder */
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        RedemptionMyCodeComponent build();

        @BindsInstance
        Builder view(RedemptionMyCodeContract.View view);
    }

    void inject(RedemptionMyCodeFragment redemptionMyCodeFragment);
}
