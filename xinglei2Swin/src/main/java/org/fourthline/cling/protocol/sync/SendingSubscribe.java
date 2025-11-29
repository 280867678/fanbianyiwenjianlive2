package org.fourthline.cling.protocol.sync;

import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.NetworkAddress;
import org.fourthline.cling.model.gena.RemoteGENASubscription;
import org.fourthline.cling.model.message.gena.IncomingSubscribeResponseMessage;
import org.fourthline.cling.model.message.gena.OutgoingSubscribeRequestMessage;
import org.fourthline.cling.model.meta.RemoteService;
import org.fourthline.cling.protocol.SendingSync;

public class SendingSubscribe extends SendingSync<OutgoingSubscribeRequestMessage, IncomingSubscribeResponseMessage> {
    private static final Logger log = Logger.getLogger(SendingSubscribe.class.getName());
    protected final RemoteGENASubscription subscription;

    public SendingSubscribe(UpnpService upnpService, RemoteGENASubscription remoteGENASubscription, List<NetworkAddress> list) {
        super(upnpService, new OutgoingSubscribeRequestMessage(remoteGENASubscription, remoteGENASubscription.getEventCallbackURLs(list, upnpService.getConfiguration().getNamespace()), upnpService.getConfiguration().getEventSubscriptionHeaders((RemoteService) remoteGENASubscription.getService())));
        this.subscription = remoteGENASubscription;
    }

