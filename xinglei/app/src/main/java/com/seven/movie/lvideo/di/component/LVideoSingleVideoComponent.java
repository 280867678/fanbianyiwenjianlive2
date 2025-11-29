package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVideoSingleVideoModule;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoSingleVideoFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVideoSingleVideoModule.class})
/* loaded from: classes13.dex */
public interface LVideoSingleVideoComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoSingleVideoComponent build();

        @BindsInstance
        Builder view(LVideoSingleVideoContract.View view);
    }

    void inject(LVideoSingleVideoFragment lVideoSingleVideoFragment);
}
