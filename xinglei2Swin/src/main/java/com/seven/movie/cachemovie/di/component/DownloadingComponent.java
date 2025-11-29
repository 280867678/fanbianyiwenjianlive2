package com.seven.movie.cachemovie.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.cachemovie.di.module.DownloadingModule;
import com.seven.movie.cachemovie.mvp.contract.DownloadingContract$View;
import com.seven.movie.cachemovie.mvp.ui.fragment.DownloadingFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {DownloadingModule.class})
@FragmentScope
public interface DownloadingComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        DownloadingComponent build();

        @BindsInstance
        Builder view(DownloadingContract$View downloadingContract$View);
    }

    void inject(DownloadingFragment downloadingFragment);
}
