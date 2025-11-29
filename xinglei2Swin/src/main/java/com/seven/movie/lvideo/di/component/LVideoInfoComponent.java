package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVideoInfoModule;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract$View;
import com.seven.movie.lvideo.mvp.ui.activity.LVideoInfoActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVideoInfoModule.class})
@FragmentScope
public interface LVideoInfoComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoInfoComponent build();

        @BindsInstance
        Builder view(LVideoInfoContract$View lVideoInfoContract$View);
    }

    void inject(LVideoInfoActivity lVideoInfoActivity);
}
