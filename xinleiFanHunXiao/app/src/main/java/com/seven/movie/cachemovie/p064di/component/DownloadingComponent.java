package com.seven.movie.cachemovie.p064di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.cachemovie.mvp.contract.DownloadingContract;
import com.seven.movie.cachemovie.mvp.p065ui.fragment.DownloadingFragment;
import com.seven.movie.cachemovie.p064di.module.DownloadingModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {DownloadingModule.class})
/* renamed from: com.seven.movie.cachemovie.di.component.DownloadingComponent */
/* loaded from: classes8.dex */
public interface DownloadingComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.cachemovie.di.component.DownloadingComponent$Builder */
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        DownloadingComponent build();

        @BindsInstance
        Builder view(DownloadingContract.View view);
    }

    void inject(DownloadingFragment downloadingFragment);
}
