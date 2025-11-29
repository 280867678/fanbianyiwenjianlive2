package org.fourthline.cling.protocol;

import java.net.URI;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.Namespace;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.gena.LocalGENASubscription;
import org.fourthline.cling.model.gena.RemoteGENASubscription;
import org.fourthline.cling.model.message.IncomingDatagramMessage;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpRequest.Method;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.message.header.UpnpHeader.Type;
import org.fourthline.cling.model.meta.LocalDevice;
import org.fourthline.cling.model.meta.RemoteDevice;
import org.fourthline.cling.model.meta.RemoteDeviceIdentity;
import org.fourthline.cling.model.meta.RemoteService;
import org.fourthline.cling.model.types.NotificationSubtype;
import org.fourthline.cling.protocol.async.ReceivingNotification;
import org.fourthline.cling.protocol.async.ReceivingSearch;
import org.fourthline.cling.protocol.async.ReceivingSearchResponse;
import org.fourthline.cling.protocol.async.SendingNotificationAlive;
import org.fourthline.cling.protocol.async.SendingNotificationByebye;
import org.fourthline.cling.protocol.async.SendingSearch;
import org.fourthline.cling.protocol.sync.ReceivingAction;
import org.fourthline.cling.protocol.sync.ReceivingEvent;
import org.fourthline.cling.protocol.sync.ReceivingRetrieval;
import org.fourthline.cling.protocol.sync.ReceivingSubscribe;
import org.fourthline.cling.protocol.sync.ReceivingUnsubscribe;
import org.fourthline.cling.protocol.sync.SendingAction;
import org.fourthline.cling.protocol.sync.SendingEvent;
import org.fourthline.cling.protocol.sync.SendingRenewal;
import org.fourthline.cling.protocol.sync.SendingSubscribe;
import org.fourthline.cling.protocol.sync.SendingUnsubscribe;

@ApplicationScoped
public class ProtocolFactoryImpl implements ProtocolFactory {
    private static final Logger log = Logger.getLogger(ProtocolFactory.class.getName());
    protected final UpnpService upnpService;

    protected ProtocolFactoryImpl() {
        this.upnpService = null;
    }

    @Inject
    public ProtocolFactoryImpl(UpnpService upnpService) {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Creating ProtocolFactory: ");
        stringBuilder.append(getClass().getName());
        logger.fine(stringBuilder.toString());
        this.upnpService = upnpService;
    }

    public UpnpService getUpnpService() {
        return this.upnpService;
    }

