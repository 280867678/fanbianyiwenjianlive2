package com.seven.movie.svideo.p108di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.svideo.mvp.p109ui.fragment.SVideoCollectFragment;
import com.seven.movie.svideo.p108di.module.SVideoCollectModule;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SVideoCollectModule.class})
/* renamed from: com.seven.movie.svideo.di.component.SVideoCollectComponent */
/* loaded from: classes4.dex */
public interface SVideoCollectComponent {
    void inject(SVideoCollectFragment sVideoCollectFragment);
}
