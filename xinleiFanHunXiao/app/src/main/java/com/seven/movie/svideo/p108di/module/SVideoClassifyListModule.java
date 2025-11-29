package com.seven.movie.svideo.p108di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.svideo.mvp.contract.SVideoClassifyListContract;
import com.seven.movie.svideo.mvp.model.SVideoClassifyListModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.svideo.di.module.SVideoClassifyListModule */
/* loaded from: classes4.dex */
public class SVideoClassifyListModule {
    private SVideoClassifyListContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public SVideoClassifyListContract.Model provideSVideoClassifyListModel(SVideoClassifyListModel sVideoClassifyListModel) {
        return sVideoClassifyListModel;
    }

    public SVideoClassifyListModule(SVideoClassifyListContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public SVideoClassifyListContract.View provideSVideoClassifyListView() {
        return this.view;
    }
}
