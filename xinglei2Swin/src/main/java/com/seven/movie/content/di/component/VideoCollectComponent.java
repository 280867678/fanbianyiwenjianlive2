package com.seven.movie.content.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.content.di.module.VideoCollectModule;
import com.seven.movie.content.mvp.contract.VideoCollectContract$View;
import com.seven.movie.content.mvp.ui.fragment.VideoCollectFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {VideoCollectModule.class})
@FragmentScope
public interface VideoCollectComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        VideoCollectComponent build();

        @BindsInstance
        Builder view(VideoCollectContract$View videoCollectContract$View);
    }

    void inject(VideoCollectFragment videoCollectFragment);
}
