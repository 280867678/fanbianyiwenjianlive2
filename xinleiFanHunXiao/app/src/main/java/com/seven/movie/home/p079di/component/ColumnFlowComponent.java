package com.seven.movie.home.p079di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.home.mvp.contract.ColumnFlowContract;
import com.seven.movie.home.mvp.p080ui.fragment.ColumnFlowFragment;
import com.seven.movie.home.p079di.module.ColumnFlowModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ColumnFlowModule.class})
@ActivityScope
/* renamed from: com.seven.movie.home.di.component.ColumnFlowComponent */
/* loaded from: classes11.dex */
public interface ColumnFlowComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.home.di.component.ColumnFlowComponent$Builder */
    /* loaded from: classes11.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ColumnFlowComponent build();

        @BindsInstance
        Builder view(ColumnFlowContract.View view);
    }

    void inject(ColumnFlowFragment columnFlowFragment);
}
