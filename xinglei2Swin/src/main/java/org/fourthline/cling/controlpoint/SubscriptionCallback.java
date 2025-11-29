package org.fourthline.cling.controlpoint;

import com.amazonaws.services.s3.internal.Constants;
import java.util.Collections;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.gena.GENASubscription;
import org.fourthline.cling.model.gena.LocalGENASubscription;
import org.fourthline.cling.model.gena.RemoteGENASubscription;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.meta.RemoteService;
import org.fourthline.cling.model.meta.Service;
import org.seamless.util.Exceptions;

public abstract class SubscriptionCallback implements Runnable {
    protected static Logger log = Logger.getLogger(SubscriptionCallback.class.getName());
    private ControlPoint controlPoint;
    protected final Integer requestedDurationSeconds;
    protected final Service service;
    private GENASubscription subscription;

    protected abstract void ended(GENASubscription gENASubscription, CancelReason cancelReason, UpnpResponse upnpResponse);

    protected abstract void established(GENASubscription gENASubscription);

    protected abstract void eventReceived(GENASubscription gENASubscription);

    protected abstract void eventsMissed(GENASubscription gENASubscription, int i);

    protected abstract void failed(GENASubscription gENASubscription, UpnpResponse upnpResponse, Exception exception, String str);

    protected SubscriptionCallback(Service service) {
        this.service = service;
        this.requestedDurationSeconds = Integer.valueOf(1800);
    }

    protected SubscriptionCallback(Service service, int i) {
        this.service = service;
        this.requestedDurationSeconds = Integer.valueOf(i);
    }

    public Service getService() {
        return this.service;
    }

    public synchronized ControlPoint getControlPoint() {
        return this.controlPoint;
    }

    public synchronized void setControlPoint(ControlPoint controlPoint) {
        this.controlPoint = controlPoint;
    }

    public synchronized GENASubscription getSubscription() {
        return this.subscription;
    }

    public synchronized void setSubscription(GENASubscription gENASubscription) {
        this.subscription = gENASubscription;
    }

    public synchronized void run() {
        if (getControlPoint() == null) {
            throw new IllegalStateException("Callback must be executed through ControlPoint");
        } else if (getService() instanceof LocalService) {
            establishLocalSubscription((LocalService) this.service);
        } else if (getService() instanceof RemoteService) {
            establishRemoteSubscription((RemoteService) this.service);
        }
    }

    private void establishLocalSubscription(LocalService localService) {
        Logger logger;
        StringBuilder stringBuilder;
        if (getControlPoint().getRegistry().getLocalDevice(localService.getDevice().getIdentity().getUdn(), false) == null) {
            log.fine("Local device service is currently not registered, failing subscription immediately");
            failed(null, null, new IllegalStateException("Local device is not registered"));
            return;
        }
        GENASubscription anonymousClass1;
        try {
            anonymousClass1 = new LocalGENASubscription(localService, Integer.valueOf(Integer.MAX_VALUE), Collections.EMPTY_LIST) {
                public void failed(Exception exception) {
                    synchronized (SubscriptionCallback.this) {
                        SubscriptionCallback.this.setSubscription(null);
                        SubscriptionCallback.this.failed(null, null, exception);
                    }
                }

                public void established() {
                    synchronized (SubscriptionCallback.this) {
                        SubscriptionCallback.this.setSubscription(this);
                        SubscriptionCallback.this.established(this);
                    }
                }

                public void ended(CancelReason cancelReason) {
                    synchronized (SubscriptionCallback.this) {
                        SubscriptionCallback.this.setSubscription(null);
                        SubscriptionCallback.this.ended(this, cancelReason, null);
                    }
                }

                public void eventReceived() {
                    synchronized (SubscriptionCallback.this) {
                        Logger logger = SubscriptionCallback.log;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Local service state updated, notifying callback, sequence is: ");
                        stringBuilder.append(getCurrentSequence());
                        logger.fine(stringBuilder.toString());
                        SubscriptionCallback.this.eventReceived(this);
                        incrementSequence();
                    }
                }
            };
            try {
                log.fine("Local device service is currently registered, also registering subscription");
                getControlPoint().getRegistry().addLocalSubscription(anonymousClass1);
                log.fine("Notifying subscription callback of local subscription availablity");
                anonymousClass1.establish();
                localService = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Simulating first initial event for local subscription callback, sequence: ");
                stringBuilder2.append(anonymousClass1.getCurrentSequence());
                localService.fine(stringBuilder2.toString());
                eventReceived(anonymousClass1);
                anonymousClass1.incrementSequence();
                log.fine("Starting to monitor state changes of local service");
                anonymousClass1.registerOnService();
            } catch (Exception e) {
                localService = e;
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Local callback creation failed: ");
                stringBuilder.append(localService.toString());
                logger.fine(stringBuilder.toString());
                log.log(Level.FINE, "Exception root cause: ", Exceptions.unwrap(localService));
                if (anonymousClass1 != null) {
                    getControlPoint().getRegistry().removeLocalSubscription(anonymousClass1);
                }
                failed(anonymousClass1, null, localService);
            }
        } catch (Exception e2) {
            localService = e2;
            anonymousClass1 = null;
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Local callback creation failed: ");
            stringBuilder.append(localService.toString());
            logger.fine(stringBuilder.toString());
            log.log(Level.FINE, "Exception root cause: ", Exceptions.unwrap(localService));
            if (anonymousClass1 != null) {
                getControlPoint().getRegistry().removeLocalSubscription(anonymousClass1);
            }
            failed(anonymousClass1, null, localService);
        }
    }

