package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVHotModule;
import com.seven.movie.lvideo.mvp.contract.LVHotContract;
import com.seven.movie.lvideo.mvp.ui.fragment.LVHotFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVHotModule.class})
/* loaded from: classes13.dex */
public interface LVHotComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVHotComponent build();

        @BindsInstance
        Builder view(LVHotContract.View view);
    }

    void inject(LVHotFragment lVHotFragment);
}
