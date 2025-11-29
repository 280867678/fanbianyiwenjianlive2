package com.seven.movie.cachemovie.p064di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.cachemovie.mvp.p065ui.activity.MyCacheActivity;
import com.seven.movie.cachemovie.p064di.module.MyCacheModule;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MyCacheModule.class})
/* renamed from: com.seven.movie.cachemovie.di.component.MyCacheComponent */
/* loaded from: classes8.dex */
public interface MyCacheComponent {
    void inject(MyCacheActivity myCacheActivity);
}
