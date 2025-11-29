package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.home.di.module.VideoInfoModule;
import com.seven.movie.home.mvp.contract.VideoInfoContract$View;
import com.seven.movie.home.mvp.ui.fragment.VideoInfoFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {VideoInfoModule.class})
@FragmentScope
public interface VideoInfoComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        VideoInfoComponent build();

        @BindsInstance
        Builder view(VideoInfoContract$View videoInfoContract$View);
    }

    void inject(VideoInfoFragment videoInfoFragment);
}
