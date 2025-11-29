package com.seven.movie.im.di.module;

import com.seven.movie.im.mvp.contract.WorkOrderChatContract$Model;
import com.seven.movie.im.mvp.model.WorkOrderChatModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class WorkOrderChatModule_ProvideWorkOrderChatModelFactory implements Factory<WorkOrderChatContract$Model> {
    private final Provider<WorkOrderChatModel> modelProvider;
    private final WorkOrderChatModule module;

    public WorkOrderChatModule_ProvideWorkOrderChatModelFactory(WorkOrderChatModule workOrderChatModule, Provider<WorkOrderChatModel> provider) {
        this.module = workOrderChatModule;
        this.modelProvider = provider;
    }

    public WorkOrderChatContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static WorkOrderChatContract$Model provideInstance(WorkOrderChatModule workOrderChatModule, Provider<WorkOrderChatModel> provider) {
        return proxyProvideWorkOrderChatModel(workOrderChatModule, (WorkOrderChatModel) provider.get());
    }

    public static WorkOrderChatModule_ProvideWorkOrderChatModelFactory create(WorkOrderChatModule workOrderChatModule, Provider<WorkOrderChatModel> provider) {
        return new WorkOrderChatModule_ProvideWorkOrderChatModelFactory(workOrderChatModule, provider);
    }

    public static WorkOrderChatContract$Model proxyProvideWorkOrderChatModel(WorkOrderChatModule workOrderChatModule, WorkOrderChatModel workOrderChatModel) {
        return (WorkOrderChatContract$Model) Preconditions.checkNotNull(workOrderChatModule.provideWorkOrderChatModel(workOrderChatModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
