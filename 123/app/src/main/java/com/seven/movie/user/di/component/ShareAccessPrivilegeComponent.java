package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.ShareAccessPrivilegeModule;
import com.seven.movie.user.mvp.contract.ShareAccessPrivilegeContract;
import com.seven.movie.user.mvp.ui.activity.ShareAccessPrivilegeActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ShareAccessPrivilegeModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface ShareAccessPrivilegeComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ShareAccessPrivilegeComponent build();

        @BindsInstance
        Builder view(ShareAccessPrivilegeContract.View view);
    }

    void inject(ShareAccessPrivilegeActivity shareAccessPrivilegeActivity);
}
