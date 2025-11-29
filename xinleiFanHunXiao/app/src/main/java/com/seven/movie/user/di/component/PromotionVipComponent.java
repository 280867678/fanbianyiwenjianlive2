package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.PromotionVipModule;
import com.seven.movie.user.mvp.contract.PromotionVipContract;
import com.seven.movie.user.mvp.ui.fragment.PromotionVipFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {PromotionVipModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface PromotionVipComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        PromotionVipComponent build();

        @BindsInstance
        Builder view(PromotionVipContract.View view);
    }

    void inject(PromotionVipFragment promotionVipFragment);
}
