package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.SystemContract;
import com.seven.movie.user.mvp.p113ui.activity.SystemActivity;
import com.seven.movie.user.p112di.module.SystemModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SystemModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.SystemComponent */
/* loaded from: classes6.dex */
public interface SystemComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.SystemComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SystemComponent build();

        @BindsInstance
        Builder view(SystemContract.View view);
    }

    void inject(SystemActivity systemActivity);
}
