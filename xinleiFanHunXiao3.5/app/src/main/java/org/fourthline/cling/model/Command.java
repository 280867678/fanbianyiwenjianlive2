package org.fourthline.cling.model;

/* loaded from: classes13.dex */
public interface Command<T> {
    void execute(ServiceManager<T> serviceManager) throws Exception;
}
