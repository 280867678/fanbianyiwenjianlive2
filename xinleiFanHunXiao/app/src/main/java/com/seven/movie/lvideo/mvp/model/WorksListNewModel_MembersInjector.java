package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class WorksListNewModel_MembersInjector implements MembersInjector<WorksListNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public WorksListNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<WorksListNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new WorksListNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(WorksListNewModel worksListNewModel) {
        HBaseModel_MembersInjector.injectMGson(worksListNewModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(worksListNewModel, this.mApplicationProvider.get());
    }
}
