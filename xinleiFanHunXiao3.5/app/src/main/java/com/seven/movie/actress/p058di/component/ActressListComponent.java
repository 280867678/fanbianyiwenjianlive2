package com.seven.movie.actress.p058di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressListContract;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressListFragment;
import com.seven.movie.actress.p058di.module.ActressListModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ActressListModule.class})
/* renamed from: com.seven.movie.actress.di.component.ActressListComponent */
/* loaded from: classes8.dex */
public interface ActressListComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.actress.di.component.ActressListComponent$Builder */
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ActressListComponent build();

        @BindsInstance
        Builder view(ActressListContract.View view);
    }

    void inject(ActressListFragment actressListFragment);
}
