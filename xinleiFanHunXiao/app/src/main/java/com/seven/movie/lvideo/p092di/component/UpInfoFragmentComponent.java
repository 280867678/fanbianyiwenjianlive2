package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract;
import com.seven.movie.lvideo.mvp.p093ui.activity.UpInfoActivity;
import com.seven.movie.lvideo.p092di.module.UpInfoFragmentModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {UpInfoFragmentModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.UpInfoFragmentComponent */
/* loaded from: classes13.dex */
public interface UpInfoFragmentComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.UpInfoFragmentComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UpInfoFragmentComponent build();

        @BindsInstance
        Builder view(UpInfoFragmentContract.View view);
    }

    void inject(UpInfoActivity upInfoActivity);
}
