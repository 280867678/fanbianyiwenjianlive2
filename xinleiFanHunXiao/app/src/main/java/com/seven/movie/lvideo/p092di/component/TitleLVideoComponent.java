package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract;
import com.seven.movie.lvideo.mvp.p093ui.activity.TitleLVideoActivity;
import com.seven.movie.lvideo.p092di.module.TitleLVideoModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {TitleLVideoModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.TitleLVideoComponent */
/* loaded from: classes13.dex */
public interface TitleLVideoComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.TitleLVideoComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        TitleLVideoComponent build();

        @BindsInstance
        Builder view(TitleLVideoContract.View view);
    }

    void inject(TitleLVideoActivity titleLVideoActivity);
}
