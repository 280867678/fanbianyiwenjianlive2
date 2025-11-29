package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.TagListModule;
import com.seven.movie.lvideo.mvp.contract.TagListContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.TagListFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {TagListModule.class})
@FragmentScope
public interface TagListComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        TagListComponent build();

        @BindsInstance
        Builder view(TagListContract$View tagListContract$View);
    }

    void inject(TagListFragment tagListFragment);
}
