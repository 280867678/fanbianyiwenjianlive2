package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.UniversalPromotionMainNewModule;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainNewContract;
import com.seven.movie.agent.mvp.ui.activity.UniversalPromotionMainNewActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {UniversalPromotionMainNewModule.class})
@ActivityScope
/* loaded from: classes8.dex */
public interface UniversalPromotionMainNewComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UniversalPromotionMainNewComponent build();

        @BindsInstance
        Builder view(UniversalPromotionMainNewContract.View view);
    }

    void inject(UniversalPromotionMainNewActivity universalPromotionMainNewActivity);
}
