package com.seven.movie.actress.p058di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressInfoContract;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressInfoFragment;
import com.seven.movie.actress.p058di.module.ActressInfoModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ActressInfoModule.class})
/* renamed from: com.seven.movie.actress.di.component.ActressInfoComponent */
/* loaded from: classes8.dex */
public interface ActressInfoComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.actress.di.component.ActressInfoComponent$Builder */
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ActressInfoComponent build();

        @BindsInstance
        Builder view(ActressInfoContract.View view);
    }

    void inject(ActressInfoFragment actressInfoFragment);
}
