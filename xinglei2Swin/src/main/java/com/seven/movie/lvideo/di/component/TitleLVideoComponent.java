package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.TitleLVideoModule;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract$View;
import com.seven.movie.lvideo.mvp.ui.activity.TitleLVideoActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {TitleLVideoModule.class})
@FragmentScope
public interface TitleLVideoComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        TitleLVideoComponent build();

        @BindsInstance
        Builder view(TitleLVideoContract$View titleLVideoContract$View);
    }

    void inject(TitleLVideoActivity titleLVideoActivity);
}
