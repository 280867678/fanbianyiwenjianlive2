package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class GroupMoreFlowModel_MembersInjector implements MembersInjector<GroupMoreFlowModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public GroupMoreFlowModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<GroupMoreFlowModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new GroupMoreFlowModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(GroupMoreFlowModel groupMoreFlowModel) {
        HBaseModel_MembersInjector.injectMGson(groupMoreFlowModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(groupMoreFlowModel, this.mApplicationProvider.get());
    }
}
