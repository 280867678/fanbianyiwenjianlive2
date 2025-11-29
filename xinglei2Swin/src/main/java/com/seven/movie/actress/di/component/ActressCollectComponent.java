package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.ActressCollectModule;
import com.seven.movie.actress.mvp.ui.fragment.ActressCollectFragment;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ActressCollectModule.class})
@FragmentScope
public interface ActressCollectComponent {
    void inject(ActressCollectFragment actressCollectFragment);
}
