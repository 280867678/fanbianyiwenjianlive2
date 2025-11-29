package org.fourthline.cling.protocol.sync;

import java.net.URI;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.UpnpResponse.Status;
import org.fourthline.cling.model.message.header.ContentTypeHeader;
import org.fourthline.cling.model.message.header.ServerHeader;
import org.fourthline.cling.model.message.header.UpnpHeader.Type;
import org.fourthline.cling.model.meta.Icon;
import org.fourthline.cling.model.meta.LocalDevice;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.resource.DeviceDescriptorResource;
import org.fourthline.cling.model.resource.IconResource;
import org.fourthline.cling.model.resource.Resource;
import org.fourthline.cling.model.resource.ServiceDescriptorResource;
import org.fourthline.cling.protocol.ReceivingSync;
import org.fourthline.cling.transport.RouterException;
import org.seamless.util.Exceptions;

public class ReceivingRetrieval extends ReceivingSync<StreamRequestMessage, StreamResponseMessage> {
    private static final Logger log = Logger.getLogger(ReceivingRetrieval.class.getName());

    protected Resource onResourceNotFound(URI uri) {
        return null;
    }

    public ReceivingRetrieval(UpnpService upnpService, StreamRequestMessage streamRequestMessage) {
        super(upnpService, streamRequestMessage);
    }

    protected StreamResponseMessage executeSync() throws RouterException {
        if (((StreamRequestMessage) getInputMessage()).hasHostHeader()) {
            URI uri = ((UpnpRequest) ((StreamRequestMessage) getInputMessage()).getOperation()).getURI();
            Resource resource = getUpnpService().getRegistry().getResource(uri);
            if (resource == null) {
                resource = onResourceNotFound(uri);
                if (resource == null) {
                    Logger logger = log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("No local resource found: ");
                    stringBuilder.append(getInputMessage());
                    logger.fine(stringBuilder.toString());
                    return null;
                }
            }
            return createResponse(uri, resource);
        }
        logger = log;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Ignoring message, missing HOST header: ");
        stringBuilder.append(getInputMessage());
        logger.fine(stringBuilder.toString());
        return new StreamResponseMessage(new UpnpResponse(Status.PRECONDITION_FAILED));
    }

    protected StreamResponseMessage createResponse(URI uri, Resource resource) {
        StringBuilder stringBuilder;
        try {
            Logger logger;
            StringBuilder stringBuilder2;
            if (DeviceDescriptorResource.class.isAssignableFrom(resource.getClass())) {
                logger = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Found local device matching relative request URI: ");
                stringBuilder2.append(uri);
                logger.fine(stringBuilder2.toString());
                resource = new StreamResponseMessage(getUpnpService().getConfiguration().getDeviceDescriptorBinderUDA10().generate((LocalDevice) resource.getModel(), getRemoteClientInfo(), getUpnpService().getConfiguration().getNamespace()), new ContentTypeHeader(ContentTypeHeader.DEFAULT_CONTENT_TYPE));
            } else if (ServiceDescriptorResource.class.isAssignableFrom(resource.getClass())) {
                logger = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Found local service matching relative request URI: ");
                stringBuilder2.append(uri);
                logger.fine(stringBuilder2.toString());
                resource = new StreamResponseMessage(getUpnpService().getConfiguration().getServiceDescriptorBinderUDA10().generate((LocalService) resource.getModel()), new ContentTypeHeader(ContentTypeHeader.DEFAULT_CONTENT_TYPE));
            } else if (IconResource.class.isAssignableFrom(resource.getClass())) {
                logger = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Found local icon matching relative request URI: ");
                stringBuilder2.append(uri);
                logger.fine(stringBuilder2.toString());
                Icon icon = (Icon) resource.getModel();
                resource = new StreamResponseMessage(icon.getData(), icon.getMimeType());
            } else {
                uri = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Ignoring GET for found local resource: ");
                stringBuilder.append(resource);
                uri.fine(stringBuilder.toString());
                return null;
            }
        } catch (URI uri2) {
            resource = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Error generating requested device/service descriptor: ");
            stringBuilder.append(uri2.toString());
            resource.warning(stringBuilder.toString());
            log.log(Level.WARNING, "Exception root cause: ", Exceptions.unwrap(uri2));
            resource = new StreamResponseMessage(Status.INTERNAL_SERVER_ERROR);
        }
        resource.getHeaders().add(Type.SERVER, new ServerHeader());
        return resource;
    }
}
