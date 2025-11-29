package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class PostCommunityModel_MembersInjector implements MembersInjector<PostCommunityModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public PostCommunityModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<PostCommunityModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new PostCommunityModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(PostCommunityModel postCommunityModel) {
        injectMGson(postCommunityModel, this.mGsonProvider.get());
        injectMApplication(postCommunityModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(PostCommunityModel postCommunityModel, Gson gson) {
        postCommunityModel.mGson = gson;
    }

    public static void injectMApplication(PostCommunityModel postCommunityModel, Application application) {
        postCommunityModel.mApplication = application;
    }
}
