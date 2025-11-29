package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.FriendListContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.FriendListFragment;
import com.seven.movie.lvideo.p092di.module.FriendListModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {FriendListModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.FriendListComponent */
/* loaded from: classes13.dex */
public interface FriendListComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.FriendListComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        FriendListComponent build();

        @BindsInstance
        Builder view(FriendListContract.View view);
    }

    void inject(FriendListFragment friendListFragment);
}
