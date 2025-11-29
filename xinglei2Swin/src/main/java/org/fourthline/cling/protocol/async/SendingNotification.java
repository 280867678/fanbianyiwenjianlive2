package org.fourthline.cling.protocol.async;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.Location;
import org.fourthline.cling.model.NetworkAddress;
import org.fourthline.cling.model.message.discovery.OutgoingNotificationRequest;
import org.fourthline.cling.model.message.discovery.OutgoingNotificationRequestDeviceType;
import org.fourthline.cling.model.message.discovery.OutgoingNotificationRequestRootDevice;
import org.fourthline.cling.model.message.discovery.OutgoingNotificationRequestServiceType;
import org.fourthline.cling.model.message.discovery.OutgoingNotificationRequestUDN;
import org.fourthline.cling.model.meta.LocalDevice;
import org.fourthline.cling.model.types.NotificationSubtype;
import org.fourthline.cling.model.types.ServiceType;
import org.fourthline.cling.protocol.SendingAsync;
import org.fourthline.cling.transport.RouterException;

public abstract class SendingNotification extends SendingAsync {
    private static final Logger log = Logger.getLogger(SendingNotification.class.getName());
    private LocalDevice device;

    protected int getBulkIntervalMilliseconds() {
        return 150;
    }

    protected int getBulkRepeat() {
        return 3;
    }

    protected abstract NotificationSubtype getNotificationSubtype();

    public SendingNotification(UpnpService upnpService, LocalDevice localDevice) {
        super(upnpService);
        this.device = localDevice;
    }

    public LocalDevice getDevice() {
        return this.device;
    }

    protected void execute() throws RouterException {
        List<NetworkAddress> activeStreamServers = getUpnpService().getRouter().getActiveStreamServers(null);
        if (activeStreamServers.size() == 0) {
            log.fine("Aborting notifications, no active stream servers found (network disabled?)");
            return;
        }
        List<Location> arrayList = new ArrayList();
        for (NetworkAddress location : activeStreamServers) {
            arrayList.add(new Location(location, getUpnpService().getConfiguration().getNamespace().getDescriptorPathString(getDevice())));
        }
        for (int i = 0; i < getBulkRepeat(); i++) {
            try {
                for (Location sendMessages : arrayList) {
                    sendMessages(sendMessages);
                }
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Sleeping ");
                stringBuilder.append(getBulkIntervalMilliseconds());
                stringBuilder.append(" milliseconds");
                logger.finer(stringBuilder.toString());
                Thread.sleep((long) getBulkIntervalMilliseconds());
            } catch (InterruptedException e) {
                Logger logger2 = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Advertisement thread was interrupted: ");
                stringBuilder2.append(e);
                logger2.warning(stringBuilder2.toString());
            }
        }
    }

    public void sendMessages(Location location) throws RouterException {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Sending root device messages: ");
        stringBuilder.append(getDevice());
        logger.finer(stringBuilder.toString());
        for (OutgoingNotificationRequest send : createDeviceMessages(getDevice(), location)) {
            getUpnpService().getRouter().send(send);
        }
        if (getDevice().hasEmbeddedDevices()) {
            for (LocalDevice localDevice : (LocalDevice[]) getDevice().findEmbeddedDevices()) {
                Logger logger2 = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Sending embedded device messages: ");
                stringBuilder2.append(localDevice);
                logger2.finer(stringBuilder2.toString());
                for (OutgoingNotificationRequest send2 : createDeviceMessages(localDevice, location)) {
                    getUpnpService().getRouter().send(send2);
                }
            }
        }
        Location<OutgoingNotificationRequest> createServiceTypeMessages = createServiceTypeMessages(getDevice(), location);
        if (createServiceTypeMessages.size() > 0) {
            log.finer("Sending service type messages");
            for (OutgoingNotificationRequest send3 : createServiceTypeMessages) {
                getUpnpService().getRouter().send(send3);
            }
        }
    }

    protected List<OutgoingNotificationRequest> createDeviceMessages(LocalDevice localDevice, Location location) {
        List<OutgoingNotificationRequest> arrayList = new ArrayList();
        if (localDevice.isRoot()) {
            arrayList.add(new OutgoingNotificationRequestRootDevice(location, localDevice, getNotificationSubtype()));
        }
        arrayList.add(new OutgoingNotificationRequestUDN(location, localDevice, getNotificationSubtype()));
        arrayList.add(new OutgoingNotificationRequestDeviceType(location, localDevice, getNotificationSubtype()));
        return arrayList;
    }

    protected List<OutgoingNotificationRequest> createServiceTypeMessages(LocalDevice localDevice, Location location) {
        List<OutgoingNotificationRequest> arrayList = new ArrayList();
        for (ServiceType outgoingNotificationRequestServiceType : localDevice.findServiceTypes()) {
            arrayList.add(new OutgoingNotificationRequestServiceType(location, localDevice, getNotificationSubtype(), outgoingNotificationRequestServiceType));
        }
        return arrayList;
    }
}
