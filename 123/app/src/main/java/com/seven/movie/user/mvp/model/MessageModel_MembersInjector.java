package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MessageModel_MembersInjector implements MembersInjector<MessageModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MessageModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MessageModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MessageModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MessageModel messageModel) {
        HBaseModel_MembersInjector.injectMGson(messageModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(messageModel, this.mApplicationProvider.get());
    }
}
