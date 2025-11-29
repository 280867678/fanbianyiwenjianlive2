package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.ForgetPasswordModule;
import com.seven.movie.user.mvp.ui.activity.ForgetPasswordActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ForgetPasswordModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface ForgetPasswordComponent {
    void inject(ForgetPasswordActivity forgetPasswordActivity);
}
