package com.seven.movie.share.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class ShareWebviewModel_MembersInjector implements MembersInjector<ShareWebviewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ShareWebviewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ShareWebviewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ShareWebviewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ShareWebviewModel shareWebviewModel) {
        HBaseModel_MembersInjector.injectMGson(shareWebviewModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(shareWebviewModel, this.mApplicationProvider.get());
    }
}
