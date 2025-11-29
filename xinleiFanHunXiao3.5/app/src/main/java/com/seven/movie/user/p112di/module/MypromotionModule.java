package com.seven.movie.user.p112di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.MypromotionContract;
import com.seven.movie.user.mvp.model.MypromotionModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.user.di.module.MypromotionModule */
/* loaded from: classes6.dex */
public class MypromotionModule {
    private MypromotionContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public MypromotionContract.Model provideMypromotionModel(MypromotionModel mypromotionModel) {
        return mypromotionModel;
    }

    public MypromotionModule(MypromotionContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public MypromotionContract.View provideMypromotionView() {
        return this.view;
    }
}
