package com.seven.movie.splash.p106di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.splash.mvp.p107ui.activity.GuideActivity;
import com.seven.movie.splash.p106di.module.GuideModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {GuideModule.class})
@ActivityScope
/* renamed from: com.seven.movie.splash.di.component.GuideComponent */
/* loaded from: classes4.dex */
public interface GuideComponent {
    void inject(GuideActivity guideActivity);
}
