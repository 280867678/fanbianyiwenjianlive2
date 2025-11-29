package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.user.mvp.contract.HistoryContract;
import com.seven.movie.user.mvp.p113ui.fragment.HistoryFragment;
import com.seven.movie.user.p112di.module.HistoryFragmentModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {HistoryFragmentModule.class})
/* renamed from: com.seven.movie.user.di.component.HistoryFragmentComponent */
/* loaded from: classes5.dex */
public interface HistoryFragmentComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.HistoryFragmentComponent$Builder */
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        HistoryFragmentComponent build();

        @BindsInstance
        Builder view(HistoryContract.View view);
    }

    void inject(HistoryFragment historyFragment);
}
