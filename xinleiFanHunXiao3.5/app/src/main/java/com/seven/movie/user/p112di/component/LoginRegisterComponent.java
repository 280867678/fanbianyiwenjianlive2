package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.LoginRegisterContract;
import com.seven.movie.user.mvp.p113ui.activity.LoginRegisterActivity;
import com.seven.movie.user.p112di.module.LoginRegisterModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LoginRegisterModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.LoginRegisterComponent */
/* loaded from: classes6.dex */
public interface LoginRegisterComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.LoginRegisterComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LoginRegisterComponent build();

        @BindsInstance
        Builder view(LoginRegisterContract.View view);
    }

    void inject(LoginRegisterActivity loginRegisterActivity);
}
