package com.seven.movie.svideo.di.module;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract$Model;
import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract$View;
import com.seven.movie.svideo.mvp.model.SVideoSingleClassifyListModel;
import dagger.Module;
import dagger.Provides;

@Module
public class SVideoSingleClassifyListModule {
    private SVideoSingleClassifyListContract$View view;

    @FragmentScope
    @Provides
    SVideoSingleClassifyListContract$Model provideSVideoSingleClassifyListModel(SVideoSingleClassifyListModel sVideoSingleClassifyListModel) {
        return sVideoSingleClassifyListModel;
    }

    public SVideoSingleClassifyListModule(SVideoSingleClassifyListContract$View sVideoSingleClassifyListContract$View) {
        this.view = sVideoSingleClassifyListContract$View;
    }

    @FragmentScope
    @Provides
    SVideoSingleClassifyListContract$View provideSVideoSingleClassifyListView() {
        return this.view;
    }
}
