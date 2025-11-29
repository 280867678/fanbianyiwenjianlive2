package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.ActressInfoModule;
import com.seven.movie.actress.mvp.contract.ActressInfoContract;
import com.seven.movie.actress.mvp.ui.fragment.ActressInfoFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ActressInfoModule.class})
/* loaded from: classes7.dex */
public interface ActressInfoComponent {

    @Component.Builder
    /* loaded from: classes7.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ActressInfoComponent build();

        @BindsInstance
        Builder view(ActressInfoContract.View view);
    }

    void inject(ActressInfoFragment actressInfoFragment);
}
