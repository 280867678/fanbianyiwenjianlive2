package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.agent.di.module.UniversalPromotionMainModule;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract$View;
import com.seven.movie.agent.mvp.ui.fragment.UniversalPromotionMainFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {UniversalPromotionMainModule.class})
@FragmentScope
public interface UniversalPromotionMainComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UniversalPromotionMainComponent build();

        @BindsInstance
        Builder view(UniversalPromotionMainContract$View universalPromotionMainContract$View);
    }

    void inject(UniversalPromotionMainFragment universalPromotionMainFragment);
}
