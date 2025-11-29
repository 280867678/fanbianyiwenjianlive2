package com.seven.movie.svideo.p108di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.svideo.mvp.p109ui.activity.SVideoClassifyListActivity;
import com.seven.movie.svideo.p108di.module.SVideoClassifyListModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SVideoClassifyListModule.class})
@ActivityScope
/* renamed from: com.seven.movie.svideo.di.component.SVideoClassifyListComponent */
/* loaded from: classes4.dex */
public interface SVideoClassifyListComponent {
    void inject(SVideoClassifyListActivity sVideoClassifyListActivity);
}
