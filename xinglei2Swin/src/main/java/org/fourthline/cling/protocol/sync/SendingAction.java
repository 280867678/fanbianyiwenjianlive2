package org.fourthline.cling.protocol.sync;

import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.action.ActionCancelledException;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.UpnpResponse.Status;
import org.fourthline.cling.model.message.control.IncomingActionResponseMessage;
import org.fourthline.cling.model.message.control.OutgoingActionRequestMessage;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.types.ErrorCode;
import org.fourthline.cling.protocol.SendingSync;
import org.fourthline.cling.transport.RouterException;
import org.seamless.util.Exceptions;

public class SendingAction extends SendingSync<OutgoingActionRequestMessage, IncomingActionResponseMessage> {
    private static final Logger log = Logger.getLogger(SendingAction.class.getName());
    protected final ActionInvocation actionInvocation;

    public SendingAction(UpnpService upnpService, ActionInvocation actionInvocation, URL url) {
        super(upnpService, new OutgoingActionRequestMessage(actionInvocation, url));
        this.actionInvocation = actionInvocation;
    }

    protected IncomingActionResponseMessage executeSync() throws RouterException {
        return invokeRemote((OutgoingActionRequestMessage) getInputMessage());
    }

    protected IncomingActionResponseMessage invokeRemote(OutgoingActionRequestMessage outgoingActionRequestMessage) throws RouterException {
        UpnpMessage incomingActionResponseMessage;
        Logger logger;
        Device device = this.actionInvocation.getAction().getService().getDevice();
        Logger logger2 = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Sending outgoing action call '");
        stringBuilder.append(this.actionInvocation.getAction().getName());
        stringBuilder.append("' to remote service of: ");
        stringBuilder.append(device);
        logger2.fine(stringBuilder.toString());
        try {
            StreamResponseMessage sendRemoteRequest = sendRemoteRequest(outgoingActionRequestMessage);
            if (sendRemoteRequest == null) {
                log.fine("No connection or no no response received, returning null");
                this.actionInvocation.setFailure(new ActionException(ErrorCode.ACTION_FAILED, "Connection error or no response received"));
                return null;
            }
            incomingActionResponseMessage = new IncomingActionResponseMessage(sendRemoteRequest);
            try {
                if (incomingActionResponseMessage.isFailedNonRecoverable() == null) {
                    if (incomingActionResponseMessage.isFailedRecoverable() != null) {
                        handleResponseFailure(incomingActionResponseMessage);
                    } else {
                        handleResponse(incomingActionResponseMessage);
                    }
                    return incomingActionResponseMessage;
                }
                outgoingActionRequestMessage = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Response was a non-recoverable failure: ");
                stringBuilder2.append(incomingActionResponseMessage);
                outgoingActionRequestMessage.fine(stringBuilder2.toString());
                ErrorCode errorCode = ErrorCode.ACTION_FAILED;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Non-recoverable remote execution failure: ");
                stringBuilder.append(((UpnpResponse) incomingActionResponseMessage.getOperation()).getResponseDetails());
                throw new ActionException(errorCode, stringBuilder.toString());
            } catch (ActionException e) {
                outgoingActionRequestMessage = e;
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Remote action invocation failed, returning Internal Server Error message: ");
                stringBuilder.append(outgoingActionRequestMessage.getMessage());
                logger.fine(stringBuilder.toString());
                this.actionInvocation.setFailure(outgoingActionRequestMessage);
                if (incomingActionResponseMessage != null) {
                    if (((UpnpResponse) incomingActionResponseMessage.getOperation()).isFailed() == null) {
                        return incomingActionResponseMessage;
                    }
                }
                return new IncomingActionResponseMessage(new UpnpResponse(Status.INTERNAL_SERVER_ERROR));
            }
        } catch (ActionException e2) {
            outgoingActionRequestMessage = e2;
            incomingActionResponseMessage = null;
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Remote action invocation failed, returning Internal Server Error message: ");
            stringBuilder.append(outgoingActionRequestMessage.getMessage());
            logger.fine(stringBuilder.toString());
            this.actionInvocation.setFailure(outgoingActionRequestMessage);
            if (incomingActionResponseMessage != null) {
                if (((UpnpResponse) incomingActionResponseMessage.getOperation()).isFailed() == null) {
                    return incomingActionResponseMessage;
                }
            }
            return new IncomingActionResponseMessage(new UpnpResponse(Status.INTERNAL_SERVER_ERROR));
        }
    }

