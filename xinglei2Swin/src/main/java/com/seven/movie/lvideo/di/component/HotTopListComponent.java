package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.HotTopListModule;
import com.seven.movie.lvideo.mvp.contract.HotTopListContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.HotTopListFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {HotTopListModule.class})
@FragmentScope
public interface HotTopListComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        HotTopListComponent build();

        @BindsInstance
        Builder view(HotTopListContract$View hotTopListContract$View);
    }

    void inject(HotTopListFragment hotTopListFragment);
}
