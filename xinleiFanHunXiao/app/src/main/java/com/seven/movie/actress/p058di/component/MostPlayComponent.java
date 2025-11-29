package com.seven.movie.actress.p058di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.MostPlayContract;
import com.seven.movie.actress.mvp.p059ui.fragment.MostPlayFragment;
import com.seven.movie.actress.p058di.module.MostPlayModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MostPlayModule.class})
/* renamed from: com.seven.movie.actress.di.component.MostPlayComponent */
/* loaded from: classes7.dex */
public interface MostPlayComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.actress.di.component.MostPlayComponent$Builder */
    /* loaded from: classes7.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MostPlayComponent build();

        @BindsInstance
        Builder view(MostPlayContract.View view);
    }

    void inject(MostPlayFragment mostPlayFragment);
}
