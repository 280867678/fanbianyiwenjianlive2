package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.PrivilegeIntroModule;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract.View;
import com.seven.movie.pay.mvp.ui.activity.PrivilegeIntroActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {PrivilegeIntroModule.class})
public interface PrivilegeIntroComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        PrivilegeIntroComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(PrivilegeIntroActivity privilegeIntroActivity);
}
