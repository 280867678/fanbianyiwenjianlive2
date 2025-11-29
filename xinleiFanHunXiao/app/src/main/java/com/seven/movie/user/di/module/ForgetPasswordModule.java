package com.seven.movie.user.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.ForgetPasswordContract;
import com.seven.movie.user.mvp.model.ForgetPasswordModel;
import dagger.Module;
import dagger.Provides;

@Module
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
