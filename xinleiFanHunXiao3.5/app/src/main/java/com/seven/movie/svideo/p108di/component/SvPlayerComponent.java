package com.seven.movie.svideo.p108di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.svideo.mvp.contract.SvPlayerContract;
import com.seven.movie.svideo.mvp.p109ui.fragment.SvPlayerFragment;
import com.seven.movie.svideo.p108di.module.SvPlayerModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SvPlayerModule.class})
/* renamed from: com.seven.movie.svideo.di.component.SvPlayerComponent */
/* loaded from: classes4.dex */
public interface SvPlayerComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.svideo.di.component.SvPlayerComponent$Builder */
    /* loaded from: classes4.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SvPlayerComponent build();

        @BindsInstance
        Builder view(SvPlayerContract.View view);
    }

    void inject(SvPlayerFragment svPlayerFragment);
}