    private void establishRemoteSubscription(RemoteService remoteService) {
        try {
            getControlPoint().getProtocolFactory().createSendingSubscribe(new RemoteGENASubscription(remoteService, this.requestedDurationSeconds.intValue()) {
                public void failed(UpnpResponse upnpResponse) {
                    synchronized (SubscriptionCallback.this) {
                        SubscriptionCallback.this.setSubscription(null);
                        SubscriptionCallback.this.failed(this, upnpResponse, null);
                    }
                }

                public void established() {
                    synchronized (SubscriptionCallback.this) {
                        SubscriptionCallback.this.setSubscription(this);
                        SubscriptionCallback.this.established(this);
                    }
                }

                public void ended(CancelReason cancelReason, UpnpResponse upnpResponse) {
                    synchronized (SubscriptionCallback.this) {
                        SubscriptionCallback.this.setSubscription(null);
                        SubscriptionCallback.this.ended(this, cancelReason, upnpResponse);
                    }
                }

                public void eventReceived() {
                    synchronized (SubscriptionCallback.this) {
                        SubscriptionCallback.this.eventReceived(this);
                    }
                }

                public void eventsMissed(int i) {
                    synchronized (SubscriptionCallback.this) {
                        SubscriptionCallback.this.eventsMissed(this, i);
                    }
                }

                public void invalidMessage(UnsupportedDataException unsupportedDataException) {
                    synchronized (SubscriptionCallback.this) {
                        SubscriptionCallback.this.invalidMessage(this, unsupportedDataException);
                    }
                }
            }).run();
        } catch (RemoteService remoteService2) {
            failed(this.subscription, null, remoteService2);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void end() {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.subscription;	 Catch:{ all -> 0x0024 }
        if (r0 != 0) goto L_0x0007;
    L_0x0005:
        monitor-exit(r1);
        return;
    L_0x0007:
        r0 = r1.subscription;	 Catch:{ all -> 0x0024 }
        r0 = r0 instanceof org.fourthline.cling.model.gena.LocalGENASubscription;	 Catch:{ all -> 0x0024 }
        if (r0 == 0) goto L_0x0015;
    L_0x000d:
        r0 = r1.subscription;	 Catch:{ all -> 0x0024 }
        r0 = (org.fourthline.cling.model.gena.LocalGENASubscription) r0;	 Catch:{ all -> 0x0024 }
        r1.endLocalSubscription(r0);	 Catch:{ all -> 0x0024 }
        goto L_0x0022;
    L_0x0015:
        r0 = r1.subscription;	 Catch:{ all -> 0x0024 }
        r0 = r0 instanceof org.fourthline.cling.model.gena.RemoteGENASubscription;	 Catch:{ all -> 0x0024 }
        if (r0 == 0) goto L_0x0022;
    L_0x001b:
        r0 = r1.subscription;	 Catch:{ all -> 0x0024 }
        r0 = (org.fourthline.cling.model.gena.RemoteGENASubscription) r0;	 Catch:{ all -> 0x0024 }
        r1.endRemoteSubscription(r0);	 Catch:{ all -> 0x0024 }
    L_0x0022:
        monitor-exit(r1);
        return;
    L_0x0024:
        r0 = move-exception;
        monitor-exit(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.controlpoint.SubscriptionCallback.end():void");
    }

    private void endLocalSubscription(LocalGENASubscription localGENASubscription) {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Removing local subscription and ending it in callback: ");
        stringBuilder.append(localGENASubscription);
        logger.fine(stringBuilder.toString());
        getControlPoint().getRegistry().removeLocalSubscription(localGENASubscription);
        localGENASubscription.end(null);
    }

    private void endRemoteSubscription(RemoteGENASubscription remoteGENASubscription) {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Ending remote subscription: ");
        stringBuilder.append(remoteGENASubscription);
        logger.fine(stringBuilder.toString());
        getControlPoint().getConfiguration().getSyncProtocolExecutorService().execute(getControlPoint().getProtocolFactory().createSendingUnsubscribe(remoteGENASubscription));
    }

    protected void failed(GENASubscription gENASubscription, UpnpResponse upnpResponse, Exception exception) {
        failed(gENASubscription, upnpResponse, exception, createDefaultFailureMessage(upnpResponse, exception));
    }

    public static String createDefaultFailureMessage(UpnpResponse upnpResponse, Exception exception) {
        String str = "Subscription failed: ";
        if (upnpResponse != null) {
            exception = new StringBuilder();
            exception.append(str);
            exception.append(" HTTP response was: ");
            exception.append(upnpResponse.getResponseDetails());
            return exception.toString();
        } else if (exception != null) {
            upnpResponse = new StringBuilder();
            upnpResponse.append(str);
            upnpResponse.append(" Exception occured: ");
            upnpResponse.append(exception);
            return upnpResponse.toString();
        } else {
            upnpResponse = new StringBuilder();
            upnpResponse.append(str);
            upnpResponse.append(" No response received.");
            return upnpResponse.toString();
        }
    }

    protected void invalidMessage(RemoteGENASubscription remoteGENASubscription, UnsupportedDataException unsupportedDataException) {
        remoteGENASubscription = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid event message received, causing: ");
        stringBuilder.append(unsupportedDataException);
        remoteGENASubscription.info(stringBuilder.toString());
        if (log.isLoggable(Level.FINE) != null) {
            String str = "------------------------------------------------------------------------------";
            log.fine(str);
            log.fine(unsupportedDataException.getData() != null ? unsupportedDataException.getData().toString() : Constants.NULL_VERSION_ID);
            log.fine(str);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(SubscriptionCallback) ");
        stringBuilder.append(getService());
        return stringBuilder.toString();
    }
}
