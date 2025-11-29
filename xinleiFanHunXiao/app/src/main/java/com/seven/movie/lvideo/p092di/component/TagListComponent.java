package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.TagListContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.TagListFragment;
import com.seven.movie.lvideo.p092di.module.TagListModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {TagListModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.TagListComponent */
/* loaded from: classes13.dex */
public interface TagListComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.TagListComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        TagListComponent build();

        @BindsInstance
        Builder view(TagListContract.View view);
    }

    void inject(TagListFragment tagListFragment);
}
