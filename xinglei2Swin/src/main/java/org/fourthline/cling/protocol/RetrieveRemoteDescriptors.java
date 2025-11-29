package org.fourthline.cling.protocol;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.binding.xml.DescriptorBindingException;
import org.fourthline.cling.model.ValidationError;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpRequest.Method;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.Icon;
import org.fourthline.cling.model.meta.RemoteDevice;
import org.fourthline.cling.model.meta.RemoteDeviceIdentity;
import org.fourthline.cling.model.meta.RemoteService;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.types.ServiceType;
import org.fourthline.cling.model.types.UDN;
import org.fourthline.cling.registry.RegistrationException;
import org.fourthline.cling.registry.Registry;
import org.fourthline.cling.transport.RouterException;
import org.seamless.util.Exceptions;

public class RetrieveRemoteDescriptors implements Runnable {
    private static final Set<URL> activeRetrievals = new CopyOnWriteArraySet();
    private static final Logger log = Logger.getLogger(RetrieveRemoteDescriptors.class.getName());
    protected List<UDN> errorsAlreadyLogged = new ArrayList();
    private RemoteDevice rd;
    private final UpnpService upnpService;

    public RetrieveRemoteDescriptors(UpnpService upnpService, RemoteDevice remoteDevice) {
        this.upnpService = upnpService;
        this.rd = remoteDevice;
    }

    public UpnpService getUpnpService() {
        return this.upnpService;
    }

