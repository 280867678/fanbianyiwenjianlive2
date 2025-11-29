package org.fourthline.cling.transport.spi;

import java.util.logging.Logger;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpResponse.Status;
import org.fourthline.cling.protocol.ProtocolFactory;
import org.fourthline.cling.protocol.ReceivingSync;
import org.seamless.util.Exceptions;

public abstract class UpnpStream implements Runnable {
    private static Logger log = Logger.getLogger(UpnpStream.class.getName());
    protected final ProtocolFactory protocolFactory;
    protected ReceivingSync syncProtocol;

    protected UpnpStream(ProtocolFactory protocolFactory) {
        this.protocolFactory = protocolFactory;
    }

    public ProtocolFactory getProtocolFactory() {
        return this.protocolFactory;
    }

    public StreamResponseMessage process(StreamRequestMessage streamRequestMessage) {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Processing stream request message: ");
        stringBuilder.append(streamRequestMessage);
        logger.fine(stringBuilder.toString());
        try {
            this.syncProtocol = getProtocolFactory().createReceivingSync(streamRequestMessage);
            streamRequestMessage = log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Running protocol for synchronous message processing: ");
            stringBuilder2.append(this.syncProtocol);
            streamRequestMessage.fine(stringBuilder2.toString());
            this.syncProtocol.run();
            streamRequestMessage = this.syncProtocol.getOutputMessage();
            if (streamRequestMessage == null) {
                log.finer("Protocol did not return any response message");
                return null;
            }
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Protocol returned response: ");
            stringBuilder.append(streamRequestMessage);
            logger.finer(stringBuilder.toString());
            return streamRequestMessage;
        } catch (StreamRequestMessage streamRequestMessage2) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Processing stream request failed - ");
            stringBuilder.append(Exceptions.unwrap(streamRequestMessage2).toString());
            logger.warning(stringBuilder.toString());
            return new StreamResponseMessage(Status.NOT_IMPLEMENTED);
        }
    }

    protected void responseSent(StreamResponseMessage streamResponseMessage) {
        ReceivingSync receivingSync = this.syncProtocol;
        if (receivingSync != null) {
            receivingSync.responseSent(streamResponseMessage);
        }
    }

    protected void responseException(Throwable th) {
        ReceivingSync receivingSync = this.syncProtocol;
        if (receivingSync != null) {
            receivingSync.responseException(th);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
