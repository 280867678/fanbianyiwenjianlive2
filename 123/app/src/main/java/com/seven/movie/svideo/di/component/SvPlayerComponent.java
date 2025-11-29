package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.di.module.SvPlayerModule;
import com.seven.movie.svideo.mvp.contract.SvPlayerContract;
import com.seven.movie.svideo.mvp.ui.fragment.SvPlayerFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SvPlayerModule.class})
/* loaded from: classes4.dex */
public interface SvPlayerComponent {

    @Component.Builder
    /* loaded from: classes4.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SvPlayerComponent build();

        @BindsInstance
        Builder view(SvPlayerContract.View view);
    }

    void inject(SvPlayerFragment svPlayerFragment);
}
