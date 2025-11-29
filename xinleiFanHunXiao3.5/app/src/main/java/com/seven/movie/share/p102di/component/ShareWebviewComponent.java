package com.seven.movie.share.p102di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.share.mvp.contract.ShareWebviewContract;
import com.seven.movie.share.mvp.p103ui.fragment.ShareWebviewFragment;
import com.seven.movie.share.p102di.module.ShareWebviewModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ShareWebviewModule.class})
/* renamed from: com.seven.movie.share.di.component.ShareWebviewComponent */
/* loaded from: classes3.dex */
public interface ShareWebviewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.share.di.component.ShareWebviewComponent$Builder */
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ShareWebviewComponent build();

        @BindsInstance
        Builder view(ShareWebviewContract.View view);
    }

    void inject(ShareWebviewFragment shareWebviewFragment);
}
