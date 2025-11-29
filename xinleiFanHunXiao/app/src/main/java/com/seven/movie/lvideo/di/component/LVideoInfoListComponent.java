package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVideoInfoListModule;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoInfoListFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVideoInfoListModule.class})
/* loaded from: classes13.dex */
public interface LVideoInfoListComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoInfoListComponent build();

        @BindsInstance
        Builder view(LVideoInfoListContract.View view);
    }

    void inject(LVideoInfoListFragment lVideoInfoListFragment);
}
