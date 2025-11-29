package com.seven.movie.actress.p058di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressClassifyFragment;
import com.seven.movie.actress.p058di.module.ActressClassifyModule;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ActressClassifyModule.class})
/* renamed from: com.seven.movie.actress.di.component.ActressClassifyComponent */
/* loaded from: classes7.dex */
public interface ActressClassifyComponent {
    void inject(ActressClassifyFragment actressClassifyFragment);
}
