package com.seven.movie.svideo.p108di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.svideo.mvp.p109ui.fragment.SVideoSingleClassifyListFragment;
import com.seven.movie.svideo.p108di.module.SVideoSingleClassifyListModule;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SVideoSingleClassifyListModule.class})
/* renamed from: com.seven.movie.svideo.di.component.SVideoSingleClassifyListComponent */
/* loaded from: classes4.dex */
public interface SVideoSingleClassifyListComponent {
    void inject(SVideoSingleClassifyListFragment sVideoSingleClassifyListFragment);
}
