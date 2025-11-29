package com.seven.movie.user.p112di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.ForgetPasswordContract;
import com.seven.movie.user.mvp.model.ForgetPasswordModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.user.di.module.ForgetPasswordModule */
/* loaded from: classes5.dex */
public class ForgetPasswordModule {
    private ForgetPasswordContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public ForgetPasswordContract.Model provideForgetPasswordModel(ForgetPasswordModel forgetPasswordModel) {
        return forgetPasswordModel;
    }

    public ForgetPasswordModule(ForgetPasswordContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public ForgetPasswordContract.View provideForgetPasswordView() {
        return this.view;
    }
}
