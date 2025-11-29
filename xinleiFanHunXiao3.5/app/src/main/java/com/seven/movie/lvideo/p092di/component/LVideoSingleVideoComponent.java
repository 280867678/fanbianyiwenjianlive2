package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoSingleVideoFragment;
import com.seven.movie.lvideo.p092di.module.LVideoSingleVideoModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVideoSingleVideoModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.LVideoSingleVideoComponent */
/* loaded from: classes14.dex */
public interface LVideoSingleVideoComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.LVideoSingleVideoComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoSingleVideoComponent build();

        @BindsInstance
        Builder view(LVideoSingleVideoContract.View view);
    }

    void inject(LVideoSingleVideoFragment lVideoSingleVideoFragment);
}
