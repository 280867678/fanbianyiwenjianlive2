package com.seven.movie.search.p100di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract;
import com.seven.movie.search.mvp.p101ui.fragment.AVSearchFilterFragment;
import com.seven.movie.search.p100di.module.AVSearchFilterModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {AVSearchFilterModule.class})
/* renamed from: com.seven.movie.search.di.component.AVSearchFilterComponent */
/* loaded from: classes3.dex */
public interface AVSearchFilterComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.search.di.component.AVSearchFilterComponent$Builder */
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AVSearchFilterComponent build();

        @BindsInstance
        Builder view(AVSearchFilterContract.View view);
    }

    void inject(AVSearchFilterFragment aVSearchFilterFragment);
}
