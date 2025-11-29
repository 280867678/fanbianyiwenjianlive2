package com.seven.movie.user.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.TestContract;
import com.seven.movie.user.mvp.model.TestModel;
import dagger.Module;
import dagger.Provides;

@Module
/* loaded from: classes5.dex */
public class TestModule {
    private TestContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public TestContract.Model provideTestModel(TestModel testModel) {
        return testModel;
    }

    public TestModule(TestContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public TestContract.View provideTestView() {
        return this.view;
    }
}
