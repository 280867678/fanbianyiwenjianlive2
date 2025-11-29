package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.SystemMessageModule;
import com.seven.movie.user.mvp.ui.fragment.SystemMessageFragment;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SystemMessageModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface SystemMessageComponent {
    void inject(SystemMessageFragment systemMessageFragment);
}
