package com.seven.movie.im.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.im.di.module.ChatMainModule;
import dagger.internal.Preconditions;

public final class DaggerChatMainComponent$Builder {
    private AppComponent appComponent;
    private ChatMainModule chatMainModule;

    private DaggerChatMainComponent$Builder() {
    }

    public ChatMainComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.chatMainModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(ChatMainModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerChatMainComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerChatMainComponent$Builder chatMainModule(ChatMainModule chatMainModule) {
        this.chatMainModule = (ChatMainModule) Preconditions.checkNotNull(chatMainModule);
        return this;
    }

    public DaggerChatMainComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
