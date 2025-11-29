package com.seven.movie.user.p112di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.SystemMessageContract;
import com.seven.movie.user.mvp.model.SystemMessageModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.user.di.module.SystemMessageModule */
/* loaded from: classes6.dex */
public class SystemMessageModule {
    private SystemMessageContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public SystemMessageContract.Model provideSystemMessageModel(SystemMessageModel systemMessageModel) {
        return systemMessageModel;
    }

    public SystemMessageModule(SystemMessageContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public SystemMessageContract.View provideSystemMessageView() {
        return this.view;
    }
}
