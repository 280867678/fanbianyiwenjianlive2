package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.user.di.module.MyHistoryModule;
import com.seven.movie.user.mvp.contract.MyHistoryContract;
import com.seven.movie.user.mvp.ui.fragment.MyHistoryFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MyHistoryModule.class})
/* loaded from: classes5.dex */
public interface MyHistoryComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyHistoryComponent build();

        @BindsInstance
        Builder view(MyHistoryContract.View view);
    }

    void inject(MyHistoryFragment myHistoryFragment);
}
