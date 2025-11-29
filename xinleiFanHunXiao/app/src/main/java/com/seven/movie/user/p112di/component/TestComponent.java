package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.activity.TestActivity;
import com.seven.movie.user.p112di.module.TestModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {TestModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.TestComponent */
/* loaded from: classes5.dex */
public interface TestComponent {
    void inject(TestActivity testActivity);
}
