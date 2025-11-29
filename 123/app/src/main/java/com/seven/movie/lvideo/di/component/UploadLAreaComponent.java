package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.UploadLAreaModule;
import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract;
import com.seven.movie.lvideo.mvp.ui.activity.UploadLAreaActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {UploadLAreaModule.class})
@ActivityScope
/* loaded from: classes13.dex */
public interface UploadLAreaComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UploadLAreaComponent build();

        @BindsInstance
        Builder view(UploadLAreaContract.View view);
    }

    void inject(UploadLAreaActivity uploadLAreaActivity);
}
