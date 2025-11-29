package com.seven.movie.im.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.im.mvp.contract.WorkOrderChatContract$Model;
import com.seven.movie.im.mvp.contract.WorkOrderChatContract$View;
import com.seven.movie.im.mvp.model.WorkOrderChatModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/seven/movie/im/di/module/WorkOrderChatModule;", "", "view", "Lcom/seven/movie/im/mvp/contract/WorkOrderChatContract$View;", "(Lcom/seven/movie/im/mvp/contract/WorkOrderChatContract$View;)V", "provideWorkOrderChatModel", "Lcom/seven/movie/im/mvp/contract/WorkOrderChatContract$Model;", "model", "Lcom/seven/movie/im/mvp/model/WorkOrderChatModel;", "provideWorkOrderChatView", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Module
public final class WorkOrderChatModule {
    private final WorkOrderChatContract$View view;

    @ActivityScope
    @NotNull
    @Provides
    public final WorkOrderChatContract$Model provideWorkOrderChatModel(@NotNull WorkOrderChatModel workOrderChatModel) {
        Intrinsics.checkNotNullParameter(workOrderChatModel, "model");
        return workOrderChatModel;
    }

    public WorkOrderChatModule(@NotNull WorkOrderChatContract$View workOrderChatContract$View) {
        Intrinsics.checkNotNullParameter(workOrderChatContract$View, "view");
        this.view = workOrderChatContract$View;
    }

    @ActivityScope
    @NotNull
    @Provides
    public final WorkOrderChatContract$View provideWorkOrderChatView() {
        return this.view;
    }
}
