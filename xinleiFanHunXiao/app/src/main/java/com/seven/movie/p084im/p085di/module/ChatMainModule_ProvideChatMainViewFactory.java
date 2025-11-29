package com.seven.movie.p084im.p085di.module;

import com.seven.movie.p084im.mvp.contract.ChatMainContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.im.di.module.ChatMainModule_ProvideChatMainViewFactory */
/* loaded from: classes13.dex */
public final class ChatMainModule_ProvideChatMainViewFactory implements Factory<ChatMainContract.View> {
    private final ChatMainModule module;

    public ChatMainModule_ProvideChatMainViewFactory(ChatMainModule chatMainModule) {
        this.module = chatMainModule;
    }

    @Override // javax.inject.Provider
    public ChatMainContract.View get() {
        return provideInstance(this.module);
    }

    public static ChatMainContract.View provideInstance(ChatMainModule chatMainModule) {
        return proxyProvideChatMainView(chatMainModule);
    }

    public static ChatMainModule_ProvideChatMainViewFactory create(ChatMainModule chatMainModule) {
        return new ChatMainModule_ProvideChatMainViewFactory(chatMainModule);
    }

    public static ChatMainContract.View proxyProvideChatMainView(ChatMainModule chatMainModule) {
        return (ChatMainContract.View) Preconditions.checkNotNull(chatMainModule.provideChatMainView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