    public void run() {
        URL descriptorURL = ((RemoteDeviceIdentity) this.rd.getIdentity()).getDescriptorURL();
        Logger logger;
        StringBuilder stringBuilder;
        if (activeRetrievals.contains(descriptorURL)) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Exiting early, active retrieval for URL already in progress: ");
            stringBuilder.append(descriptorURL);
            logger.finer(stringBuilder.toString());
        } else if (getUpnpService().getRegistry().getRemoteDevice(((RemoteDeviceIdentity) this.rd.getIdentity()).getUdn(), true) != null) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Exiting early, already discovered: ");
            stringBuilder.append(descriptorURL);
            logger.finer(stringBuilder.toString());
        } else {
            try {
                activeRetrievals.add(descriptorURL);
                describe();
            } catch (Throwable e) {
                Logger logger2 = log;
                Level level = Level.WARNING;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Descriptor retrieval failed: ");
                stringBuilder2.append(descriptorURL);
                logger2.log(level, stringBuilder2.toString(), e);
            } catch (Throwable th) {
                activeRetrievals.remove(descriptorURL);
            }
            activeRetrievals.remove(descriptorURL);
        }
    }

    protected void describe() throws RouterException {
        String str = "Device descriptor retrieval failed: ";
        if (getUpnpService().getRouter() == null) {
            log.warning("Router not yet initialized");
            return;
        }
        Logger logger;
        StringBuilder stringBuilder;
        try {
            UpnpMessage streamRequestMessage = new StreamRequestMessage(Method.GET, ((RemoteDeviceIdentity) this.rd.getIdentity()).getDescriptorURL());
            Map descriptorRetrievalHeaders = getUpnpService().getConfiguration().getDescriptorRetrievalHeaders((RemoteDeviceIdentity) this.rd.getIdentity());
            if (descriptorRetrievalHeaders != null) {
                streamRequestMessage.getHeaders().putAll(descriptorRetrievalHeaders);
            }
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Sending device descriptor retrieval message: ");
            stringBuilder.append(streamRequestMessage);
            logger.fine(stringBuilder.toString());
            streamRequestMessage = getUpnpService().getRouter().send(streamRequestMessage);
            Logger logger2;
            StringBuilder stringBuilder2;
            if (streamRequestMessage == null) {
                logger2 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Device descriptor retrieval failed, no response: ");
                stringBuilder2.append(((RemoteDeviceIdentity) this.rd.getIdentity()).getDescriptorURL());
                logger2.warning(stringBuilder2.toString());
            } else if (((UpnpResponse) streamRequestMessage.getOperation()).isFailed()) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(((RemoteDeviceIdentity) this.rd.getIdentity()).getDescriptorURL());
                stringBuilder.append(", ");
                stringBuilder.append(((UpnpResponse) streamRequestMessage.getOperation()).getResponseDetails());
                logger.warning(stringBuilder.toString());
            } else {
                if (!streamRequestMessage.isContentTypeTextUDA()) {
                    logger2 = log;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Received device descriptor without or with invalid Content-Type: ");
                    stringBuilder3.append(((RemoteDeviceIdentity) this.rd.getIdentity()).getDescriptorURL());
                    logger2.fine(stringBuilder3.toString());
                }
                str = streamRequestMessage.getBodyString();
                if (str != null) {
                    if (str.length() != 0) {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Received root device descriptor: ");
                        stringBuilder.append(streamRequestMessage);
                        logger.fine(stringBuilder.toString());
                        describe(str);
                        return;
                    }
                }
                logger2 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Received empty device descriptor:");
                stringBuilder2.append(((RemoteDeviceIdentity) this.rd.getIdentity()).getDescriptorURL());
                logger2.warning(stringBuilder2.toString());
            }
        } catch (IllegalArgumentException e) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(((RemoteDeviceIdentity) this.rd.getIdentity()).getDescriptorURL());
            stringBuilder.append(", possibly invalid URL: ");
            stringBuilder.append(e);
            logger.warning(stringBuilder.toString());
        }
    }

    protected void describe(String str) throws RouterException {
        Logger logger;
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2;
        Logger logger2;
        Exception e;
        Throwable e2;
        Exception e3;
        String str2 = "Cause was: ";
        boolean z = false;
        try {
            str = (RemoteDevice) getUpnpService().getConfiguration().getDeviceDescriptorBinderUDA10().describe(this.rd, str);
            try {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Remote device described (without services) notifying listeners: ");
                stringBuilder.append(str);
                logger.fine(stringBuilder.toString());
                z = getUpnpService().getRegistry().notifyDiscoveryStart(str);
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Hydrating described device's services: ");
                stringBuilder.append(str);
                logger.fine(stringBuilder.toString());
                RemoteDevice describeServices = describeServices(str);
                if (describeServices == null) {
                    String str3 = "Device service description failed: ";
                    if (!this.errorsAlreadyLogged.contains(((RemoteDeviceIdentity) this.rd.getIdentity()).getUdn())) {
                        this.errorsAlreadyLogged.add(((RemoteDeviceIdentity) this.rd.getIdentity()).getUdn());
                        logger = log;
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str3);
                        stringBuilder2.append(this.rd);
                        logger.warning(stringBuilder2.toString());
                    }
                    if (z) {
                        Registry registry = getUpnpService().getRegistry();
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(str3);
                        stringBuilder3.append(this.rd);
                        registry.notifyDiscoveryFailure(str, new DescriptorBindingException(stringBuilder3.toString()));
                    }
                    return;
                }
                logger2 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Adding fully hydrated remote device to registry: ");
                stringBuilder2.append(describeServices);
                logger2.fine(stringBuilder2.toString());
                getUpnpService().getRegistry().addDevice(describeServices);
            } catch (ValidationException e4) {
                e = e4;
                if (!this.errorsAlreadyLogged.contains(((RemoteDeviceIdentity) this.rd.getIdentity()).getUdn())) {
                    this.errorsAlreadyLogged.add(((RemoteDeviceIdentity) this.rd.getIdentity()).getUdn());
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Could not validate device model: ");
                    stringBuilder.append(this.rd);
                    logger.warning(stringBuilder.toString());
                    for (ValidationError validationError : e.getErrors()) {
                        log.warning(validationError.toString());
                    }
                    if (str != null && r1) {
                        getUpnpService().getRegistry().notifyDiscoveryFailure(str, e);
                    }
                }
            } catch (DescriptorBindingException e5) {
                e2 = e5;
                logger2 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Could not hydrate device or its services from descriptor: ");
                stringBuilder2.append(this.rd);
                logger2.warning(stringBuilder2.toString());
                logger2 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str2);
                stringBuilder2.append(Exceptions.unwrap(e2));
                logger2.warning(stringBuilder2.toString());
                if (str != null && r1) {
                    getUpnpService().getRegistry().notifyDiscoveryFailure(str, e2);
                }
            } catch (RegistrationException e6) {
                e3 = e6;
                logger2 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Adding hydrated device to registry failed: ");
                stringBuilder2.append(this.rd);
                logger2.warning(stringBuilder2.toString());
                logger2 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str2);
                stringBuilder2.append(e3.toString());
                logger2.warning(stringBuilder2.toString());
                if (str != null && r1) {
                    getUpnpService().getRegistry().notifyDiscoveryFailure(str, e3);
                }
            }
        } catch (ValidationException e7) {
            e = e7;
            str = null;
            if (this.errorsAlreadyLogged.contains(((RemoteDeviceIdentity) this.rd.getIdentity()).getUdn())) {
                this.errorsAlreadyLogged.add(((RemoteDeviceIdentity) this.rd.getIdentity()).getUdn());
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Could not validate device model: ");
                stringBuilder.append(this.rd);
                logger.warning(stringBuilder.toString());
                while (r2.hasNext()) {
                    log.warning(validationError.toString());
                }
                getUpnpService().getRegistry().notifyDiscoveryFailure(str, e);
            }
        } catch (String str4) {
            e2 = str4;
            str4 = null;
            logger2 = log;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Could not hydrate device or its services from descriptor: ");
            stringBuilder2.append(this.rd);
            logger2.warning(stringBuilder2.toString());
            logger2 = log;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str2);
            stringBuilder2.append(Exceptions.unwrap(e2));
            logger2.warning(stringBuilder2.toString());
            getUpnpService().getRegistry().notifyDiscoveryFailure(str4, e2);
        } catch (String str42) {
            e3 = str42;
            str42 = null;
            logger2 = log;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Adding hydrated device to registry failed: ");
            stringBuilder2.append(this.rd);
            logger2.warning(stringBuilder2.toString());
            logger2 = log;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str2);
            stringBuilder2.append(e3.toString());
            logger2.warning(stringBuilder2.toString());
            getUpnpService().getRegistry().notifyDiscoveryFailure(str42, e3);
        }
    }

    protected RemoteDevice describeServices(RemoteDevice remoteDevice) throws RouterException, DescriptorBindingException, ValidationException {
        Collection arrayList = new ArrayList();
        if (remoteDevice.hasServices()) {
            for (RemoteService remoteService : filterExclusiveServices(remoteDevice.getServices())) {
                RemoteService describeService = describeService(remoteService);
                if (describeService != null) {
                    arrayList.add(describeService);
                } else {
                    Logger logger = log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Skipping invalid service '");
                    stringBuilder.append(remoteService);
                    stringBuilder.append("' of: ");
                    stringBuilder.append(remoteDevice);
                    logger.warning(stringBuilder.toString());
                }
            }
        }
        List arrayList2 = new ArrayList();
        if (remoteDevice.hasEmbeddedDevices()) {
            for (RemoteDevice remoteDevice2 : remoteDevice.getEmbeddedDevices()) {
                RemoteDevice remoteDevice22;
                if (remoteDevice22 != null) {
                    remoteDevice22 = describeServices(remoteDevice22);
                    if (remoteDevice22 != null) {
                        arrayList2.add(remoteDevice22);
                    }
                }
            }
        }
        Icon[] iconArr = new Icon[remoteDevice.getIcons().length];
        for (int i = 0; i < remoteDevice.getIcons().length; i++) {
            iconArr[i] = remoteDevice.getIcons()[i].deepCopy();
        }
        return remoteDevice.newInstance(((RemoteDeviceIdentity) remoteDevice.getIdentity()).getUdn(), remoteDevice.getVersion(), remoteDevice.getType(), remoteDevice.getDetails(), iconArr, remoteDevice.toServiceArray(arrayList), arrayList2);
    }

    protected org.fourthline.cling.model.meta.RemoteService describeService(org.fourthline.cling.model.meta.RemoteService r7) throws org.fourthline.cling.transport.RouterException, org.fourthline.cling.binding.xml.DescriptorBindingException, org.fourthline.cling.model.ValidationException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = 0;
        r1 = r7.getDevice();	 Catch:{ IllegalArgumentException -> 0x0110 }
        r1 = (org.fourthline.cling.model.meta.RemoteDevice) r1;	 Catch:{ IllegalArgumentException -> 0x0110 }
        r2 = r7.getDescriptorURI();	 Catch:{ IllegalArgumentException -> 0x0110 }
        r1 = r1.normalizeURI(r2);	 Catch:{ IllegalArgumentException -> 0x0110 }
        r2 = new org.fourthline.cling.model.message.StreamRequestMessage;
        r3 = org.fourthline.cling.model.message.UpnpRequest.Method.GET;
        r2.<init>(r3, r1);
        r3 = r6.getUpnpService();
        r3 = r3.getConfiguration();
        r4 = r7.getDevice();
        r4 = (org.fourthline.cling.model.meta.RemoteDevice) r4;
        r4 = r4.getIdentity();
        r4 = (org.fourthline.cling.model.meta.RemoteDeviceIdentity) r4;
        r3 = r3.getDescriptorRetrievalHeaders(r4);
        if (r3 == 0) goto L_0x0037;
    L_0x0030:
        r4 = r2.getHeaders();
        r4.putAll(r3);
    L_0x0037:
        r3 = log;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "Sending service descriptor retrieval message: ";
        r4.append(r5);
        r4.append(r2);
        r4 = r4.toString();
        r3.fine(r4);
        r3 = r6.getUpnpService();
        r3 = r3.getRouter();
        r2 = r3.send(r2);
        if (r2 != 0) goto L_0x0072;
    L_0x005b:
        r1 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Could not retrieve service descriptor, no response: ";
        r2.append(r3);
        r2.append(r7);
        r7 = r2.toString();
        r1.warning(r7);
        return r0;
    L_0x0072:
        r3 = r2.getOperation();
        r3 = (org.fourthline.cling.model.message.UpnpResponse) r3;
        r3 = r3.isFailed();
        if (r3 == 0) goto L_0x00a7;
    L_0x007e:
        r7 = log;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Service descriptor retrieval failed: ";
        r3.append(r4);
        r3.append(r1);
        r1 = ", ";
        r3.append(r1);
        r1 = r2.getOperation();
        r1 = (org.fourthline.cling.model.message.UpnpResponse) r1;
        r1 = r1.getResponseDetails();
        r3.append(r1);
        r1 = r3.toString();
        r7.warning(r1);
        return r0;
    L_0x00a7:
        r3 = r2.isContentTypeTextUDA();
        if (r3 != 0) goto L_0x00c3;
    L_0x00ad:
        r3 = log;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "Received service descriptor without or with invalid Content-Type: ";
        r4.append(r5);
        r4.append(r1);
        r4 = r4.toString();
        r3.fine(r4);
    L_0x00c3:
        r3 = r2.getBodyString();
        if (r3 == 0) goto L_0x00f9;
    L_0x00c9:
        r4 = r3.length();
        if (r4 != 0) goto L_0x00d0;
    L_0x00cf:
        goto L_0x00f9;
    L_0x00d0:
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r4 = "Received service descriptor, hydrating service model: ";
        r1.append(r4);
        r1.append(r2);
        r1 = r1.toString();
        r0.fine(r1);
        r0 = r6.getUpnpService();
        r0 = r0.getConfiguration();
        r0 = r0.getServiceDescriptorBinderUDA10();
        r7 = r0.describe(r7, r3);
        r7 = (org.fourthline.cling.model.meta.RemoteService) r7;
        return r7;
    L_0x00f9:
        r7 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Received empty service descriptor:";
        r2.append(r3);
        r2.append(r1);
        r1 = r2.toString();
        r7.warning(r1);
        return r0;
    L_0x0110:
        r1 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Could not normalize service descriptor URL: ";
        r2.append(r3);
        r7 = r7.getDescriptorURI();
        r2.append(r7);
        r7 = r2.toString();
        r1.warning(r7);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.protocol.RetrieveRemoteDescriptors.describeService(org.fourthline.cling.model.meta.RemoteService):org.fourthline.cling.model.meta.RemoteService");
    }

    protected List<RemoteService> filterExclusiveServices(RemoteService[] remoteServiceArr) {
        ServiceType[] exclusiveServiceTypes = getUpnpService().getConfiguration().getExclusiveServiceTypes();
        if (exclusiveServiceTypes != null) {
            if (exclusiveServiceTypes.length != 0) {
                List<RemoteService> arrayList = new ArrayList();
                for (Service service : remoteServiceArr) {
                    for (ServiceType serviceType : exclusiveServiceTypes) {
                        if (service.getServiceType().implementsVersion(serviceType)) {
                            Logger logger = log;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Including exclusive service: ");
                            stringBuilder.append(service);
                            logger.fine(stringBuilder.toString());
                            arrayList.add(service);
                        } else {
                            Logger logger2 = log;
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Excluding unwanted service: ");
                            stringBuilder2.append(serviceType);
                            logger2.fine(stringBuilder2.toString());
                        }
                    }
                }
                return arrayList;
            }
        }
        return Arrays.asList(remoteServiceArr);
    }
}
