package com.seven.movie.svideo.di.module;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract;
import com.seven.movie.svideo.mvp.model.SVideoSingleClassifyListModel;
import dagger.Module;
import dagger.Provides;

@Module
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
