package org.fourthline.cling.protocol.async;

import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.ValidationError;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.message.IncomingDatagramMessage;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.discovery.IncomingSearchResponse;
import org.fourthline.cling.model.meta.DeviceIdentity;
import org.fourthline.cling.model.meta.RemoteDevice;
import org.fourthline.cling.model.meta.RemoteDeviceIdentity;
import org.fourthline.cling.model.types.UDN;
import org.fourthline.cling.protocol.ReceivingAsync;
import org.fourthline.cling.protocol.RetrieveRemoteDescriptors;
import org.fourthline.cling.transport.RouterException;

public class ReceivingSearchResponse extends ReceivingAsync<IncomingSearchResponse> {
    private static final Logger log = Logger.getLogger(ReceivingSearchResponse.class.getName());

    public ReceivingSearchResponse(UpnpService upnpService, IncomingDatagramMessage<UpnpResponse> incomingDatagramMessage) {
        super(upnpService, new IncomingSearchResponse(incomingDatagramMessage));
    }

    protected void execute() throws RouterException {
        Logger logger;
        StringBuilder stringBuilder;
        if (((IncomingSearchResponse) getInputMessage()).isSearchResponseMessage()) {
            UDN rootDeviceUDN = ((IncomingSearchResponse) getInputMessage()).getRootDeviceUDN();
            if (rootDeviceUDN == null) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Ignoring search response message without UDN: ");
                stringBuilder.append(getInputMessage());
                logger.fine(stringBuilder.toString());
                return;
            }
            DeviceIdentity remoteDeviceIdentity = new RemoteDeviceIdentity((IncomingSearchResponse) getInputMessage());
            Logger logger2 = log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Received device search response: ");
            stringBuilder2.append(remoteDeviceIdentity);
            logger2.fine(stringBuilder2.toString());
            if (getUpnpService().getRegistry().update(remoteDeviceIdentity)) {
                Logger logger3 = log;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Remote device was already known: ");
                stringBuilder3.append(rootDeviceUDN);
                logger3.fine(stringBuilder3.toString());
                return;
            }
            try {
                RemoteDevice remoteDevice = new RemoteDevice(remoteDeviceIdentity);
                if (remoteDeviceIdentity.getDescriptorURL() == null) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Ignoring message without location URL header: ");
                    stringBuilder.append(getInputMessage());
                    logger.finer(stringBuilder.toString());
                    return;
                } else if (remoteDeviceIdentity.getMaxAgeSeconds() == null) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Ignoring message without max-age header: ");
                    stringBuilder.append(getInputMessage());
                    logger.finer(stringBuilder.toString());
                    return;
                } else {
                    getUpnpService().getConfiguration().getAsyncProtocolExecutor().execute(new RetrieveRemoteDescriptors(getUpnpService(), remoteDevice));
                    return;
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
                return;
            }
        }
        logger = log;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Ignoring invalid search response message: ");
        stringBuilder.append(getInputMessage());
        logger.fine(stringBuilder.toString());
    }
}
