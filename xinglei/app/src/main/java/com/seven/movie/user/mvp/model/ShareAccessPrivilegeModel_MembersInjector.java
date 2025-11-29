package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ShareAccessPrivilegeModel_MembersInjector implements MembersInjector<ShareAccessPrivilegeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ShareAccessPrivilegeModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ShareAccessPrivilegeModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ShareAccessPrivilegeModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ShareAccessPrivilegeModel shareAccessPrivilegeModel) {
        HBaseModel_MembersInjector.injectMGson(shareAccessPrivilegeModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(shareAccessPrivilegeModel, this.mApplicationProvider.get());
    }
}
