package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.LVHotTopModule;
import com.seven.movie.lvideo.mvp.contract.LVHotTopContract$View;
import com.seven.movie.lvideo.mvp.ui.activity.LVHotTopActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {LVHotTopModule.class})
public interface LVHotTopComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVHotTopComponent build();

        @BindsInstance
        Builder view(LVHotTopContract$View lVHotTopContract$View);
    }

    void inject(LVHotTopActivity lVHotTopActivity);
}
