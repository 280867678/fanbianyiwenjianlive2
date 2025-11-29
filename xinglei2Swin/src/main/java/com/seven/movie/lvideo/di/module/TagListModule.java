package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.TagListContract$Model;
import com.seven.movie.lvideo.mvp.model.TagListModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class TagListModule {
    @Binds
    abstract TagListContract$Model bindTagListModel(TagListModel tagListModel);
}
