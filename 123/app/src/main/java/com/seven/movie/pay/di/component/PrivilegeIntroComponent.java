package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.PrivilegeIntroModule;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract;
import com.seven.movie.pay.mvp.ui.activity.PrivilegeIntroActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {PrivilegeIntroModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface PrivilegeIntroComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        PrivilegeIntroComponent build();

        @BindsInstance
        Builder view(PrivilegeIntroContract.View view);
    }

    void inject(PrivilegeIntroActivity privilegeIntroActivity);
}
