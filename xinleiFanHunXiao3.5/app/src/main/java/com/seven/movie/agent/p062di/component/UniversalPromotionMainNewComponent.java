package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainNewContract;
import com.seven.movie.agent.mvp.p063ui.activity.UniversalPromotionMainNewActivity;
import com.seven.movie.agent.p062di.module.UniversalPromotionMainNewModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {UniversalPromotionMainNewModule.class})
@ActivityScope
/* renamed from: com.seven.movie.agent.di.component.UniversalPromotionMainNewComponent */
/* loaded from: classes9.dex */
public interface UniversalPromotionMainNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.UniversalPromotionMainNewComponent$Builder */
    /* loaded from: classes9.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UniversalPromotionMainNewComponent build();

        @BindsInstance
        Builder view(UniversalPromotionMainNewContract.View view);
    }

    void inject(UniversalPromotionMainNewActivity universalPromotionMainNewActivity);
}
