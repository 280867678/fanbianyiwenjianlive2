package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoInfoListFragment;
import com.seven.movie.lvideo.p092di.module.LVideoInfoListModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVideoInfoListModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.LVideoInfoListComponent */
/* loaded from: classes13.dex */
public interface LVideoInfoListComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.LVideoInfoListComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoInfoListComponent build();

        @BindsInstance
        Builder view(LVideoInfoListContract.View view);
    }

    void inject(LVideoInfoListFragment lVideoInfoListFragment);
}
