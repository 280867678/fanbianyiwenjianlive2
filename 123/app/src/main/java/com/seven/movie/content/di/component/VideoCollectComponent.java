package com.seven.movie.content.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.content.di.module.VideoCollectModule;
import com.seven.movie.content.mvp.contract.VideoCollectContract;
import com.seven.movie.content.mvp.ui.fragment.VideoCollectFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {VideoCollectModule.class})
/* loaded from: classes10.dex */
public interface VideoCollectComponent {

    @Component.Builder
    /* loaded from: classes10.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        VideoCollectComponent build();

        @BindsInstance
        Builder view(VideoCollectContract.View view);
    }

    void inject(VideoCollectFragment videoCollectFragment);
}
