package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.WorksListNewModule;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract;
import com.seven.movie.lvideo.mvp.ui.activity.WorksListNewActivity;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {WorksListNewModule.class})
/* loaded from: classes13.dex */
public interface WorksListNewComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WorksListNewComponent build();

        @BindsInstance
        Builder view(WorksListNewContract.View view);
    }

    void inject(WorksListNewActivity worksListNewActivity);
}
