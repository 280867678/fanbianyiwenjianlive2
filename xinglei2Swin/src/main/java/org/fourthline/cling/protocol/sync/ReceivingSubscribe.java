package org.fourthline.cling.protocol.sync;

import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.gena.LocalGENASubscription;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.UpnpResponse.Status;
import org.fourthline.cling.model.message.gena.IncomingSubscribeRequestMessage;
import org.fourthline.cling.model.message.gena.OutgoingSubscribeResponseMessage;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.resource.ServiceEventSubscriptionResource;
import org.fourthline.cling.protocol.ReceivingSync;
import org.fourthline.cling.transport.RouterException;
import org.seamless.util.Exceptions;

public class ReceivingSubscribe extends ReceivingSync<StreamRequestMessage, OutgoingSubscribeResponseMessage> {
    private static final Logger log = Logger.getLogger(ReceivingSubscribe.class.getName());
    protected LocalGENASubscription subscription;

    public ReceivingSubscribe(UpnpService upnpService, StreamRequestMessage streamRequestMessage) {
        super(upnpService, streamRequestMessage);
    }

    protected OutgoingSubscribeResponseMessage executeSync() throws RouterException {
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
        IncomingSubscribeRequestMessage incomingSubscribeRequestMessage = new IncomingSubscribeRequestMessage((StreamRequestMessage) getInputMessage(), (LocalService) serviceEventSubscriptionResource.getModel());
        if (incomingSubscribeRequestMessage.getSubscriptionId() != null && (incomingSubscribeRequestMessage.hasNotificationHeader() || incomingSubscribeRequestMessage.getCallbackURLs() != null)) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Subscription ID and NT or Callback in subscribe request: ");
            stringBuilder.append(getInputMessage());
            logger.fine(stringBuilder.toString());
            return new OutgoingSubscribeResponseMessage(Status.BAD_REQUEST);
        } else if (incomingSubscribeRequestMessage.getSubscriptionId() != null) {
            return processRenewal((LocalService) serviceEventSubscriptionResource.getModel(), incomingSubscribeRequestMessage);
        } else {
            if (incomingSubscribeRequestMessage.hasNotificationHeader() && incomingSubscribeRequestMessage.getCallbackURLs() != null) {
                return processNewSubscription((LocalService) serviceEventSubscriptionResource.getModel(), incomingSubscribeRequestMessage);
            }
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("No subscription ID, no NT or Callback, neither subscription or renewal: ");
            stringBuilder.append(getInputMessage());
            logger.fine(stringBuilder.toString());
            return new OutgoingSubscribeResponseMessage(Status.PRECONDITION_FAILED);
        }
    }

    protected OutgoingSubscribeResponseMessage processRenewal(LocalService localService, IncomingSubscribeRequestMessage incomingSubscribeRequestMessage) {
        this.subscription = getUpnpService().getRegistry().getLocalSubscription(incomingSubscribeRequestMessage.getSubscriptionId());
        if (this.subscription == null) {
            localService = log;
            incomingSubscribeRequestMessage = new StringBuilder();
            incomingSubscribeRequestMessage.append("Invalid subscription ID for renewal request: ");
            incomingSubscribeRequestMessage.append(getInputMessage());
            localService.fine(incomingSubscribeRequestMessage.toString());
            return new OutgoingSubscribeResponseMessage(Status.PRECONDITION_FAILED);
        }
        localService = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Renewing subscription: ");
        stringBuilder.append(this.subscription);
        localService.fine(stringBuilder.toString());
        this.subscription.setSubscriptionDuration(incomingSubscribeRequestMessage.getRequestedTimeoutSeconds());
        if (getUpnpService().getRegistry().updateLocalSubscription(this.subscription) != null) {
            return new OutgoingSubscribeResponseMessage(this.subscription);
        }
        localService = log;
        incomingSubscribeRequestMessage = new StringBuilder();
        incomingSubscribeRequestMessage.append("Subscription went away before it could be renewed: ");
        incomingSubscribeRequestMessage.append(getInputMessage());
        localService.fine(incomingSubscribeRequestMessage.toString());
        return new OutgoingSubscribeResponseMessage(Status.PRECONDITION_FAILED);
    }

    protected OutgoingSubscribeResponseMessage processNewSubscription(LocalService localService, IncomingSubscribeRequestMessage incomingSubscribeRequestMessage) {
        List callbackURLs = incomingSubscribeRequestMessage.getCallbackURLs();
        if (callbackURLs != null) {
            if (callbackURLs.size() != 0) {
                if (incomingSubscribeRequestMessage.hasNotificationHeader()) {
                    if (getUpnpService().getConfiguration().isReceivedSubscriptionTimeoutIgnored()) {
                        incomingSubscribeRequestMessage = null;
                    } else {
                        incomingSubscribeRequestMessage = incomingSubscribeRequestMessage.getRequestedTimeoutSeconds();
                    }
                    try {
                        this.subscription = new LocalGENASubscription(localService, incomingSubscribeRequestMessage, callbackURLs) {
                            public void ended(CancelReason cancelReason) {
                            }

                            public void established() {
                            }

                            public void eventReceived() {
                                ReceivingSubscribe.this.getUpnpService().getConfiguration().getSyncProtocolExecutorService().execute(ReceivingSubscribe.this.getUpnpService().getProtocolFactory().createSendingEvent(this));
                            }
                        };
                        localService = log;
                        incomingSubscribeRequestMessage = new StringBuilder();
                        incomingSubscribeRequestMessage.append("Adding subscription to registry: ");
                        incomingSubscribeRequestMessage.append(this.subscription);
                        localService.fine(incomingSubscribeRequestMessage.toString());
                        getUpnpService().getRegistry().addLocalSubscription(this.subscription);
                        log.fine("Returning subscription response, waiting to send initial event");
                        return new OutgoingSubscribeResponseMessage(this.subscription);
                    } catch (LocalService localService2) {
                        incomingSubscribeRequestMessage = log;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Couldn't create local subscription to service: ");
                        stringBuilder.append(Exceptions.unwrap(localService2));
                        incomingSubscribeRequestMessage.warning(stringBuilder.toString());
                        return new OutgoingSubscribeResponseMessage(Status.INTERNAL_SERVER_ERROR);
                    }
                }
                localService2 = log;
                incomingSubscribeRequestMessage = new StringBuilder();
                incomingSubscribeRequestMessage.append("Missing or invalid NT header in subscribe request: ");
                incomingSubscribeRequestMessage.append(getInputMessage());
                localService2.fine(incomingSubscribeRequestMessage.toString());
                return new OutgoingSubscribeResponseMessage(Status.PRECONDITION_FAILED);
            }
        }
        localService2 = log;
        incomingSubscribeRequestMessage = new StringBuilder();
        incomingSubscribeRequestMessage.append("Missing or invalid Callback URLs in subscribe request: ");
        incomingSubscribeRequestMessage.append(getInputMessage());
        localService2.fine(incomingSubscribeRequestMessage.toString());
        return new OutgoingSubscribeResponseMessage(Status.PRECONDITION_FAILED);
    }

    public void responseSent(StreamResponseMessage streamResponseMessage) {
        if (this.subscription != null) {
            if (streamResponseMessage != null && !((UpnpResponse) streamResponseMessage.getOperation()).isFailed() && this.subscription.getCurrentSequence().getValue().longValue() == 0) {
                log.fine("Establishing subscription");
                this.subscription.registerOnService();
                this.subscription.establish();
                log.fine("Response to subscription sent successfully, now sending initial event asynchronously");
                getUpnpService().getConfiguration().getAsyncProtocolExecutor().execute(getUpnpService().getProtocolFactory().createSendingEvent(this.subscription));
            } else if (this.subscription.getCurrentSequence().getValue().longValue() == 0) {
                log.fine("Subscription request's response aborted, not sending initial event");
                if (streamResponseMessage == null) {
                    log.fine("Reason: No response at all from subscriber");
                } else {
                    Logger logger = log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Reason: ");
                    stringBuilder.append(streamResponseMessage.getOperation());
                    logger.fine(stringBuilder.toString());
                }
                streamResponseMessage = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Removing subscription from registry: ");
                stringBuilder2.append(this.subscription);
                streamResponseMessage.fine(stringBuilder2.toString());
                getUpnpService().getRegistry().removeLocalSubscription(this.subscription);
            }
        }
    }

    public void responseException(Throwable th) {
        if (this.subscription != null) {
            th = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Response could not be send to subscriber, removing local GENA subscription: ");
            stringBuilder.append(this.subscription);
            th.fine(stringBuilder.toString());
            getUpnpService().getRegistry().removeLocalSubscription(this.subscription);
        }
    }
}
