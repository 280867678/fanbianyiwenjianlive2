package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract;
import com.seven.movie.lvideo.mvp.p093ui.activity.UploadLAreaActivity;
import com.seven.movie.lvideo.p092di.module.UploadLAreaModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {UploadLAreaModule.class})
@ActivityScope
/* renamed from: com.seven.movie.lvideo.di.component.UploadLAreaComponent */
/* loaded from: classes13.dex */
public interface UploadLAreaComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.UploadLAreaComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UploadLAreaComponent build();

        @BindsInstance
        Builder view(UploadLAreaContract.View view);
    }

    void inject(UploadLAreaActivity uploadLAreaActivity);
}
