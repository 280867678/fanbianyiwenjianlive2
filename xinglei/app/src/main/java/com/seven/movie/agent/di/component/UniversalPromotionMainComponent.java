package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.agent.di.module.UniversalPromotionMainModule;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract;
import com.seven.movie.agent.mvp.ui.fragment.UniversalPromotionMainFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {UniversalPromotionMainModule.class})
/* loaded from: classes8.dex */
public interface UniversalPromotionMainComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UniversalPromotionMainComponent build();

        @BindsInstance
        Builder view(UniversalPromotionMainContract.View view);
    }

    void inject(UniversalPromotionMainFragment universalPromotionMainFragment);
}
