package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.user.mvp.contract.RedemptionRecordContract;
import com.seven.movie.user.mvp.p113ui.fragment.RedemptionRecordFragment;
import com.seven.movie.user.p112di.module.RedemptionRecordModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {RedemptionRecordModule.class})
/* renamed from: com.seven.movie.user.di.component.RedemptionRecordComponent */
/* loaded from: classes6.dex */
public interface RedemptionRecordComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.RedemptionRecordComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        RedemptionRecordComponent build();

        @BindsInstance
        Builder view(RedemptionRecordContract.View view);
    }

    void inject(RedemptionRecordFragment redemptionRecordFragment);
}
