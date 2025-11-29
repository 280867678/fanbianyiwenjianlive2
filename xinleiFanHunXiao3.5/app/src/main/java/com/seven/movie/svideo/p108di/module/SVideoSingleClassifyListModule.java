package com.seven.movie.svideo.p108di.module;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract;
import com.seven.movie.svideo.mvp.model.SVideoSingleClassifyListModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.svideo.di.module.SVideoSingleClassifyListModule */
/* loaded from: classes4.dex */
public class SVideoSingleClassifyListModule {
    private SVideoSingleClassifyListContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public SVideoSingleClassifyListContract.Model provideSVideoSingleClassifyListModel(SVideoSingleClassifyListModel sVideoSingleClassifyListModel) {
        return sVideoSingleClassifyListModel;
    }

    public SVideoSingleClassifyListModule(SVideoSingleClassifyListContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public SVideoSingleClassifyListContract.View provideSVideoSingleClassifyListView() {
        return this.view;
    }
}
