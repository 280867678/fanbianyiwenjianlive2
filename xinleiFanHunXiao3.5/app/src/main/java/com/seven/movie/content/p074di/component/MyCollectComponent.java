package com.seven.movie.content.p074di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.content.mvp.contract.MyCollectContract;
import com.seven.movie.content.mvp.p075ui.fragment.MyCollectFragment;
import com.seven.movie.content.p074di.module.MyCollectModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MyCollectModule.class})
/* renamed from: com.seven.movie.content.di.component.MyCollectComponent */
/* loaded from: classes11.dex */
public interface MyCollectComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.content.di.component.MyCollectComponent$Builder */
    /* loaded from: classes11.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyCollectComponent build();

        @BindsInstance
        Builder view(MyCollectContract.View view);
    }

    void inject(MyCollectFragment myCollectFragment);
}