    protected StreamResponseMessage sendRemoteRequest(OutgoingActionRequestMessage outgoingActionRequestMessage) throws ActionException, RouterException {
        Logger logger;
        StringBuilder stringBuilder;
        try {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Writing SOAP request body of: ");
            stringBuilder.append(outgoingActionRequestMessage);
            logger.fine(stringBuilder.toString());
            getUpnpService().getConfiguration().getSoapActionProcessor().writeBody(outgoingActionRequestMessage, this.actionInvocation);
            log.fine("Sending SOAP body of message as stream to remote device");
            return getUpnpService().getRouter().send(outgoingActionRequestMessage);
        } catch (OutgoingActionRequestMessage outgoingActionRequestMessage2) {
            Throwable unwrap = Exceptions.unwrap(outgoingActionRequestMessage2);
            if (unwrap instanceof InterruptedException) {
                if (log.isLoggable(Level.FINE) != null) {
                    outgoingActionRequestMessage2 = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Sending action request message was interrupted: ");
                    stringBuilder.append(unwrap);
                    outgoingActionRequestMessage2.fine(stringBuilder.toString());
                }
                throw new ActionCancelledException((InterruptedException) unwrap);
            }
            throw outgoingActionRequestMessage2;
        } catch (OutgoingActionRequestMessage outgoingActionRequestMessage22) {
            if (log.isLoggable(Level.FINE)) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Error writing SOAP body: ");
                stringBuilder.append(outgoingActionRequestMessage22);
                logger.fine(stringBuilder.toString());
                log.log(Level.FINE, "Exception root cause: ", Exceptions.unwrap(outgoingActionRequestMessage22));
            }
            ErrorCode errorCode = ErrorCode.ACTION_FAILED;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Error writing request message. ");
            stringBuilder2.append(outgoingActionRequestMessage22.getMessage());
            throw new ActionException(errorCode, stringBuilder2.toString());
        }
    }

    protected void handleResponse(IncomingActionResponseMessage incomingActionResponseMessage) throws ActionException {
        Logger logger;
        StringBuilder stringBuilder;
        try {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Received response for outgoing call, reading SOAP response body: ");
            stringBuilder.append(incomingActionResponseMessage);
            logger.fine(stringBuilder.toString());
            getUpnpService().getConfiguration().getSoapActionProcessor().readBody(incomingActionResponseMessage, this.actionInvocation);
        } catch (IncomingActionResponseMessage incomingActionResponseMessage2) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Error reading SOAP body: ");
            stringBuilder.append(incomingActionResponseMessage2);
            logger.fine(stringBuilder.toString());
            log.log(Level.FINE, "Exception root cause: ", Exceptions.unwrap(incomingActionResponseMessage2));
            ErrorCode errorCode = ErrorCode.ACTION_FAILED;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Error reading SOAP response message. ");
            stringBuilder2.append(incomingActionResponseMessage2.getMessage());
            throw new ActionException(errorCode, stringBuilder2.toString(), false);
        }
    }

    protected void handleResponseFailure(IncomingActionResponseMessage incomingActionResponseMessage) throws ActionException {
        try {
            log.fine("Received response with Internal Server Error, reading SOAP failure message");
            getUpnpService().getConfiguration().getSoapActionProcessor().readBody(incomingActionResponseMessage, this.actionInvocation);
        } catch (IncomingActionResponseMessage incomingActionResponseMessage2) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error reading SOAP body: ");
            stringBuilder.append(incomingActionResponseMessage2);
            logger.fine(stringBuilder.toString());
            log.log(Level.FINE, "Exception root cause: ", Exceptions.unwrap(incomingActionResponseMessage2));
            ErrorCode errorCode = ErrorCode.ACTION_FAILED;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Error reading SOAP response failure message. ");
            stringBuilder2.append(incomingActionResponseMessage2.getMessage());
            throw new ActionException(errorCode, stringBuilder2.toString(), false);
        }
    }
}