    protected org.fourthline.cling.model.message.gena.IncomingSubscribeResponseMessage executeSync() throws org.fourthline.cling.transport.RouterException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r5.getInputMessage();
        r0 = (org.fourthline.cling.model.message.gena.OutgoingSubscribeRequestMessage) r0;
        r0 = r0.hasCallbackURLs();
        r1 = 0;
        if (r0 != 0) goto L_0x0029;
    L_0x000d:
        r0 = log;
        r2 = "Subscription failed, no active local callback URLs available (network disabled?)";
        r0.fine(r2);
        r0 = r5.getUpnpService();
        r0 = r0.getConfiguration();
        r0 = r0.getRegistryListenerExecutor();
        r2 = new org.fourthline.cling.protocol.sync.SendingSubscribe$1;
        r2.<init>();
        r0.execute(r2);
        return r1;
    L_0x0029:
        r0 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Sending subscription request: ";
        r2.append(r3);
        r3 = r5.getInputMessage();
        r2.append(r3);
        r2 = r2.toString();
        r0.fine(r2);
        r0 = r5.getUpnpService();	 Catch:{ all -> 0x0139 }
        r0 = r0.getRegistry();	 Catch:{ all -> 0x0139 }
        r2 = r5.subscription;	 Catch:{ all -> 0x0139 }
        r0.registerPendingRemoteSubscription(r2);	 Catch:{ all -> 0x0139 }
        r0 = r5.getUpnpService();	 Catch:{ RouterException -> 0x0128 }
        r0 = r0.getRouter();	 Catch:{ RouterException -> 0x0128 }
        r2 = r5.getInputMessage();	 Catch:{ RouterException -> 0x0128 }
        r0 = r0.send(r2);	 Catch:{ RouterException -> 0x0128 }
        if (r0 != 0) goto L_0x0073;
    L_0x0062:
        r5.onSubscriptionFailure();	 Catch:{ all -> 0x0139 }
        r0 = r5.getUpnpService();
        r0 = r0.getRegistry();
        r2 = r5.subscription;
        r0.unregisterPendingRemoteSubscription(r2);
        return r1;
    L_0x0073:
        r1 = new org.fourthline.cling.model.message.gena.IncomingSubscribeResponseMessage;	 Catch:{ all -> 0x0139 }
        r1.<init>(r0);	 Catch:{ all -> 0x0139 }
        r2 = r0.getOperation();	 Catch:{ all -> 0x0139 }
        r2 = (org.fourthline.cling.model.message.UpnpResponse) r2;	 Catch:{ all -> 0x0139 }
        r2 = r2.isFailed();	 Catch:{ all -> 0x0139 }
        if (r2 == 0) goto L_0x00af;	 Catch:{ all -> 0x0139 }
    L_0x0084:
        r0 = log;	 Catch:{ all -> 0x0139 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0139 }
        r2.<init>();	 Catch:{ all -> 0x0139 }
        r3 = "Subscription failed, response was: ";	 Catch:{ all -> 0x0139 }
        r2.append(r3);	 Catch:{ all -> 0x0139 }
        r2.append(r1);	 Catch:{ all -> 0x0139 }
        r2 = r2.toString();	 Catch:{ all -> 0x0139 }
        r0.fine(r2);	 Catch:{ all -> 0x0139 }
        r0 = r5.getUpnpService();	 Catch:{ all -> 0x0139 }
        r0 = r0.getConfiguration();	 Catch:{ all -> 0x0139 }
        r0 = r0.getRegistryListenerExecutor();	 Catch:{ all -> 0x0139 }
        r2 = new org.fourthline.cling.protocol.sync.SendingSubscribe$2;	 Catch:{ all -> 0x0139 }
        r2.<init>(r1);	 Catch:{ all -> 0x0139 }
        r0.execute(r2);	 Catch:{ all -> 0x0139 }
        goto L_0x011a;	 Catch:{ all -> 0x0139 }
    L_0x00af:
        r2 = r1.isValidHeaders();	 Catch:{ all -> 0x0139 }
        if (r2 != 0) goto L_0x00d1;	 Catch:{ all -> 0x0139 }
    L_0x00b5:
        r0 = log;	 Catch:{ all -> 0x0139 }
        r2 = "Subscription failed, invalid or missing (SID, Timeout) response headers";	 Catch:{ all -> 0x0139 }
        r0.severe(r2);	 Catch:{ all -> 0x0139 }
        r0 = r5.getUpnpService();	 Catch:{ all -> 0x0139 }
        r0 = r0.getConfiguration();	 Catch:{ all -> 0x0139 }
        r0 = r0.getRegistryListenerExecutor();	 Catch:{ all -> 0x0139 }
        r2 = new org.fourthline.cling.protocol.sync.SendingSubscribe$3;	 Catch:{ all -> 0x0139 }
        r2.<init>(r1);	 Catch:{ all -> 0x0139 }
        r0.execute(r2);	 Catch:{ all -> 0x0139 }
        goto L_0x011a;	 Catch:{ all -> 0x0139 }
    L_0x00d1:
        r2 = log;	 Catch:{ all -> 0x0139 }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0139 }
        r3.<init>();	 Catch:{ all -> 0x0139 }
        r4 = "Subscription established, adding to registry, response was: ";	 Catch:{ all -> 0x0139 }
        r3.append(r4);	 Catch:{ all -> 0x0139 }
        r3.append(r0);	 Catch:{ all -> 0x0139 }
        r0 = r3.toString();	 Catch:{ all -> 0x0139 }
        r2.fine(r0);	 Catch:{ all -> 0x0139 }
        r0 = r5.subscription;	 Catch:{ all -> 0x0139 }
        r2 = r1.getSubscriptionId();	 Catch:{ all -> 0x0139 }
        r0.setSubscriptionId(r2);	 Catch:{ all -> 0x0139 }
        r0 = r5.subscription;	 Catch:{ all -> 0x0139 }
        r2 = r1.getSubscriptionDurationSeconds();	 Catch:{ all -> 0x0139 }
        r0.setActualSubscriptionDurationSeconds(r2);	 Catch:{ all -> 0x0139 }
        r0 = r5.getUpnpService();	 Catch:{ all -> 0x0139 }
        r0 = r0.getRegistry();	 Catch:{ all -> 0x0139 }
        r2 = r5.subscription;	 Catch:{ all -> 0x0139 }
        r0.addRemoteSubscription(r2);	 Catch:{ all -> 0x0139 }
        r0 = r5.getUpnpService();	 Catch:{ all -> 0x0139 }
        r0 = r0.getConfiguration();	 Catch:{ all -> 0x0139 }
        r0 = r0.getRegistryListenerExecutor();	 Catch:{ all -> 0x0139 }
        r2 = new org.fourthline.cling.protocol.sync.SendingSubscribe$4;	 Catch:{ all -> 0x0139 }
        r2.<init>();	 Catch:{ all -> 0x0139 }
        r0.execute(r2);	 Catch:{ all -> 0x0139 }
    L_0x011a:
        r0 = r5.getUpnpService();
        r0 = r0.getRegistry();
        r2 = r5.subscription;
        r0.unregisterPendingRemoteSubscription(r2);
        return r1;
    L_0x0128:
        r5.onSubscriptionFailure();	 Catch:{ all -> 0x0139 }
        r0 = r5.getUpnpService();
        r0 = r0.getRegistry();
        r2 = r5.subscription;
        r0.unregisterPendingRemoteSubscription(r2);
        return r1;
    L_0x0139:
        r0 = move-exception;
        r1 = r5.getUpnpService();
        r1 = r1.getRegistry();
        r2 = r5.subscription;
        r1.unregisterPendingRemoteSubscription(r2);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.protocol.sync.SendingSubscribe.executeSync():org.fourthline.cling.model.message.gena.IncomingSubscribeResponseMessage");
    }

    protected void onSubscriptionFailure() {
        log.fine("Subscription failed");
        getUpnpService().getConfiguration().getRegistryListenerExecutor().execute(new Runnable() {
            public void run() {
                SendingSubscribe.this.subscription.fail(null);
            }
        });
    }
}
