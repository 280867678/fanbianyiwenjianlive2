package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.PromotionShareModule;
import com.seven.movie.user.mvp.ui.activity.PromotionShareActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {PromotionShareModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface PromotionShareComponent {
    void inject(PromotionShareActivity promotionShareActivity);
}
