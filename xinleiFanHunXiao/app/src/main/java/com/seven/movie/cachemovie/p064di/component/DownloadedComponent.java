package com.seven.movie.cachemovie.p064di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.cachemovie.mvp.contract.DownloadedContract;
import com.seven.movie.cachemovie.mvp.p065ui.fragment.DownloadedFragment;
import com.seven.movie.cachemovie.p064di.module.DownloadedModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {DownloadedModule.class})
/* renamed from: com.seven.movie.cachemovie.di.component.DownloadedComponent */
/* loaded from: classes8.dex */
public interface DownloadedComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.cachemovie.di.component.DownloadedComponent$Builder */
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        DownloadedComponent build();

        @BindsInstance
        Builder view(DownloadedContract.View view);
    }

    void inject(DownloadedFragment downloadedFragment);
}
