package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.activity.ForgetPasswordActivity;
import com.seven.movie.user.p112di.module.ForgetPasswordModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ForgetPasswordModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.ForgetPasswordComponent */
/* loaded from: classes6.dex */
public interface ForgetPasswordComponent {
    void inject(ForgetPasswordActivity forgetPasswordActivity);
}
