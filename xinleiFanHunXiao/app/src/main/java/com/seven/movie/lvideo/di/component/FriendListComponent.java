package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.FriendListModule;
import com.seven.movie.lvideo.mvp.contract.FriendListContract;
import com.seven.movie.lvideo.mvp.ui.fragment.FriendListFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {FriendListModule.class})
/* loaded from: classes13.dex */
public interface FriendListComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        FriendListComponent build();

        @BindsInstance
        Builder view(FriendListContract.View view);
    }

    void inject(FriendListFragment friendListFragment);
}
