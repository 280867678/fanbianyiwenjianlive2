package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.di.module.SVideoSearchResultModule;
import com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchResultFragment;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SVideoSearchResultModule.class})
/* loaded from: classes4.dex */
public interface SVideoSearchResultComponent {
    void inject(SVideoSearchResultFragment sVideoSearchResultFragment);
}
