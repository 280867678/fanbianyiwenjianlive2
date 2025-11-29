package com.seven.movie.p084im.p085di.module;

import com.seven.movie.p084im.mvp.contract.ChatMainContract;
import com.seven.movie.p084im.mvp.model.ChatMainModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.im.di.module.ChatMainModule_ProvideChatMainModelFactory */
/* loaded from: classes13.dex */
public final class ChatMainModule_ProvideChatMainModelFactory implements Factory<ChatMainContract.Model> {
    private final Provider<ChatMainModel> modelProvider;
    private final ChatMainModule module;

    public ChatMainModule_ProvideChatMainModelFactory(ChatMainModule chatMainModule, Provider<ChatMainModel> provider) {
        this.module = chatMainModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ChatMainContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ChatMainContract.Model provideInstance(ChatMainModule chatMainModule, Provider<ChatMainModel> provider) {
        return proxyProvideChatMainModel(chatMainModule, provider.get());
    }

    public static ChatMainModule_ProvideChatMainModelFactory create(ChatMainModule chatMainModule, Provider<ChatMainModel> provider) {
        return new ChatMainModule_ProvideChatMainModelFactory(chatMainModule, provider);
    }

    public static ChatMainContract.Model proxyProvideChatMainModel(ChatMainModule chatMainModule, ChatMainModel chatMainModel) {
        return (ChatMainContract.Model) Preconditions.checkNotNull(chatMainModule.provideChatMainModel(chatMainModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
