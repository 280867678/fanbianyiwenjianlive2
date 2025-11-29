package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.TitleLVideoModule;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract;
import com.seven.movie.lvideo.mvp.ui.activity.TitleLVideoActivity;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {TitleLVideoModule.class})
/* loaded from: classes13.dex */
public interface TitleLVideoComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        TitleLVideoComponent build();

        @BindsInstance
        Builder view(TitleLVideoContract.View view);
    }

    void inject(TitleLVideoActivity titleLVideoActivity);
}
