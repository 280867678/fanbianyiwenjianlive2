package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.ReportModule;
import com.seven.movie.lvideo.mvp.contract.ReportContract;
import com.seven.movie.lvideo.mvp.ui.activity.ReportActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ReportModule.class})
@ActivityScope
/* loaded from: classes13.dex */
public interface ReportComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ReportComponent build();

        @BindsInstance
        Builder view(ReportContract.View view);
    }

    void inject(ReportActivity reportActivity);
}
