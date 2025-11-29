package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class PromoteFriendNewModel_MembersInjector implements MembersInjector<PromoteFriendNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public PromoteFriendNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<PromoteFriendNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new PromoteFriendNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(PromoteFriendNewModel promoteFriendNewModel) {
        HBaseModel_MembersInjector.injectMGson(promoteFriendNewModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(promoteFriendNewModel, this.mApplicationProvider.get());
    }
}
