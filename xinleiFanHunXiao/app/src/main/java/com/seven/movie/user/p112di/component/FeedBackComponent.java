package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.fragment.FeedBackFragment;
import com.seven.movie.user.p112di.module.FeedBackModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {FeedBackModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.FeedBackComponent */
/* loaded from: classes5.dex */
public interface FeedBackComponent {
    void inject(FeedBackFragment feedBackFragment);
}
