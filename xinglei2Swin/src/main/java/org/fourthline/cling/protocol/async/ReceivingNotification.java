package org.fourthline.cling.protocol.async;

import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.ValidationError;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.message.IncomingDatagramMessage;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.discovery.IncomingNotificationRequest;
import org.fourthline.cling.model.meta.DeviceIdentity;
import org.fourthline.cling.model.meta.RemoteDevice;
import org.fourthline.cling.model.meta.RemoteDeviceIdentity;
import org.fourthline.cling.model.types.UDN;
import org.fourthline.cling.protocol.ReceivingAsync;
import org.fourthline.cling.protocol.RetrieveRemoteDescriptors;
import org.fourthline.cling.transport.RouterException;

public class ReceivingNotification extends ReceivingAsync<IncomingNotificationRequest> {
    private static final Logger log = Logger.getLogger(ReceivingNotification.class.getName());

    public ReceivingNotification(UpnpService upnpService, IncomingDatagramMessage<UpnpRequest> incomingDatagramMessage) {
        super(upnpService, new IncomingNotificationRequest(incomingDatagramMessage));
    }

    protected void execute() throws RouterException {
        UDN udn = ((IncomingNotificationRequest) getInputMessage()).getUDN();
        if (udn == null) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring notification message without UDN: ");
            stringBuilder.append(getInputMessage());
            logger.fine(stringBuilder.toString());
            return;
        }
        DeviceIdentity remoteDeviceIdentity = new RemoteDeviceIdentity((IncomingNotificationRequest) getInputMessage());
        Logger logger2 = log;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Received device notification: ");
        stringBuilder2.append(remoteDeviceIdentity);
        logger2.fine(stringBuilder2.toString());
        try {
            RemoteDevice remoteDevice = new RemoteDevice(remoteDeviceIdentity);
            if (((IncomingNotificationRequest) getInputMessage()).isAliveMessage()) {
                Logger logger3 = log;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Received device ALIVE advertisement, descriptor location is: ");
                stringBuilder3.append(remoteDeviceIdentity.getDescriptorURL());
                logger3.fine(stringBuilder3.toString());
                if (remoteDeviceIdentity.getDescriptorURL() == null) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Ignoring message without location URL header: ");
                    stringBuilder.append(getInputMessage());
                    logger.finer(stringBuilder.toString());
                } else if (remoteDeviceIdentity.getMaxAgeSeconds() == null) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Ignoring message without max-age header: ");
                    stringBuilder.append(getInputMessage());
                    logger.finer(stringBuilder.toString());
                } else if (getUpnpService().getRegistry().update(remoteDeviceIdentity)) {
                    Logger logger4 = log;
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("Remote device was already known: ");
                    stringBuilder4.append(udn);
                    logger4.finer(stringBuilder4.toString());
                } else {
                    getUpnpService().getConfiguration().getAsyncProtocolExecutor().execute(new RetrieveRemoteDescriptors(getUpnpService(), remoteDevice));
                }
            } else if (((IncomingNotificationRequest) getInputMessage()).isByeByeMessage()) {
                log.fine("Received device BYEBYE advertisement");
                if (getUpnpService().getRegistry().removeDevice(remoteDevice)) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Removed remote device from registry: ");
                    stringBuilder.append(remoteDevice);
                    logger.fine(stringBuilder.toString());
                }
            } else {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Ignoring unknown notification message: ");
                stringBuilder.append(getInputMessage());
                logger.finer(stringBuilder.toString());
            }
        } catch (ValidationException e) {
            logger2 = log;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Validation errors of device during discovery: ");
            stringBuilder2.append(remoteDeviceIdentity);
            logger2.warning(stringBuilder2.toString());
            for (ValidationError validationError : e.getErrors()) {
                log.warning(validationError.toString());
            }
        }
    }
}
