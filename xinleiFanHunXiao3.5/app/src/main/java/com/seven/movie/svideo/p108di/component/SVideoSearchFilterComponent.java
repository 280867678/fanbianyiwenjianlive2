package com.seven.movie.svideo.p108di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract;
import com.seven.movie.svideo.mvp.p109ui.fragment.SVideoSearchFilterFragment;
import com.seven.movie.svideo.p108di.module.SVideoSearchFilterModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SVideoSearchFilterModule.class})
/* renamed from: com.seven.movie.svideo.di.component.SVideoSearchFilterComponent */
/* loaded from: classes4.dex */
public interface SVideoSearchFilterComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.svideo.di.component.SVideoSearchFilterComponent$Builder */
    /* loaded from: classes4.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SVideoSearchFilterComponent build();

        @BindsInstance
        Builder view(SVideoSearchFilterContract.View view);
    }

    void inject(SVideoSearchFilterFragment sVideoSearchFilterFragment);
}
