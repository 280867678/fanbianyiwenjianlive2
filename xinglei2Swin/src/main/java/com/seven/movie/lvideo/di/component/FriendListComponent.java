package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.FriendListModule;
import com.seven.movie.lvideo.mvp.contract.FriendListContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.FriendListFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {FriendListModule.class})
@FragmentScope
public interface FriendListComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        FriendListComponent build();

        @BindsInstance
        Builder view(FriendListContract$View friendListContract$View);
    }

    void inject(FriendListFragment friendListFragment);
}
