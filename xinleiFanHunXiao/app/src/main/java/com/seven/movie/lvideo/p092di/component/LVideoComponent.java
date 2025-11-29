package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.LVideoContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoFragment;
import com.seven.movie.lvideo.p092di.module.LVideoModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVideoModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.LVideoComponent */
/* loaded from: classes13.dex */
public interface LVideoComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.LVideoComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoComponent build();

        @BindsInstance
        Builder view(LVideoContract.View view);
    }

    void inject(LVideoFragment lVideoFragment);
}
