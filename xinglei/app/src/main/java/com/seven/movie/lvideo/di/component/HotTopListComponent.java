package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.HotTopListModule;
import com.seven.movie.lvideo.mvp.contract.HotTopListContract;
import com.seven.movie.lvideo.mvp.ui.fragment.HotTopListFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {HotTopListModule.class})
/* loaded from: classes13.dex */
public interface HotTopListComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        HotTopListComponent build();

        @BindsInstance
        Builder view(HotTopListContract.View view);
    }

    void inject(HotTopListFragment hotTopListFragment);
}
