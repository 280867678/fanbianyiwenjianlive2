package org.fourthline.cling.mock;

import org.fourthline.cling.UpnpService;
import org.fourthline.cling.registry.RegistryImpl;
import org.fourthline.cling.registry.RegistryMaintainer;

class MockUpnpService$1 extends RegistryImpl {
    final /* synthetic */ MockUpnpService this$0;
    final /* synthetic */ MockUpnpServiceConfiguration val$configuration;

    MockUpnpService$1(MockUpnpService mockUpnpService, UpnpService upnpService, MockUpnpServiceConfiguration mockUpnpServiceConfiguration) {
        this.this$0 = mockUpnpService;
        this.val$configuration = mockUpnpServiceConfiguration;
        super(upnpService);
    }

    protected RegistryMaintainer createRegistryMaintainer() {
        return this.val$configuration.isMaintainsRegistry() ? super.createRegistryMaintainer() : null;
    }
}
