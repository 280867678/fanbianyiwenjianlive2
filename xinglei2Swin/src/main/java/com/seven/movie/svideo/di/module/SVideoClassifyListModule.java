package com.seven.movie.svideo.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.svideo.mvp.contract.SVideoClassifyListContract$Model;
import com.seven.movie.svideo.mvp.contract.SVideoClassifyListContract$View;
import com.seven.movie.svideo.mvp.model.SVideoClassifyListModel;
import dagger.Module;
import dagger.Provides;

@Module
public class SVideoClassifyListModule {
    private SVideoClassifyListContract$View view;

    @ActivityScope
    @Provides
    SVideoClassifyListContract$Model provideSVideoClassifyListModel(SVideoClassifyListModel sVideoClassifyListModel) {
        return sVideoClassifyListModel;
    }

    public SVideoClassifyListModule(SVideoClassifyListContract$View sVideoClassifyListContract$View) {
        this.view = sVideoClassifyListContract$View;
    }

    @ActivityScope
    @Provides
    SVideoClassifyListContract$View provideSVideoClassifyListView() {
        return this.view;
    }
}
