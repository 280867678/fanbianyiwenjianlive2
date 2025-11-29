package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.ReportModule;
import com.seven.movie.lvideo.mvp.contract.ReportContract$View;
import com.seven.movie.lvideo.mvp.ui.activity.ReportActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {ReportModule.class})
public interface ReportComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ReportComponent build();

        @BindsInstance
        Builder view(ReportContract$View reportContract$View);
    }

    void inject(ReportActivity reportActivity);
}
