package org.fourthline.cling.protocol.sync;

import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.gena.LocalGENASubscription;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpResponse.Status;
import org.fourthline.cling.model.message.gena.IncomingUnsubscribeRequestMessage;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.resource.ServiceEventSubscriptionResource;
import org.fourthline.cling.protocol.ReceivingSync;
import org.fourthline.cling.transport.RouterException;

public class ReceivingUnsubscribe extends ReceivingSync<StreamRequestMessage, StreamResponseMessage> {
    private static final Logger log = Logger.getLogger(ReceivingUnsubscribe.class.getName());

    public ReceivingUnsubscribe(UpnpService upnpService, StreamRequestMessage streamRequestMessage) {
        super(upnpService, streamRequestMessage);
    }

    protected StreamResponseMessage executeSync() throws RouterException {
        ServiceEventSubscriptionResource serviceEventSubscriptionResource = (ServiceEventSubscriptionResource) getUpnpService().getRegistry().getResource(ServiceEventSubscriptionResource.class, ((StreamRequestMessage) getInputMessage()).getUri());
        if (serviceEventSubscriptionResource == null) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No local resource found: ");
            stringBuilder.append(getInputMessage());
            logger.fine(stringBuilder.toString());
            return null;
        }
        Logger logger2 = log;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Found local event subscription matching relative request URI: ");
        stringBuilder2.append(((StreamRequestMessage) getInputMessage()).getUri());
        logger2.fine(stringBuilder2.toString());
        IncomingUnsubscribeRequestMessage incomingUnsubscribeRequestMessage = new IncomingUnsubscribeRequestMessage((StreamRequestMessage) getInputMessage(), (LocalService) serviceEventSubscriptionResource.getModel());
        if (incomingUnsubscribeRequestMessage.getSubscriptionId() == null || !(incomingUnsubscribeRequestMessage.hasNotificationHeader() || incomingUnsubscribeRequestMessage.hasCallbackHeader())) {
            LocalGENASubscription localSubscription = getUpnpService().getRegistry().getLocalSubscription(incomingUnsubscribeRequestMessage.getSubscriptionId());
            if (localSubscription == null) {
                logger = log;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Invalid subscription ID for unsubscribe request: ");
                stringBuilder3.append(getInputMessage());
                logger.fine(stringBuilder3.toString());
                return new StreamResponseMessage(Status.PRECONDITION_FAILED);
            }
            logger2 = log;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Unregistering subscription: ");
            stringBuilder2.append(localSubscription);
            logger2.fine(stringBuilder2.toString());
            if (getUpnpService().getRegistry().removeLocalSubscription(localSubscription)) {
                localSubscription.end(null);
            } else {
                log.fine("Subscription was already removed from registry");
            }
            return new StreamResponseMessage(Status.OK);
        }
        logger = log;
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Subscription ID and NT or Callback in unsubcribe request: ");
        stringBuilder3.append(getInputMessage());
        logger.fine(stringBuilder3.toString());
        return new StreamResponseMessage(Status.BAD_REQUEST);
    }
}
