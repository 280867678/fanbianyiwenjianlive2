package com.seven.movie.share.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.share.di.module.ShareWebviewModule;
import com.seven.movie.share.mvp.contract.ShareWebviewContract;
import com.seven.movie.share.mvp.ui.fragment.ShareWebviewFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ShareWebviewModule.class})
/* loaded from: classes3.dex */
public interface ShareWebviewComponent {

    @Component.Builder
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ShareWebviewComponent build();

        @BindsInstance
        Builder view(ShareWebviewContract.View view);
    }

    void inject(ShareWebviewFragment shareWebviewFragment);
}
