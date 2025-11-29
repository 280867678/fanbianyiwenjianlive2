package com.seven.movie.cachemovie.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.cachemovie.di.module.DownloadingModule;
import com.seven.movie.cachemovie.mvp.contract.DownloadingContract;
import com.seven.movie.cachemovie.mvp.ui.fragment.DownloadingFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {DownloadingModule.class})
/* loaded from: classes8.dex */
public interface DownloadingComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        DownloadingComponent build();

        @BindsInstance
        Builder view(DownloadingContract.View view);
    }

    void inject(DownloadingFragment downloadingFragment);
}
