package org.fourthline.cling.protocol.sync;

import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.gena.RemoteGENASubscription;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.gena.OutgoingUnsubscribeRequestMessage;
import org.fourthline.cling.model.meta.RemoteService;
import org.fourthline.cling.protocol.SendingSync;
import org.fourthline.cling.transport.RouterException;

public class SendingUnsubscribe extends SendingSync<OutgoingUnsubscribeRequestMessage, StreamResponseMessage> {
    private static final Logger log = Logger.getLogger(SendingUnsubscribe.class.getName());
    protected final RemoteGENASubscription subscription;

    public SendingUnsubscribe(UpnpService upnpService, RemoteGENASubscription remoteGENASubscription) {
        super(upnpService, new OutgoingUnsubscribeRequestMessage(remoteGENASubscription, upnpService.getConfiguration().getEventSubscriptionHeaders((RemoteService) remoteGENASubscription.getService())));
        this.subscription = remoteGENASubscription;
    }

    protected StreamResponseMessage executeSync() throws RouterException {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Sending unsubscribe request: ");
        stringBuilder.append(getInputMessage());
        logger.fine(stringBuilder.toString());
        try {
            StreamResponseMessage send = getUpnpService().getRouter().send(getInputMessage());
            onUnsubscribe(send);
            return send;
        } catch (Throwable th) {
            onUnsubscribe(null);
        }
    }

    protected void onUnsubscribe(final StreamResponseMessage streamResponseMessage) {
        getUpnpService().getRegistry().removeRemoteSubscription(this.subscription);
        getUpnpService().getConfiguration().getRegistryListenerExecutor().execute(new Runnable() {
            public void run() {
                UpnpMessage upnpMessage = streamResponseMessage;
                if (upnpMessage == null) {
                    SendingUnsubscribe.log.fine("Unsubscribe failed, no response received");
                    SendingUnsubscribe.this.subscription.end(CancelReason.UNSUBSCRIBE_FAILED, null);
                } else if (((UpnpResponse) upnpMessage.getOperation()).isFailed()) {
                    r0 = SendingUnsubscribe.log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unsubscribe failed, response was: ");
                    stringBuilder.append(streamResponseMessage);
                    r0.fine(stringBuilder.toString());
                    SendingUnsubscribe.this.subscription.end(CancelReason.UNSUBSCRIBE_FAILED, (UpnpResponse) streamResponseMessage.getOperation());
                } else {
                    r0 = SendingUnsubscribe.log;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Unsubscribe successful, response was: ");
                    stringBuilder2.append(streamResponseMessage);
                    r0.fine(stringBuilder2.toString());
                    SendingUnsubscribe.this.subscription.end(null, (UpnpResponse) streamResponseMessage.getOperation());
                }
            }
        });
    }
}
