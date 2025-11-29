package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.MostPlayModule;
import com.seven.movie.actress.mvp.contract.MostPlayContract;
import com.seven.movie.actress.mvp.ui.fragment.MostPlayFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MostPlayModule.class})
/* loaded from: classes7.dex */
public interface MostPlayComponent {

    @Component.Builder
    /* loaded from: classes7.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MostPlayComponent build();

        @BindsInstance
        Builder view(MostPlayContract.View view);
    }

    void inject(MostPlayFragment mostPlayFragment);
}
