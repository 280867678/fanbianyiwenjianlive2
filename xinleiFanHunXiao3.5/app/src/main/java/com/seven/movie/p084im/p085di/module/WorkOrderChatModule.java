package com.seven.movie.p084im.p085di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.p084im.mvp.contract.WorkOrderChatContract;
import com.seven.movie.p084im.mvp.model.WorkOrderChatModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/im/di/module/WorkOrderChatModule;", "", "view", "Lcom/seven/movie/im/mvp/contract/WorkOrderChatContract$View;", "(Lcom/seven/movie/im/mvp/contract/WorkOrderChatContract$View;)V", "provideWorkOrderChatModel", "Lcom/seven/movie/im/mvp/contract/WorkOrderChatContract$Model;", "model", "Lcom/seven/movie/im/mvp/model/WorkOrderChatModel;", "provideWorkOrderChatView", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@Module
/* renamed from: com.seven.movie.im.di.module.WorkOrderChatModule */
/* loaded from: classes13.dex */
public final class WorkOrderChatModule {
    private final WorkOrderChatContract.View view;

    @Provides
    @ActivityScope
    @NotNull
    public final WorkOrderChatContract.Model provideWorkOrderChatModel(@NotNull WorkOrderChatModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    public WorkOrderChatModule(@NotNull WorkOrderChatContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @Provides
    @ActivityScope
    @NotNull
    public final WorkOrderChatContract.View provideWorkOrderChatView() {
        return this.view;
    }
}
