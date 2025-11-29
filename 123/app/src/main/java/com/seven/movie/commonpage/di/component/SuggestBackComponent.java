package com.seven.movie.commonpage.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.commonpage.di.module.SuggestBackModule;
import com.seven.movie.commonpage.mvp.ui.activity.SuggestBackActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SuggestBackModule.class})
@ActivityScope
/* loaded from: classes9.dex */
public interface SuggestBackComponent {
    void inject(SuggestBackActivity suggestBackActivity);
}
