package com.seven.movie.cachemovie.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.cachemovie.di.module.MyCacheModule;
import com.seven.movie.cachemovie.mvp.ui.activity.MyCacheActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MyCacheModule.class})
@FragmentScope
public interface MyCacheComponent {
    void inject(MyCacheActivity myCacheActivity);
}
