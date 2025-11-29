package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.HotTopListContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.HotTopListFragment;
import com.seven.movie.lvideo.p092di.module.HotTopListModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {HotTopListModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.HotTopListComponent */
/* loaded from: classes14.dex */
public interface HotTopListComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.HotTopListComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        HotTopListComponent build();

        @BindsInstance
        Builder view(HotTopListContract.View view);
    }

    void inject(HotTopListFragment hotTopListFragment);
}
