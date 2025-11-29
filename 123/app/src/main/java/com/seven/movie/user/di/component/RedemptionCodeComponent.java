package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.RedemptionCodeModule;
import com.seven.movie.user.mvp.ui.activity.RedemptionCodeActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {RedemptionCodeModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface RedemptionCodeComponent {
    void inject(RedemptionCodeActivity redemptionCodeActivity);
}
