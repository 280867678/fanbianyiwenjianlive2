package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.activity.RedemptionCodeActivity;
import com.seven.movie.user.p112di.module.RedemptionCodeModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {RedemptionCodeModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.RedemptionCodeComponent */
/* loaded from: classes5.dex */
public interface RedemptionCodeComponent {
    void inject(RedemptionCodeActivity redemptionCodeActivity);
}
