package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.LoginRegisterModule;
import com.seven.movie.user.mvp.contract.LoginRegisterContract;
import com.seven.movie.user.mvp.ui.activity.LoginRegisterActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LoginRegisterModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface LoginRegisterComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LoginRegisterComponent build();

        @BindsInstance
        Builder view(LoginRegisterContract.View view);
    }

    void inject(LoginRegisterActivity loginRegisterActivity);
}
