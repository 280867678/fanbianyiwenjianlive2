package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract;
import com.seven.movie.agent.mvp.p063ui.fragment.UniversalPromotionMainFragment;
import com.seven.movie.agent.p062di.module.UniversalPromotionMainModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {UniversalPromotionMainModule.class})
/* renamed from: com.seven.movie.agent.di.component.UniversalPromotionMainComponent */
/* loaded from: classes9.dex */
public interface UniversalPromotionMainComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.UniversalPromotionMainComponent$Builder */
    /* loaded from: classes9.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UniversalPromotionMainComponent build();

        @BindsInstance
        Builder view(UniversalPromotionMainContract.View view);
    }

    void inject(UniversalPromotionMainFragment universalPromotionMainFragment);
}
