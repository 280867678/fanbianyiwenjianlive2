package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.UpInfoFragmentModule;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract;
import com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {UpInfoFragmentModule.class})
/* loaded from: classes13.dex */
public interface UpInfoFragmentComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UpInfoFragmentComponent build();

        @BindsInstance
        Builder view(UpInfoFragmentContract.View view);
    }

    void inject(UpInfoActivity upInfoActivity);
}
