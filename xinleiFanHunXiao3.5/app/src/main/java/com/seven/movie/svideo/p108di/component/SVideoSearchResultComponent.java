package com.seven.movie.svideo.p108di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.svideo.mvp.p109ui.fragment.SVideoSearchResultFragment;
import com.seven.movie.svideo.p108di.module.SVideoSearchResultModule;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SVideoSearchResultModule.class})
/* renamed from: com.seven.movie.svideo.di.component.SVideoSearchResultComponent */
/* loaded from: classes4.dex */
public interface SVideoSearchResultComponent {
    void inject(SVideoSearchResultFragment sVideoSearchResultFragment);
}
