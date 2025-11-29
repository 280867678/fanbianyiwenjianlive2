package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.fragment.SystemMessageFragment;
import com.seven.movie.user.p112di.module.SystemMessageModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SystemMessageModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.SystemMessageComponent */
/* loaded from: classes5.dex */
public interface SystemMessageComponent {
    void inject(SystemMessageFragment systemMessageFragment);
}
