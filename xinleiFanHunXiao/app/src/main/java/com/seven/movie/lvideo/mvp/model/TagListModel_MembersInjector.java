package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class TagListModel_MembersInjector implements MembersInjector<TagListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public TagListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<TagListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new TagListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(TagListModel tagListModel) {
        HBaseModel_MembersInjector.injectMGson(tagListModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(tagListModel, this.mApplicationProvider.get());
    }
}
