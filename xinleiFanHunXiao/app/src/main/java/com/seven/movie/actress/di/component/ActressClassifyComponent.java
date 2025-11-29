package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.ActressClassifyModule;
import com.seven.movie.actress.mvp.ui.fragment.ActressClassifyFragment;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ActressClassifyModule.class})
/* loaded from: classes7.dex */
public interface ActressClassifyComponent {
    void inject(ActressClassifyFragment actressClassifyFragment);
}
