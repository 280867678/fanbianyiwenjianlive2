package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract;
import com.seven.movie.lvideo.mvp.p093ui.activity.WorksListNewActivity;
import com.seven.movie.lvideo.p092di.module.WorksListNewModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {WorksListNewModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.WorksListNewComponent */
/* loaded from: classes13.dex */
public interface WorksListNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.WorksListNewComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WorksListNewComponent build();

        @BindsInstance
        Builder view(WorksListNewContract.View view);
    }

    void inject(WorksListNewActivity worksListNewActivity);
}
