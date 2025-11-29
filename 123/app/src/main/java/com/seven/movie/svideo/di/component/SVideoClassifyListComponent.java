package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.svideo.di.module.SVideoClassifyListModule;
import com.seven.movie.svideo.mvp.ui.activity.SVideoClassifyListActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SVideoClassifyListModule.class})
@ActivityScope
/* loaded from: classes4.dex */
public interface SVideoClassifyListComponent {
    void inject(SVideoClassifyListActivity sVideoClassifyListActivity);
}
