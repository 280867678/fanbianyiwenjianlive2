package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.PromotionVipContract;
import com.seven.movie.user.mvp.p113ui.fragment.PromotionVipFragment;
import com.seven.movie.user.p112di.module.PromotionVipModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {PromotionVipModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.PromotionVipComponent */
/* loaded from: classes6.dex */
public interface PromotionVipComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.PromotionVipComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        PromotionVipComponent build();

        @BindsInstance
        Builder view(PromotionVipContract.View view);
    }

    void inject(PromotionVipFragment promotionVipFragment);
}
