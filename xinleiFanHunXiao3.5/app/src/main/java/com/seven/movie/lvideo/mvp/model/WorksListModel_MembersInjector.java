package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class WorksListModel_MembersInjector implements MembersInjector<WorksListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public WorksListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<WorksListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new WorksListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(WorksListModel worksListModel) {
        HBaseModel_MembersInjector.injectMGson(worksListModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(worksListModel, this.mApplicationProvider.get());
    }
}
