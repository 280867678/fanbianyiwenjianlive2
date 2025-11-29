package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.LongVideoContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LongVideoFragment;
import com.seven.movie.lvideo.p092di.module.LongVideoModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LongVideoModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.LongVideoComponent */
/* loaded from: classes13.dex */
public interface LongVideoComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.LongVideoComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LongVideoComponent build();

        @BindsInstance
        Builder view(LongVideoContract.View view);
    }

    void inject(LongVideoFragment longVideoFragment);
}
