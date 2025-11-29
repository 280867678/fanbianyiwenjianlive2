package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.user.mvp.contract.MyHistoryContract;
import com.seven.movie.user.mvp.p113ui.fragment.MyHistoryFragment;
import com.seven.movie.user.p112di.module.MyHistoryModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MyHistoryModule.class})
/* renamed from: com.seven.movie.user.di.component.MyHistoryComponent */
/* loaded from: classes6.dex */
public interface MyHistoryComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.MyHistoryComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyHistoryComponent build();

        @BindsInstance
        Builder view(MyHistoryContract.View view);
    }

    void inject(MyHistoryFragment myHistoryFragment);
}
