package org.fourthline.cling.mock;

import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.meta.LocalDevice;
import org.fourthline.cling.protocol.ProtocolFactoryImpl;
import org.fourthline.cling.protocol.async.SendingNotificationAlive;
import org.fourthline.cling.protocol.async.SendingSearch;
import org.fourthline.cling.transport.RouterException;

public class MockUpnpService$MockProtocolFactory extends ProtocolFactoryImpl {
    private boolean sendsAlive;

    public MockUpnpService$MockProtocolFactory(UpnpService upnpService, boolean z) {
        super(upnpService);
        this.sendsAlive = z;
    }

    public SendingNotificationAlive createSendingNotificationAlive(LocalDevice localDevice) {
        return new SendingNotificationAlive(getUpnpService(), localDevice) {
            protected void execute() throws RouterException {
                if (MockUpnpService$MockProtocolFactory.this.sendsAlive) {
                    super.execute();
                }
            }
        };
    }

    public SendingSearch createSendingSearch(UpnpHeader upnpHeader, int i) {
        return new SendingSearch(getUpnpService(), upnpHeader, i) {
            public int getBulkIntervalMilliseconds() {
                return 0;
            }
        };
    }
}
