package com.seven.movie.cachemovie.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.cachemovie.di.module.DownloadedModule;
import com.seven.movie.cachemovie.mvp.contract.DownloadedContract$View;
import com.seven.movie.cachemovie.mvp.ui.fragment.DownloadedFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {DownloadedModule.class})
@FragmentScope
public interface DownloadedComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        DownloadedComponent build();

        @BindsInstance
        Builder view(DownloadedContract$View downloadedContract$View);
    }

    void inject(DownloadedFragment downloadedFragment);
}
