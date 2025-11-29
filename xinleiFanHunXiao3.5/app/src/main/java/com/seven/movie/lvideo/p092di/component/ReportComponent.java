package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.lvideo.mvp.contract.ReportContract;
import com.seven.movie.lvideo.mvp.p093ui.activity.ReportActivity;
import com.seven.movie.lvideo.p092di.module.ReportModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ReportModule.class})
@ActivityScope
/* renamed from: com.seven.movie.lvideo.di.component.ReportComponent */
/* loaded from: classes14.dex */
public interface ReportComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.ReportComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ReportComponent build();

        @BindsInstance
        Builder view(ReportContract.View view);
    }

    void inject(ReportActivity reportActivity);
}
