package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.user.di.module.RedemptionRecordModule;
import com.seven.movie.user.mvp.contract.RedemptionRecordContract;
import com.seven.movie.user.mvp.ui.fragment.RedemptionRecordFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {RedemptionRecordModule.class})
/* loaded from: classes5.dex */
public interface RedemptionRecordComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        RedemptionRecordComponent build();

        @BindsInstance
        Builder view(RedemptionRecordContract.View view);
    }

    void inject(RedemptionRecordFragment redemptionRecordFragment);
}
