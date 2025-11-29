package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.WorksListContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.WorksListFragment;
import com.seven.movie.lvideo.p092di.module.WorksListModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {WorksListModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.WorksListComponent */
/* loaded from: classes14.dex */
public interface WorksListComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.WorksListComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WorksListComponent build();

        @BindsInstance
        Builder view(WorksListContract.View view);
    }

    void inject(WorksListFragment worksListFragment);
}
