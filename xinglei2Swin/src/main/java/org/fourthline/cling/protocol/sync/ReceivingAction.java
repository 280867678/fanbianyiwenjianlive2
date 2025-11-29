package org.fourthline.cling.protocol.sync;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.action.ActionCancelledException;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.action.RemoteActionInvocation;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.UpnpResponse.Status;
import org.fourthline.cling.model.message.control.ActionRequestMessage;
import org.fourthline.cling.model.message.control.IncomingActionRequestMessage;
import org.fourthline.cling.model.message.control.OutgoingActionResponseMessage;
import org.fourthline.cling.model.message.header.ContentTypeHeader;
import org.fourthline.cling.model.message.header.UpnpHeader.Type;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.resource.ServiceControlResource;
import org.fourthline.cling.model.types.ErrorCode;
import org.fourthline.cling.protocol.ReceivingSync;
import org.fourthline.cling.transport.RouterException;
import org.seamless.util.Exceptions;

public class ReceivingAction extends ReceivingSync<StreamRequestMessage, StreamResponseMessage> {
    private static final Logger log = Logger.getLogger(ReceivingAction.class.getName());

    public ReceivingAction(UpnpService upnpService, StreamRequestMessage streamRequestMessage) {
        super(upnpService, streamRequestMessage);
    }

    protected StreamResponseMessage executeSync() throws RouterException {
        Logger logger;
        ActionException e;
        ContentTypeHeader contentTypeHeader = (ContentTypeHeader) ((StreamRequestMessage) getInputMessage()).getHeaders().getFirstHeader(Type.CONTENT_TYPE, ContentTypeHeader.class);
        StringBuilder stringBuilder;
        if (contentTypeHeader == null || contentTypeHeader.isUDACompliantXML()) {
            Logger logger2;
            if (contentTypeHeader == null) {
                logger2 = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Received without Content-Type: ");
                stringBuilder2.append(getInputMessage());
                logger2.warning(stringBuilder2.toString());
            }
            ServiceControlResource serviceControlResource = (ServiceControlResource) getUpnpService().getRegistry().getResource(ServiceControlResource.class, ((StreamRequestMessage) getInputMessage()).getUri());
            if (serviceControlResource == null) {
                logger2 = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("No local resource found: ");
                stringBuilder.append(getInputMessage());
                logger2.fine(stringBuilder.toString());
                return null;
            }
            ActionInvocation remoteActionInvocation;
            Object outgoingActionResponseMessage;
            Logger logger3 = log;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Found local action resource matching relative request URI: ");
            stringBuilder3.append(((StreamRequestMessage) getInputMessage()).getUri());
            logger3.fine(stringBuilder3.toString());
            try {
                ActionRequestMessage incomingActionRequestMessage = new IncomingActionRequestMessage((StreamRequestMessage) getInputMessage(), (LocalService) serviceControlResource.getModel());
                Logger logger4 = log;
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("Created incoming action request message: ");
                stringBuilder4.append(incomingActionRequestMessage);
                logger4.finer(stringBuilder4.toString());
                remoteActionInvocation = new RemoteActionInvocation(incomingActionRequestMessage.getAction(), getRemoteClientInfo());
                log.fine("Reading body of request message");
                getUpnpService().getConfiguration().getSoapActionProcessor().readBody(incomingActionRequestMessage, remoteActionInvocation);
                logger3 = log;
                stringBuilder4 = new StringBuilder();
                stringBuilder4.append("Executing on local service: ");
                stringBuilder4.append(remoteActionInvocation);
                logger3.fine(stringBuilder4.toString());
                ((LocalService) serviceControlResource.getModel()).getExecutor(remoteActionInvocation.getAction()).execute(remoteActionInvocation);
                if (remoteActionInvocation.getFailure() == null) {
                    outgoingActionResponseMessage = new OutgoingActionResponseMessage(remoteActionInvocation.getAction());
                } else if (remoteActionInvocation.getFailure() instanceof ActionCancelledException) {
                    log.fine("Action execution was cancelled, returning 404 to client");
                    return null;
                } else {
                    outgoingActionResponseMessage = new OutgoingActionResponseMessage(Status.INTERNAL_SERVER_ERROR, remoteActionInvocation.getAction());
                }
            } catch (ActionException e2) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Error executing local action: ");
                stringBuilder.append(e2);
                logger.finer(stringBuilder.toString());
                remoteActionInvocation = new RemoteActionInvocation(e2, getRemoteClientInfo());
                outgoingActionResponseMessage = new OutgoingActionResponseMessage(Status.INTERNAL_SERVER_ERROR);
            } catch (Throwable e3) {
                logger = log;
                Level level = Level.WARNING;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Error reading action request XML body: ");
                stringBuilder3.append(e3.toString());
                logger.log(level, stringBuilder3.toString(), Exceptions.unwrap(e3));
                if (Exceptions.unwrap(e3) instanceof ActionException) {
                    e2 = (ActionException) Exceptions.unwrap(e3);
                } else {
                    e2 = new ActionException(ErrorCode.ACTION_FAILED, e3.getMessage());
                }
                remoteActionInvocation = new RemoteActionInvocation(e2, getRemoteClientInfo());
                outgoingActionResponseMessage = new OutgoingActionResponseMessage(Status.INTERNAL_SERVER_ERROR);
            }
            try {
                log.fine("Writing body of response message");
                getUpnpService().getConfiguration().getSoapActionProcessor().writeBody(outgoingActionResponseMessage, remoteActionInvocation);
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Returning finished response message: ");
                stringBuilder.append(outgoingActionResponseMessage);
                logger.fine(stringBuilder.toString());
                return outgoingActionResponseMessage;
            } catch (Throwable e32) {
                log.warning("Failure writing body of response message, sending '500 Internal Server Error' without body");
                log.log(Level.WARNING, "Exception root cause: ", Exceptions.unwrap(e32));
                return new StreamResponseMessage(Status.INTERNAL_SERVER_ERROR);
            }
        }
        logger = log;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Received invalid Content-Type '");
        stringBuilder.append(contentTypeHeader);
        stringBuilder.append("': ");
        stringBuilder.append(getInputMessage());
        logger.warning(stringBuilder.toString());
        return new StreamResponseMessage(new UpnpResponse(Status.UNSUPPORTED_MEDIA_TYPE));
    }
}
