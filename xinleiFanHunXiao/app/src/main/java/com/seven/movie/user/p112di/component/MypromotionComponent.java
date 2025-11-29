package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.activity.MypromotionActivity;
import com.seven.movie.user.p112di.module.MypromotionModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MypromotionModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.MypromotionComponent */
/* loaded from: classes5.dex */
public interface MypromotionComponent {
    void inject(MypromotionActivity mypromotionActivity);
}
