package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.TestModule;
import com.seven.movie.user.mvp.ui.activity.TestActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {TestModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface TestComponent {
    void inject(TestActivity testActivity);
}
