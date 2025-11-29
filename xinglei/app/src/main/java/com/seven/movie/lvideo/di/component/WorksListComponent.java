package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.WorksListModule;
import com.seven.movie.lvideo.mvp.contract.WorksListContract;
import com.seven.movie.lvideo.mvp.ui.fragment.WorksListFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {WorksListModule.class})
/* loaded from: classes13.dex */
public interface WorksListComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WorksListComponent build();

        @BindsInstance
        Builder view(WorksListContract.View view);
    }

    void inject(WorksListFragment worksListFragment);
}
