package com.seven.movie.p084im.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.im.mvp.model.ChatMainModel_MembersInjector */
/* loaded from: classes13.dex */
public final class ChatMainModel_MembersInjector implements MembersInjector<ChatMainModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ChatMainModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ChatMainModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ChatMainModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ChatMainModel chatMainModel) {
        HBaseModel_MembersInjector.injectMGson(chatMainModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(chatMainModel, this.mApplicationProvider.get());
        injectMGson(chatMainModel, this.mGsonProvider.get());
        injectMApplication(chatMainModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ChatMainModel chatMainModel, Gson gson) {
        chatMainModel.mGson = gson;
    }

    public static void injectMApplication(ChatMainModel chatMainModel, Application application) {
        chatMainModel.mApplication = application;
    }
}
