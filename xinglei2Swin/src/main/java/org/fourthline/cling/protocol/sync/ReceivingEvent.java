package org.fourthline.cling.protocol.sync;

import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.gena.RemoteGENASubscription;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.UpnpResponse.Status;
import org.fourthline.cling.model.message.gena.IncomingEventRequestMessage;
import org.fourthline.cling.model.message.gena.OutgoingEventResponseMessage;
import org.fourthline.cling.model.meta.RemoteService;
import org.fourthline.cling.model.resource.ServiceEventCallbackResource;
import org.fourthline.cling.protocol.ReceivingSync;
import org.fourthline.cling.transport.RouterException;

public class ReceivingEvent extends ReceivingSync<StreamRequestMessage, OutgoingEventResponseMessage> {
    private static final Logger log = Logger.getLogger(ReceivingEvent.class.getName());

    public ReceivingEvent(UpnpService upnpService, StreamRequestMessage streamRequestMessage) {
        super(upnpService, streamRequestMessage);
    }

    protected OutgoingEventResponseMessage executeSync() throws RouterException {
        if (!((StreamRequestMessage) getInputMessage()).isContentTypeTextUDA()) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Received without or with invalid Content-Type: ");
            stringBuilder.append(getInputMessage());
            logger.warning(stringBuilder.toString());
        }
        ServiceEventCallbackResource serviceEventCallbackResource = (ServiceEventCallbackResource) getUpnpService().getRegistry().getResource(ServiceEventCallbackResource.class, ((StreamRequestMessage) getInputMessage()).getUri());
        if (serviceEventCallbackResource == null) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("No local resource found: ");
            stringBuilder.append(getInputMessage());
            logger.fine(stringBuilder.toString());
            return new OutgoingEventResponseMessage(new UpnpResponse(Status.NOT_FOUND));
        }
        final IncomingEventRequestMessage incomingEventRequestMessage = new IncomingEventRequestMessage((StreamRequestMessage) getInputMessage(), (RemoteService) serviceEventCallbackResource.getModel());
        if (incomingEventRequestMessage.getSubscrptionId() == null) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Subscription ID missing in event request: ");
            stringBuilder.append(getInputMessage());
            logger.fine(stringBuilder.toString());
            return new OutgoingEventResponseMessage(new UpnpResponse(Status.PRECONDITION_FAILED));
        } else if (!incomingEventRequestMessage.hasValidNotificationHeaders()) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Missing NT and/or NTS headers in event request: ");
            stringBuilder.append(getInputMessage());
            logger.fine(stringBuilder.toString());
            return new OutgoingEventResponseMessage(new UpnpResponse(Status.BAD_REQUEST));
        } else if (!incomingEventRequestMessage.hasValidNotificationHeaders()) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid NT and/or NTS headers in event request: ");
            stringBuilder.append(getInputMessage());
            logger.fine(stringBuilder.toString());
            return new OutgoingEventResponseMessage(new UpnpResponse(Status.PRECONDITION_FAILED));
        } else if (incomingEventRequestMessage.getSequence() == null) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Sequence missing in event request: ");
            stringBuilder.append(getInputMessage());
            logger.fine(stringBuilder.toString());
            return new OutgoingEventResponseMessage(new UpnpResponse(Status.PRECONDITION_FAILED));
        } else {
            try {
                getUpnpService().getConfiguration().getGenaEventProcessor().readBody(incomingEventRequestMessage);
                final RemoteGENASubscription waitRemoteSubscription = getUpnpService().getRegistry().getWaitRemoteSubscription(incomingEventRequestMessage.getSubscrptionId());
                if (waitRemoteSubscription == null) {
                    logger = log;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Invalid subscription ID, no active subscription: ");
                    stringBuilder2.append(incomingEventRequestMessage);
                    logger.severe(stringBuilder2.toString());
                    return new OutgoingEventResponseMessage(new UpnpResponse(Status.PRECONDITION_FAILED));
                }
                getUpnpService().getConfiguration().getRegistryListenerExecutor().execute(new Runnable() {
                    public void run() {
                        ReceivingEvent.log.fine("Calling active subscription with event state variable values");
                        waitRemoteSubscription.receive(incomingEventRequestMessage.getSequence(), incomingEventRequestMessage.getStateVariableValues());
                    }
                });
                return new OutgoingEventResponseMessage();
            } catch (final UnsupportedDataException e) {
                Logger logger2 = log;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Can't read event message request body, ");
                stringBuilder3.append(e);
                logger2.fine(stringBuilder3.toString());
                final RemoteGENASubscription remoteSubscription = getUpnpService().getRegistry().getRemoteSubscription(incomingEventRequestMessage.getSubscrptionId());
                if (remoteSubscription != null) {
                    getUpnpService().getConfiguration().getRegistryListenerExecutor().execute(new Runnable() {
                        public void run() {
                            remoteSubscription.invalidMessage(e);
                        }
                    });
                }
                return new OutgoingEventResponseMessage(new UpnpResponse(Status.INTERNAL_SERVER_ERROR));
            }
        }
    }
}
