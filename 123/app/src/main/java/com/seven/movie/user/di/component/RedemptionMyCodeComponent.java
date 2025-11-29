package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.user.di.module.RedemptionMyCodeModule;
import com.seven.movie.user.mvp.contract.RedemptionMyCodeContract;
import com.seven.movie.user.mvp.ui.fragment.RedemptionMyCodeFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {RedemptionMyCodeModule.class})
/* loaded from: classes5.dex */
public interface RedemptionMyCodeComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        RedemptionMyCodeComponent build();

        @BindsInstance
        Builder view(RedemptionMyCodeContract.View view);
    }

    void inject(RedemptionMyCodeFragment redemptionMyCodeFragment);
}
