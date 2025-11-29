package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.ShareAccessPrivilegeContract;
import com.seven.movie.user.mvp.p113ui.activity.ShareAccessPrivilegeActivity;
import com.seven.movie.user.p112di.module.ShareAccessPrivilegeModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ShareAccessPrivilegeModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.ShareAccessPrivilegeComponent */
/* loaded from: classes6.dex */
public interface ShareAccessPrivilegeComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.ShareAccessPrivilegeComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ShareAccessPrivilegeComponent build();

        @BindsInstance
        Builder view(ShareAccessPrivilegeContract.View view);
    }

    void inject(ShareAccessPrivilegeActivity shareAccessPrivilegeActivity);
}
