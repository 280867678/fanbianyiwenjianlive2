package com.seven.movie.home.p079di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.home.mvp.contract.VideoInfoContract;
import com.seven.movie.home.mvp.p080ui.fragment.VideoInfoFragment;
import com.seven.movie.home.p079di.module.VideoInfoModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {VideoInfoModule.class})
/* renamed from: com.seven.movie.home.di.component.VideoInfoComponent */
/* loaded from: classes11.dex */
public interface VideoInfoComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.home.di.component.VideoInfoComponent$Builder */
    /* loaded from: classes11.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        VideoInfoComponent build();

        @BindsInstance
        Builder view(VideoInfoContract.View view);
    }

    void inject(VideoInfoFragment videoInfoFragment);
}
