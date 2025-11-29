package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.di.module.SVideoCollectModule;
import com.seven.movie.svideo.mvp.ui.fragment.SVideoCollectFragment;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SVideoCollectModule.class})
@FragmentScope
public interface SVideoCollectComponent {
    void inject(SVideoCollectFragment sVideoCollectFragment);
}
