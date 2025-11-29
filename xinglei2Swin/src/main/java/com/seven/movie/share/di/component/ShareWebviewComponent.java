package com.seven.movie.share.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.share.di.module.ShareWebviewModule;
import com.seven.movie.share.mvp.contract.ShareWebviewContract.View;
import com.seven.movie.share.mvp.ui.fragment.ShareWebviewFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ShareWebviewModule.class})
@FragmentScope
public interface ShareWebviewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ShareWebviewComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(ShareWebviewFragment shareWebviewFragment);
}
