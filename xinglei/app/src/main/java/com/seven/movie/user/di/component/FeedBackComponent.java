package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.FeedBackModule;
import com.seven.movie.user.mvp.ui.fragment.FeedBackFragment;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {FeedBackModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface FeedBackComponent {
    void inject(FeedBackFragment feedBackFragment);
}
