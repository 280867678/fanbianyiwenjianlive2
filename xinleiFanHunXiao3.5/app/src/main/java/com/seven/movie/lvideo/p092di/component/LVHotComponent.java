package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.LVHotContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVHotFragment;
import com.seven.movie.lvideo.p092di.module.LVHotModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVHotModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.LVHotComponent */
/* loaded from: classes14.dex */
public interface LVHotComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.LVHotComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVHotComponent build();

        @BindsInstance
        Builder view(LVHotContract.View view);
    }

    void inject(LVHotFragment lVHotFragment);
}
