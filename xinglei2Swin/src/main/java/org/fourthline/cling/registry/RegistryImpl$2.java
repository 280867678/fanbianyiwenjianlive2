package org.fourthline.cling.registry;

import org.fourthline.cling.model.meta.RemoteDevice;

class RegistryImpl$2 implements Runnable {
    final /* synthetic */ RegistryImpl this$0;
    final /* synthetic */ RemoteDevice val$device;
    final /* synthetic */ Exception val$ex;
    final /* synthetic */ RegistryListener val$listener;

    RegistryImpl$2(RegistryImpl registryImpl, RegistryListener registryListener, RemoteDevice remoteDevice, Exception exception) {
        this.this$0 = registryImpl;
        this.val$listener = registryListener;
        this.val$device = remoteDevice;
        this.val$ex = exception;
    }

    public void run() {
        this.val$listener.remoteDeviceDiscoveryFailed(this.this$0, this.val$device, this.val$ex);
    }
}
