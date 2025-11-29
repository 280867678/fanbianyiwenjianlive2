package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.UploadLAreaModule;
import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract$View;
import com.seven.movie.lvideo.mvp.ui.activity.UploadLAreaActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {UploadLAreaModule.class})
public interface UploadLAreaComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UploadLAreaComponent build();

        @BindsInstance
        Builder view(UploadLAreaContract$View uploadLAreaContract$View);
    }

    void inject(UploadLAreaActivity uploadLAreaActivity);
}
