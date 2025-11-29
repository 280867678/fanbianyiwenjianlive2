package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.WorksListNewModule;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract$View;
import com.seven.movie.lvideo.mvp.ui.activity.WorksListNewActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {WorksListNewModule.class})
@FragmentScope
public interface WorksListNewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WorksListNewComponent build();

        @BindsInstance
        Builder view(WorksListNewContract$View worksListNewContract$View);
    }

    void inject(WorksListNewActivity worksListNewActivity);
}
