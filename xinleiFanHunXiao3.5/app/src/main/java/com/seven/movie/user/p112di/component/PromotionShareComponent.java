package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.activity.PromotionShareActivity;
import com.seven.movie.user.p112di.module.PromotionShareModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {PromotionShareModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.PromotionShareComponent */
/* loaded from: classes6.dex */
public interface PromotionShareComponent {
    void inject(PromotionShareActivity promotionShareActivity);
}
