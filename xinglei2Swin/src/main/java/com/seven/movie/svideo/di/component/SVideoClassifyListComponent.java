package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.svideo.di.module.SVideoClassifyListModule;
import com.seven.movie.svideo.mvp.ui.activity.SVideoClassifyListActivity;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {SVideoClassifyListModule.class})
public interface SVideoClassifyListComponent {
    void inject(SVideoClassifyListActivity sVideoClassifyListActivity);
}
