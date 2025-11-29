package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.FeedBackDetailModule;
import com.seven.movie.user.mvp.ui.fragment.FeedBackDetailFragment;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {FeedBackDetailModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface FeedBackDetailComponent {
    void inject(FeedBackDetailFragment feedBackDetailFragment);
}
