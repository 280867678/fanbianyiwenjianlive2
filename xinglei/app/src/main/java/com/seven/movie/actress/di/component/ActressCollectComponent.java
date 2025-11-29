package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.ActressCollectModule;
import com.seven.movie.actress.mvp.ui.fragment.ActressCollectFragment;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ActressCollectModule.class})
/* loaded from: classes7.dex */
public interface ActressCollectComponent {
    void inject(ActressCollectFragment actressCollectFragment);
}
