package org.fourthline.cling.model;

import java.net.URI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.Icon;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.resource.Resource;
import org.seamless.util.URIUtil;

public class Namespace {
    public static final String CALLBACK_FILE = "/cb";
    public static final String CONTROL = "/action";
    public static final String DESCRIPTOR_FILE = "/desc";
    public static final String DEVICE = "/dev";
    public static final String EVENTS = "/event";
    public static final String SERVICE = "/svc";
    private static final Logger log = Logger.getLogger(Namespace.class.getName());
    protected final URI basePath;
    protected final String decodedPath;

    public Namespace() {
        this("");
    }

    public Namespace(String str) {
        this(URI.create(str));
    }

    public Namespace(URI uri) {
        this.basePath = uri;
        this.decodedPath = uri.getPath();
    }

    public URI getBasePath() {
        return this.basePath;
    }

    public URI getPath(Device device) {
        return appendPathToBaseURI(getDevicePath(device));
    }

    public URI getPath(Service service) {
        return appendPathToBaseURI(getServicePath(service));
    }

    public URI getDescriptorPath(Device device) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getDevicePath(device.getRoot()));
        stringBuilder.append(DESCRIPTOR_FILE);
        return appendPathToBaseURI(stringBuilder.toString());
    }

    public String getDescriptorPathString(Device device) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.decodedPath);
        stringBuilder.append(getDevicePath(device.getRoot()));
        stringBuilder.append(DESCRIPTOR_FILE);
        return stringBuilder.toString();
    }

    public URI getDescriptorPath(Service service) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getServicePath(service));
        stringBuilder.append(DESCRIPTOR_FILE);
        return appendPathToBaseURI(stringBuilder.toString());
    }

    public URI getControlPath(Service service) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getServicePath(service));
        stringBuilder.append(CONTROL);
        return appendPathToBaseURI(stringBuilder.toString());
    }

    public URI getIconPath(Icon icon) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getDevicePath(icon.getDevice()));
        stringBuilder.append("/");
        stringBuilder.append(icon.getUri().toString());
        return appendPathToBaseURI(stringBuilder.toString());
    }

    public URI getEventSubscriptionPath(Service service) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getServicePath(service));
        stringBuilder.append(EVENTS);
        return appendPathToBaseURI(stringBuilder.toString());
    }

    public URI getEventCallbackPath(Service service) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getServicePath(service));
        stringBuilder.append(EVENTS);
        stringBuilder.append(CALLBACK_FILE);
        return appendPathToBaseURI(stringBuilder.toString());
    }

    public String getEventCallbackPathString(Service service) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.decodedPath);
        stringBuilder.append(getServicePath(service));
        stringBuilder.append(EVENTS);
        stringBuilder.append(CALLBACK_FILE);
        return stringBuilder.toString();
    }

    public URI prefixIfRelative(Device device, URI uri) {
        if (!uri.isAbsolute()) {
            String str = "/";
            if (!uri.getPath().startsWith(str)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(getDevicePath(device));
                stringBuilder.append(str);
                stringBuilder.append(uri);
                return appendPathToBaseURI(stringBuilder.toString());
            }
        }
        return uri;
    }

    public boolean isControlPath(URI uri) {
        return uri.toString().endsWith(CONTROL);
    }

    public boolean isEventSubscriptionPath(URI uri) {
        return uri.toString().endsWith(EVENTS);
    }

    public boolean isEventCallbackPath(URI uri) {
        return uri.toString().endsWith(CALLBACK_FILE);
    }

    public Resource[] getResources(Device device) throws ValidationException {
        if (!device.isRoot()) {
            return null;
        }
        Set hashSet = new HashSet();
        List arrayList = new ArrayList();
        log.fine("Discovering local resources of device graph");
        for (Object obj : device.discoverResources(this)) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Discovered: ");
            stringBuilder.append(obj);
            logger.finer(stringBuilder.toString());
            if (!hashSet.add(obj)) {
                log.finer("Local resource already exists, queueing validation error");
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Local URI namespace conflict between resources of device: ");
                stringBuilder2.append(obj);
                arrayList.add(new ValidationError(Namespace.class, "resources", stringBuilder2.toString()));
            }
        }
        if (arrayList.size() <= null) {
            return (Resource[]) hashSet.toArray(new Resource[hashSet.size()]);
        }
        throw new ValidationException("Validation of device graph failed, call getErrors() on exception", arrayList);
    }

    protected java.net.URI appendPathToBaseURI(java.lang.String r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r8 = new java.net.URI;	 Catch:{ URISyntaxException -> 0x002d }
        r0 = r9.basePath;	 Catch:{ URISyntaxException -> 0x002d }
        r1 = r0.getScheme();	 Catch:{ URISyntaxException -> 0x002d }
        r2 = 0;	 Catch:{ URISyntaxException -> 0x002d }
        r0 = r9.basePath;	 Catch:{ URISyntaxException -> 0x002d }
        r3 = r0.getHost();	 Catch:{ URISyntaxException -> 0x002d }
        r0 = r9.basePath;	 Catch:{ URISyntaxException -> 0x002d }
        r4 = r0.getPort();	 Catch:{ URISyntaxException -> 0x002d }
        r0 = new java.lang.StringBuilder;	 Catch:{ URISyntaxException -> 0x002d }
        r0.<init>();	 Catch:{ URISyntaxException -> 0x002d }
        r5 = r9.decodedPath;	 Catch:{ URISyntaxException -> 0x002d }
        r0.append(r5);	 Catch:{ URISyntaxException -> 0x002d }
        r0.append(r10);	 Catch:{ URISyntaxException -> 0x002d }
        r5 = r0.toString();	 Catch:{ URISyntaxException -> 0x002d }
        r6 = 0;	 Catch:{ URISyntaxException -> 0x002d }
        r7 = 0;	 Catch:{ URISyntaxException -> 0x002d }
        r0 = r8;	 Catch:{ URISyntaxException -> 0x002d }
        r0.<init>(r1, r2, r3, r4, r5, r6, r7);	 Catch:{ URISyntaxException -> 0x002d }
        return r8;
    L_0x002d:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r9.basePath;
        r0.append(r1);
        r0.append(r10);
        r10 = r0.toString();
        r10 = java.net.URI.create(r10);
        return r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.Namespace.appendPathToBaseURI(java.lang.String):java.net.URI");
    }

    protected String getDevicePath(Device device) {
        if (device.getIdentity().getUdn() != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(DEVICE);
            stringBuilder.append("/");
            stringBuilder.append(URIUtil.encodePathSegment(device.getIdentity().getUdn().getIdentifierString()));
            return stringBuilder.toString();
        }
        throw new IllegalStateException("Can't generate local URI prefix without UDN");
    }

    protected String getServicePath(Service service) {
        if (service.getServiceId() != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(SERVICE);
            String str = "/";
            stringBuilder.append(str);
            stringBuilder.append(service.getServiceId().getNamespace());
            stringBuilder.append(str);
            stringBuilder.append(service.getServiceId().getId());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(getDevicePath(service.getDevice()));
            stringBuilder2.append(stringBuilder.toString());
            return stringBuilder2.toString();
        }
        throw new IllegalStateException("Can't generate local URI prefix without service ID");
    }
}
