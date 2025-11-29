package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.home.di.module.VideoInfoModule;
import com.seven.movie.home.mvp.contract.VideoInfoContract;
import com.seven.movie.home.mvp.ui.fragment.VideoInfoFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {VideoInfoModule.class})
/* loaded from: classes11.dex */
public interface VideoInfoComponent {

    @Component.Builder
    /* loaded from: classes11.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        VideoInfoComponent build();

        @BindsInstance
        Builder view(VideoInfoContract.View view);
    }

    void inject(VideoInfoFragment videoInfoFragment);
}
