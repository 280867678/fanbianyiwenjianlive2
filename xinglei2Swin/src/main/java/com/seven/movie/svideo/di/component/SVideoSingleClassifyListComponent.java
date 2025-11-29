package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.di.module.SVideoSingleClassifyListModule;
import com.seven.movie.svideo.mvp.ui.fragment.SVideoSingleClassifyListFragment;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SVideoSingleClassifyListModule.class})
@FragmentScope
public interface SVideoSingleClassifyListComponent {
    void inject(SVideoSingleClassifyListFragment sVideoSingleClassifyListFragment);
}
