package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoDetaiFragment;
import com.seven.movie.lvideo.p092di.module.LVideoDetaiModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVideoDetaiModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.LVideoDetaiComponent */
/* loaded from: classes13.dex */
public interface LVideoDetaiComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.LVideoDetaiComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoDetaiComponent build();

        @BindsInstance
        Builder view(LVideoDetaiContract.View view);
    }

    void inject(LVideoDetaiFragment lVideoDetaiFragment);
}
