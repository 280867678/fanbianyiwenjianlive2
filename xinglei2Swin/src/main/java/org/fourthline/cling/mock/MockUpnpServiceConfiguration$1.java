package org.fourthline.cling.mock;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import org.fourthline.cling.transport.impl.NetworkAddressFactoryImpl;

class MockUpnpServiceConfiguration$1 extends NetworkAddressFactoryImpl {
    final /* synthetic */ MockUpnpServiceConfiguration this$0;

    MockUpnpServiceConfiguration$1(MockUpnpServiceConfiguration mockUpnpServiceConfiguration, int i) {
        this.this$0 = mockUpnpServiceConfiguration;
        super(i);
    }

    protected boolean isUsableNetworkInterface(NetworkInterface networkInterface) throws Exception {
        return networkInterface.isLoopback();
    }

    protected boolean isUsableAddress(NetworkInterface networkInterface, InetAddress inetAddress) {
        return (inetAddress.isLoopbackAddress() == null || (inetAddress instanceof Inet4Address) == null) ? null : true;
    }
}