    public ReceivingAsync createReceivingAsync(IncomingDatagramMessage incomingDatagramMessage) throws ProtocolCreationException {
        StringBuilder stringBuilder;
        if (log.isLoggable(Level.FINE)) {
            Logger logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Creating protocol for incoming asynchronous: ");
            stringBuilder.append(incomingDatagramMessage);
            logger.fine(stringBuilder.toString());
        }
        ReceivingAsync receivingAsync = null;
        if (incomingDatagramMessage.getOperation() instanceof UpnpRequest) {
            int i = ProtocolFactoryImpl$1.$SwitchMap$org$fourthline$cling$model$message$UpnpRequest$Method[((UpnpRequest) incomingDatagramMessage.getOperation()).getMethod().ordinal()];
            if (i == 1) {
                if (isByeBye(incomingDatagramMessage) || isSupportedServiceAdvertisement(incomingDatagramMessage)) {
                    receivingAsync = createReceivingNotification(incomingDatagramMessage);
                }
                return receivingAsync;
            } else if (i == 2) {
                return createReceivingSearch(incomingDatagramMessage);
            }
        } else if (incomingDatagramMessage.getOperation() instanceof UpnpResponse) {
            if (isSupportedServiceAdvertisement(incomingDatagramMessage)) {
                receivingAsync = createReceivingSearchResponse(incomingDatagramMessage);
            }
            return receivingAsync;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Protocol for incoming datagram message not found: ");
        stringBuilder.append(incomingDatagramMessage);
        throw new ProtocolCreationException(stringBuilder.toString());
    }

    protected ReceivingAsync createReceivingNotification(IncomingDatagramMessage<UpnpRequest> incomingDatagramMessage) {
        return new ReceivingNotification(getUpnpService(), incomingDatagramMessage);
    }

    protected ReceivingAsync createReceivingSearch(IncomingDatagramMessage<UpnpRequest> incomingDatagramMessage) {
        return new ReceivingSearch(getUpnpService(), incomingDatagramMessage);
    }

    protected ReceivingAsync createReceivingSearchResponse(IncomingDatagramMessage<UpnpResponse> incomingDatagramMessage) {
        return new ReceivingSearchResponse(getUpnpService(), incomingDatagramMessage);
    }

    protected boolean isByeBye(IncomingDatagramMessage incomingDatagramMessage) {
        incomingDatagramMessage = incomingDatagramMessage.getHeaders().getFirstHeader(Type.NTS.getHttpName());
        return (incomingDatagramMessage == null || incomingDatagramMessage.equals(NotificationSubtype.BYEBYE.getHeaderString()) == null) ? null : true;
    }

    protected boolean isSupportedServiceAdvertisement(org.fourthline.cling.model.message.IncomingDatagramMessage r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = r8.getUpnpService();
        r0 = r0.getConfiguration();
        r0 = r0.getExclusiveServiceTypes();
        r1 = 0;
        if (r0 != 0) goto L_0x0010;
    L_0x000f:
        return r1;
    L_0x0010:
        r2 = r0.length;
        r3 = 1;
        if (r2 != 0) goto L_0x0015;
    L_0x0014:
        return r3;
    L_0x0015:
        r9 = r9.getHeaders();
        r2 = org.fourthline.cling.model.message.header.UpnpHeader.Type.USN;
        r2 = r2.getHttpName();
        r9 = r9.getFirstHeader(r2);
        if (r9 != 0) goto L_0x0026;
    L_0x0025:
        return r1;
    L_0x0026:
        r2 = org.fourthline.cling.model.types.NamedServiceType.valueOf(r9);	 Catch:{ InvalidValueException -> 0x003e }
        r4 = r0.length;	 Catch:{ InvalidValueException -> 0x003e }
        r5 = 0;	 Catch:{ InvalidValueException -> 0x003e }
    L_0x002c:
        if (r5 >= r4) goto L_0x0054;	 Catch:{ InvalidValueException -> 0x003e }
    L_0x002e:
        r6 = r0[r5];	 Catch:{ InvalidValueException -> 0x003e }
        r7 = r2.getServiceType();	 Catch:{ InvalidValueException -> 0x003e }
        r6 = r7.implementsVersion(r6);	 Catch:{ InvalidValueException -> 0x003e }
        if (r6 == 0) goto L_0x003b;
    L_0x003a:
        return r3;
    L_0x003b:
        r5 = r5 + 1;
        goto L_0x002c;
    L_0x003e:
        r0 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Not a named service type header value: ";
        r2.append(r3);
        r2.append(r9);
        r2 = r2.toString();
        r0.finest(r2);
    L_0x0054:
        r0 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Service advertisement not supported, dropping it: ";
        r2.append(r3);
        r2.append(r9);
        r9 = r2.toString();
        r0.fine(r9);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.protocol.ProtocolFactoryImpl.isSupportedServiceAdvertisement(org.fourthline.cling.model.message.IncomingDatagramMessage):boolean");
    }

    public ReceivingSync createReceivingSync(StreamRequestMessage streamRequestMessage) throws ProtocolCreationException {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Creating protocol for incoming synchronous: ");
        stringBuilder.append(streamRequestMessage);
        logger.fine(stringBuilder.toString());
        if (((UpnpRequest) streamRequestMessage.getOperation()).getMethod().equals(Method.GET)) {
            return createReceivingRetrieval(streamRequestMessage);
        }
        if (getUpnpService().getConfiguration().getNamespace().isControlPath(streamRequestMessage.getUri())) {
            if (((UpnpRequest) streamRequestMessage.getOperation()).getMethod().equals(Method.POST)) {
                return createReceivingAction(streamRequestMessage);
            }
        } else if (getUpnpService().getConfiguration().getNamespace().isEventSubscriptionPath(streamRequestMessage.getUri())) {
            if (((UpnpRequest) streamRequestMessage.getOperation()).getMethod().equals(Method.SUBSCRIBE)) {
                return createReceivingSubscribe(streamRequestMessage);
            }
            if (((UpnpRequest) streamRequestMessage.getOperation()).getMethod().equals(Method.UNSUBSCRIBE)) {
                return createReceivingUnsubscribe(streamRequestMessage);
            }
        } else if (getUpnpService().getConfiguration().getNamespace().isEventCallbackPath(streamRequestMessage.getUri())) {
            if (((UpnpRequest) streamRequestMessage.getOperation()).getMethod().equals(Method.NOTIFY)) {
                return createReceivingEvent(streamRequestMessage);
            }
        } else if (streamRequestMessage.getUri().getPath().contains("/event/cb")) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Fixing trailing garbage in event message path: ");
            stringBuilder.append(streamRequestMessage.getUri().getPath());
            logger.warning(stringBuilder.toString());
            String uri = streamRequestMessage.getUri().toString();
            streamRequestMessage.setUri(URI.create(uri.substring(0, uri.indexOf(Namespace.CALLBACK_FILE) + 3)));
            if (getUpnpService().getConfiguration().getNamespace().isEventCallbackPath(streamRequestMessage.getUri()) && ((UpnpRequest) streamRequestMessage.getOperation()).getMethod().equals(Method.NOTIFY)) {
                return createReceivingEvent(streamRequestMessage);
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Protocol for message type not found: ");
        stringBuilder.append(streamRequestMessage);
        throw new ProtocolCreationException(stringBuilder.toString());
    }

    public SendingNotificationAlive createSendingNotificationAlive(LocalDevice localDevice) {
        return new SendingNotificationAlive(getUpnpService(), localDevice);
    }

    public SendingNotificationByebye createSendingNotificationByebye(LocalDevice localDevice) {
        return new SendingNotificationByebye(getUpnpService(), localDevice);
    }

    public SendingSearch createSendingSearch(UpnpHeader upnpHeader, int i) {
        return new SendingSearch(getUpnpService(), upnpHeader, i);
    }

    public SendingAction createSendingAction(ActionInvocation actionInvocation, URL url) {
        return new SendingAction(getUpnpService(), actionInvocation, url);
    }

    public SendingSubscribe createSendingSubscribe(RemoteGENASubscription remoteGENASubscription) throws ProtocolCreationException {
        try {
            return new SendingSubscribe(getUpnpService(), remoteGENASubscription, getUpnpService().getRouter().getActiveStreamServers(((RemoteDeviceIdentity) ((RemoteDevice) ((RemoteService) remoteGENASubscription.getService()).getDevice()).getIdentity()).getDiscoveredOnLocalAddress()));
        } catch (RemoteGENASubscription remoteGENASubscription2) {
            throw new ProtocolCreationException("Failed to obtain local stream servers (for event callback URL creation) from router", remoteGENASubscription2);
        }
    }

    public SendingRenewal createSendingRenewal(RemoteGENASubscription remoteGENASubscription) {
        return new SendingRenewal(getUpnpService(), remoteGENASubscription);
    }

    public SendingUnsubscribe createSendingUnsubscribe(RemoteGENASubscription remoteGENASubscription) {
        return new SendingUnsubscribe(getUpnpService(), remoteGENASubscription);
    }

    public SendingEvent createSendingEvent(LocalGENASubscription localGENASubscription) {
        return new SendingEvent(getUpnpService(), localGENASubscription);
    }

    protected ReceivingRetrieval createReceivingRetrieval(StreamRequestMessage streamRequestMessage) {
        return new ReceivingRetrieval(getUpnpService(), streamRequestMessage);
    }

    protected ReceivingAction createReceivingAction(StreamRequestMessage streamRequestMessage) {
        return new ReceivingAction(getUpnpService(), streamRequestMessage);
    }

    protected ReceivingSubscribe createReceivingSubscribe(StreamRequestMessage streamRequestMessage) {
        return new ReceivingSubscribe(getUpnpService(), streamRequestMessage);
    }

    protected ReceivingUnsubscribe createReceivingUnsubscribe(StreamRequestMessage streamRequestMessage) {
        return new ReceivingUnsubscribe(getUpnpService(), streamRequestMessage);
    }

    protected ReceivingEvent createReceivingEvent(StreamRequestMessage streamRequestMessage) {
        return new ReceivingEvent(getUpnpService(), streamRequestMessage);
    }
}
