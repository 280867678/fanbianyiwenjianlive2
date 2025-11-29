package com.seven.movie.im.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.im.di.module.WorkOrderChatModule;
import dagger.internal.Preconditions;

public final class DaggerWorkOrderChatComponent$Builder {
    private AppComponent appComponent;
    private WorkOrderChatModule workOrderChatModule;

    private DaggerWorkOrderChatComponent$Builder() {
    }

    public WorkOrderChatComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.workOrderChatModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(WorkOrderChatModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerWorkOrderChatComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerWorkOrderChatComponent$Builder workOrderChatModule(WorkOrderChatModule workOrderChatModule) {
        this.workOrderChatModule = (WorkOrderChatModule) Preconditions.checkNotNull(workOrderChatModule);
        return this;
    }

    public DaggerWorkOrderChatComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
