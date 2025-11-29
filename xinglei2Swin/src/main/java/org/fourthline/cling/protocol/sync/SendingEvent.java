package org.fourthline.cling.protocol.sync;

import java.net.URL;
import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.gena.LocalGENASubscription;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.gena.OutgoingEventRequestMessage;
import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;
import org.fourthline.cling.protocol.SendingSync;
import org.fourthline.cling.transport.RouterException;

public class SendingEvent extends SendingSync<OutgoingEventRequestMessage, StreamResponseMessage> {
    private static final Logger log = Logger.getLogger(SendingEvent.class.getName());
    protected final UnsignedIntegerFourBytes currentSequence;
    protected final OutgoingEventRequestMessage[] requestMessages;
    protected final String subscriptionId;

    public SendingEvent(UpnpService upnpService, LocalGENASubscription localGENASubscription) {
        super(upnpService, null);
        this.subscriptionId = localGENASubscription.getSubscriptionId();
        this.requestMessages = new OutgoingEventRequestMessage[localGENASubscription.getCallbackURLs().size()];
        int i = 0;
        for (URL outgoingEventRequestMessage : localGENASubscription.getCallbackURLs()) {
            this.requestMessages[i] = new OutgoingEventRequestMessage(localGENASubscription, outgoingEventRequestMessage);
            getUpnpService().getConfiguration().getGenaEventProcessor().writeBody(this.requestMessages[i]);
            i++;
        }
        this.currentSequence = localGENASubscription.getCurrentSequence();
        localGENASubscription.incrementSequence();
    }

    protected StreamResponseMessage executeSync() throws RouterException {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Sending event for subscription: ");
        stringBuilder.append(this.subscriptionId);
        logger.fine(stringBuilder.toString());
        StreamResponseMessage streamResponseMessage = null;
        for (StreamRequestMessage streamRequestMessage : this.requestMessages) {
            Logger logger2;
            StringBuilder stringBuilder2;
            if (this.currentSequence.getValue().longValue() == 0) {
                logger2 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Sending initial event message to callback URL: ");
                stringBuilder2.append(streamRequestMessage.getUri());
                logger2.fine(stringBuilder2.toString());
            } else {
                logger2 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Sending event message '");
                stringBuilder2.append(this.currentSequence);
                stringBuilder2.append("' to callback URL: ");
                stringBuilder2.append(streamRequestMessage.getUri());
                logger2.fine(stringBuilder2.toString());
            }
            streamResponseMessage = getUpnpService().getRouter().send(streamRequestMessage);
            logger2 = log;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Received event callback response: ");
            stringBuilder2.append(streamResponseMessage);
            logger2.fine(stringBuilder2.toString());
        }
        return streamResponseMessage;
    }
}
