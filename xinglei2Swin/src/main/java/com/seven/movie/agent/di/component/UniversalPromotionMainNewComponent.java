package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.UniversalPromotionMainNewModule;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainNewContract$View;
import com.seven.movie.agent.mvp.ui.activity.UniversalPromotionMainNewActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {UniversalPromotionMainNewModule.class})
public interface UniversalPromotionMainNewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UniversalPromotionMainNewComponent build();

        @BindsInstance
        Builder view(UniversalPromotionMainNewContract$View universalPromotionMainNewContract$View);
    }

    void inject(UniversalPromotionMainNewActivity universalPromotionMainNewActivity);
}
