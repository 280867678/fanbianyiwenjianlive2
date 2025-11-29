package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.fragment.FeedBackDetailFragment;
import com.seven.movie.user.p112di.module.FeedBackDetailModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {FeedBackDetailModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.FeedBackDetailComponent */
/* loaded from: classes6.dex */
public interface FeedBackDetailComponent {
    void inject(FeedBackDetailFragment feedBackDetailFragment);
}
