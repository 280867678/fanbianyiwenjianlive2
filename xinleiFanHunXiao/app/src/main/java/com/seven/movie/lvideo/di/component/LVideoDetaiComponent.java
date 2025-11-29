package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVideoDetaiModule;
import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoDetaiFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVideoDetaiModule.class})
/* loaded from: classes13.dex */
public interface LVideoDetaiComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoDetaiComponent build();

        @BindsInstance
        Builder view(LVideoDetaiContract.View view);
    }

    void inject(LVideoDetaiFragment lVideoDetaiFragment);
}
