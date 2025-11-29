package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.user.di.module.HistoryFragmentModule;
import com.seven.movie.user.mvp.contract.HistoryContract;
import com.seven.movie.user.mvp.ui.fragment.HistoryFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {HistoryFragmentModule.class})
/* loaded from: classes5.dex */
public interface HistoryFragmentComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        HistoryFragmentComponent build();

        @BindsInstance
        Builder view(HistoryContract.View view);
    }

    void inject(HistoryFragment historyFragment);
}
