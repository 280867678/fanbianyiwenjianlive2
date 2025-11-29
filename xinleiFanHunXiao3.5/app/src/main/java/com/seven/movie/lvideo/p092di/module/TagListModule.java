package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.TagListContract;
import com.seven.movie.lvideo.mvp.model.TagListModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.TagListModule */
/* loaded from: classes14.dex */
public abstract class TagListModule {
    @Binds
    abstract TagListContract.Model bindTagListModel(TagListModel tagListModel);
}
