package com.seven.movie.actress.p058di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressCollectFragment;
import com.seven.movie.actress.p058di.module.ActressCollectModule;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ActressCollectModule.class})
/* renamed from: com.seven.movie.actress.di.component.ActressCollectComponent */
/* loaded from: classes8.dex */
public interface ActressCollectComponent {
    void inject(ActressCollectFragment actressCollectFragment);
}
