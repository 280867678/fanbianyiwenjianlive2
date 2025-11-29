package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.MypromotionModule;
import com.seven.movie.user.mvp.ui.activity.MypromotionActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MypromotionModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface MypromotionComponent {
    void inject(MypromotionActivity mypromotionActivity);
}
