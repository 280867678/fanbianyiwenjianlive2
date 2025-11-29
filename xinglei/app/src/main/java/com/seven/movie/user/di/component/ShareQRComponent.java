package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.ShareQRModule;
import com.seven.movie.user.mvp.ui.activity.ShareQRActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ShareQRModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface ShareQRComponent {
    void inject(ShareQRActivity shareQRActivity);
}
