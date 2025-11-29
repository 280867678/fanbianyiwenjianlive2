package com.seven.movie.cachemovie.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.cachemovie.di.module.DownloadedModule;
import com.seven.movie.cachemovie.mvp.contract.DownloadedContract;
import com.seven.movie.cachemovie.mvp.ui.fragment.DownloadedFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {DownloadedModule.class})
/* loaded from: classes8.dex */
public interface DownloadedComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        DownloadedComponent build();

        @BindsInstance
        Builder view(DownloadedContract.View view);
    }

    void inject(DownloadedFragment downloadedFragment);
}
