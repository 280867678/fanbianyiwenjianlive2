package com.seven.movie.im.di.module;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.im.mvp.contract.ChatMainContract$Model;
import com.seven.movie.im.mvp.contract.ChatMainContract$View;
import com.seven.movie.im.mvp.model.ChatMainModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/seven/movie/im/di/module/ChatMainModule;", "", "view", "Lcom/seven/movie/im/mvp/contract/ChatMainContract$View;", "(Lcom/seven/movie/im/mvp/contract/ChatMainContract$View;)V", "provideChatMainModel", "Lcom/seven/movie/im/mvp/contract/ChatMainContract$Model;", "model", "Lcom/seven/movie/im/mvp/model/ChatMainModel;", "provideChatMainView", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Module
public final class ChatMainModule {
    private final ChatMainContract$View view;

    @NotNull
    @FragmentScope
    @Provides
    public final ChatMainContract$Model provideChatMainModel(@NotNull ChatMainModel chatMainModel) {
        Intrinsics.checkNotNullParameter(chatMainModel, "model");
        return chatMainModel;
    }

    public ChatMainModule(@NotNull ChatMainContract$View chatMainContract$View) {
        Intrinsics.checkNotNullParameter(chatMainContract$View, "view");
        this.view = chatMainContract$View;
    }

    @NotNull
    @FragmentScope
    @Provides
    public final ChatMainContract$View provideChatMainView() {
        return this.view;
    }
}
