package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.SystemModule;
import com.seven.movie.user.mvp.contract.SystemContract;
import com.seven.movie.user.mvp.ui.activity.SystemActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SystemModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface SystemComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SystemComponent build();

        @BindsInstance
        Builder view(SystemContract.View view);
    }

    void inject(SystemActivity systemActivity);
}
