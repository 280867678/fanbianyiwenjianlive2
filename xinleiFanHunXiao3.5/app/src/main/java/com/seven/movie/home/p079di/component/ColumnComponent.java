package com.seven.movie.home.p079di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.home.mvp.contract.ColumnContract;
import com.seven.movie.home.mvp.p080ui.fragment.ColumnFragment;
import com.seven.movie.home.p079di.module.ColumnModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ColumnModule.class})
/* renamed from: com.seven.movie.home.di.component.ColumnComponent */
/* loaded from: classes12.dex */
public interface ColumnComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.home.di.component.ColumnComponent$Builder */
    /* loaded from: classes12.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ColumnComponent build();

        @BindsInstance
        Builder view(ColumnContract.View view);
    }

    void inject(ColumnFragment columnFragment);
}
