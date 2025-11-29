package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.activity.ShareQRActivity;
import com.seven.movie.user.p112di.module.ShareQRModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ShareQRModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.ShareQRComponent */
/* loaded from: classes5.dex */
public interface ShareQRComponent {
    void inject(ShareQRActivity shareQRActivity);
}
