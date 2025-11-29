package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.WorksListModule;
import com.seven.movie.lvideo.mvp.contract.WorksListContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.WorksListFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {WorksListModule.class})
@FragmentScope
public interface WorksListComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WorksListComponent build();

        @BindsInstance
        Builder view(WorksListContract$View worksListContract$View);
    }

    void inject(WorksListFragment worksListFragment);
}
