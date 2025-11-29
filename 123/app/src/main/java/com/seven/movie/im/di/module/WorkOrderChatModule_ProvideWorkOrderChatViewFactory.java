package com.seven.movie.im.di.module;

import com.seven.movie.im.mvp.contract.WorkOrderChatContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes13.dex */
public final class WorkOrderChatModule_ProvideWorkOrderChatViewFactory implements Factory<WorkOrderChatContract.View> {
    private final WorkOrderChatModule module;

    public WorkOrderChatModule_ProvideWorkOrderChatViewFactory(WorkOrderChatModule workOrderChatModule) {
        this.module = workOrderChatModule;
    }

    @Override // javax.inject.Provider
    public WorkOrderChatContract.View get() {
        return provideInstance(this.module);
    }

    public static WorkOrderChatContract.View provideInstance(WorkOrderChatModule workOrderChatModule) {
        return proxyProvideWorkOrderChatView(workOrderChatModule);
    }

    public static WorkOrderChatModule_ProvideWorkOrderChatViewFactory create(WorkOrderChatModule workOrderChatModule) {
        return new WorkOrderChatModule_ProvideWorkOrderChatViewFactory(workOrderChatModule);
    }

    public static WorkOrderChatContract.View proxyProvideWorkOrderChatView(WorkOrderChatModule workOrderChatModule) {
        return (WorkOrderChatContract.View) Preconditions.checkNotNull(workOrderChatModule.provideWorkOrderChatView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
