package com.seven.movie.content.p074di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.content.mvp.contract.VideoCollectContract;
import com.seven.movie.content.mvp.p075ui.fragment.VideoCollectFragment;
import com.seven.movie.content.p074di.module.VideoCollectModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {VideoCollectModule.class})
/* renamed from: com.seven.movie.content.di.component.VideoCollectComponent */
/* loaded from: classes11.dex */
public interface VideoCollectComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.content.di.component.VideoCollectComponent$Builder */
    /* loaded from: classes11.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        VideoCollectComponent build();

        @BindsInstance
        Builder view(VideoCollectContract.View view);
    }

    void inject(VideoCollectFragment videoCollectFragment);
}
