package org.fourthline.cling.registry;

import com.seven.movie.common.utils.IOUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.gena.RemoteGENASubscription;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.LocalDevice;
import org.fourthline.cling.model.meta.RemoteDevice;
import org.fourthline.cling.model.meta.RemoteDeviceIdentity;
import org.fourthline.cling.model.meta.RemoteService;
import org.fourthline.cling.model.resource.Resource;
import org.fourthline.cling.model.types.UDN;

class RemoteItems extends RegistryItems<RemoteDevice, RemoteGENASubscription> {
    private static Logger log = Logger.getLogger(Registry.class.getName());

    void start() {
    }

    RemoteItems(RegistryImpl registryImpl) {
        super(registryImpl);
    }

    void add(final RemoteDevice remoteDevice) {
        if (update((RemoteDeviceIdentity) remoteDevice.getIdentity())) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring addition, device already registered: ");
            stringBuilder.append(remoteDevice);
            logger.fine(stringBuilder.toString());
            return;
        }
        Integer remoteDeviceMaxAgeSeconds;
        Resource[] resources = getResources(remoteDevice);
        int length = resources.length;
        int i = 0;
        while (i < length) {
            Resource resource = resources[i];
            Logger logger2 = log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Validating remote device resource; ");
            stringBuilder2.append(resource);
            logger2.fine(stringBuilder2.toString());
            if (this.registry.getResource(resource.getPathQuery()) == null) {
                i++;
            } else {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("URI namespace conflict with already registered resource: ");
                stringBuilder3.append(resource);
                throw new RegistrationException(stringBuilder3.toString());
            }
        }
        for (Resource resource2 : resources) {
            this.registry.addResource(resource2);
            Logger logger3 = log;
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("Added remote device resource: ");
            stringBuilder4.append(resource2);
            logger3.fine(stringBuilder4.toString());
        }
        UDN udn = ((RemoteDeviceIdentity) remoteDevice.getIdentity()).getUdn();
        if (this.registry.getConfiguration().getRemoteDeviceMaxAgeSeconds() != null) {
            remoteDeviceMaxAgeSeconds = this.registry.getConfiguration().getRemoteDeviceMaxAgeSeconds();
        } else {
            remoteDeviceMaxAgeSeconds = ((RemoteDeviceIdentity) remoteDevice.getIdentity()).getMaxAgeSeconds();
        }
        RegistryItem registryItem = new RegistryItem(udn, remoteDevice, remoteDeviceMaxAgeSeconds.intValue());
        Logger logger4 = log;
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("Adding hydrated remote device to registry with ");
        stringBuilder5.append(registryItem.getExpirationDetails().getMaxAgeSeconds());
        stringBuilder5.append(" seconds expiration: ");
        stringBuilder5.append(remoteDevice);
        logger4.fine(stringBuilder5.toString());
        getDeviceItems().add(registryItem);
        if (log.isLoggable(Level.FINEST)) {
            stringBuilder3 = new StringBuilder();
            String str = IOUtils.LINE_SEPARATOR_UNIX;
            stringBuilder3.append(str);
            stringBuilder3.append("-------------------------- START Registry Namespace -----------------------------------\n");
            for (Resource resource22 : this.registry.getResources()) {
                stringBuilder3.append(resource22);
                stringBuilder3.append(str);
            }
            stringBuilder3.append("-------------------------- END Registry Namespace -----------------------------------");
            log.finest(stringBuilder3.toString());
        }
        logger = log;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Completely hydrated remote device graph available, calling listeners: ");
        stringBuilder.append(remoteDevice);
        logger.fine(stringBuilder.toString());
        for (final RegistryListener registryListener : this.registry.getListeners()) {
            this.registry.getConfiguration().getRegistryListenerExecutor().execute(new Runnable() {
                public void run() {
                    registryListener.remoteDeviceAdded(RemoteItems.this.registry, remoteDevice);
                }
            });
        }
    }

    boolean update(RemoteDeviceIdentity remoteDeviceIdentity) {
        for (LocalDevice findDevice : this.registry.getLocalDevices()) {
            if (findDevice.findDevice(remoteDeviceIdentity.getUdn()) != null) {
                log.fine("Ignoring update, a local device graph contains UDN");
                return true;
            }
        }
        Device device = (RemoteDevice) get(remoteDeviceIdentity.getUdn(), false);
        if (device == null) {
            return false;
        }
        StringBuilder stringBuilder;
        if (!device.isRoot()) {
            Logger logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Updating root device of embedded: ");
            stringBuilder.append(device);
            logger.fine(stringBuilder.toString());
            device = device.getRoot();
        }
        UDN udn = ((RemoteDeviceIdentity) device.getIdentity()).getUdn();
        if (this.registry.getConfiguration().getRemoteDeviceMaxAgeSeconds() != null) {
            remoteDeviceIdentity = this.registry.getConfiguration().getRemoteDeviceMaxAgeSeconds();
        } else {
            remoteDeviceIdentity = remoteDeviceIdentity.getMaxAgeSeconds();
        }
        final RegistryItem registryItem = new RegistryItem(udn, device, remoteDeviceIdentity.intValue());
        remoteDeviceIdentity = log;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Updating expiration of: ");
        stringBuilder.append(device);
        remoteDeviceIdentity.fine(stringBuilder.toString());
        getDeviceItems().remove(registryItem);
        getDeviceItems().add(registryItem);
        remoteDeviceIdentity = log;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Remote device updated, calling listeners: ");
        stringBuilder.append(device);
        remoteDeviceIdentity.fine(stringBuilder.toString());
        for (final RegistryListener registryListener : this.registry.getListeners()) {
            this.registry.getConfiguration().getRegistryListenerExecutor().execute(new Runnable() {
                public void run() {
                    registryListener.remoteDeviceUpdated(RemoteItems.this.registry, (RemoteDevice) registryItem.getItem());
                }
            });
        }
        return true;
    }

    boolean remove(RemoteDevice remoteDevice) {
        return remove(remoteDevice, false);
    }

    boolean remove(RemoteDevice remoteDevice, boolean z) throws RegistrationException {
        final RemoteDevice remoteDevice2 = (RemoteDevice) get(((RemoteDeviceIdentity) remoteDevice.getIdentity()).getUdn(), true);
        int i = 0;
        if (remoteDevice2 == null) {
            return false;
        }
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Removing remote device from registry: ");
        stringBuilder.append(remoteDevice);
        logger.fine(stringBuilder.toString());
        remoteDevice = getResources(remoteDevice2);
        int length = remoteDevice.length;
        while (i < length) {
            Resource resource = remoteDevice[i];
            if (this.registry.removeResource(resource)) {
                Logger logger2 = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Unregistered resource: ");
                stringBuilder2.append(resource);
                logger2.fine(stringBuilder2.toString());
            }
            i++;
        }
        remoteDevice = getSubscriptionItems().iterator();
        while (remoteDevice.hasNext()) {
            final RegistryItem registryItem = (RegistryItem) remoteDevice.next();
            if (((RemoteDeviceIdentity) ((RemoteDevice) ((RemoteService) ((RemoteGENASubscription) registryItem.getItem()).getService()).getDevice()).getIdentity()).getUdn().equals(((RemoteDeviceIdentity) remoteDevice2.getIdentity()).getUdn())) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Removing outgoing subscription: ");
                stringBuilder.append((String) registryItem.getKey());
                logger.fine(stringBuilder.toString());
                remoteDevice.remove();
                if (!z) {
                    this.registry.getConfiguration().getRegistryListenerExecutor().execute(new Runnable() {
                        public void run() {
                            ((RemoteGENASubscription) registryItem.getItem()).end(CancelReason.DEVICE_WAS_REMOVED, null);
                        }
                    });
                }
            }
        }
        if (!z) {
            for (final RegistryListener registryListener : this.registry.getListeners()) {
                this.registry.getConfiguration().getRegistryListenerExecutor().execute(new Runnable() {
                    public void run() {
                        registryListener.remoteDeviceRemoved(RemoteItems.this.registry, remoteDevice2);
                    }
                });
            }
        }
        getDeviceItems().remove(new RegistryItem(((RemoteDeviceIdentity) remoteDevice2.getIdentity()).getUdn()));
        return true;
    }

    void removeAll() {
        removeAll(false);
    }

    void removeAll(boolean z) {
        for (RemoteDevice remove : (RemoteDevice[]) get().toArray(new RemoteDevice[get().size()])) {
            remove(remove, z);
        }
    }

    void maintain() {
        if (!getDeviceItems().isEmpty()) {
            Logger logger;
            StringBuilder stringBuilder;
            Map hashMap = new HashMap();
            for (RegistryItem registryItem : getDeviceItems()) {
                if (log.isLoggable(Level.FINEST)) {
                    Logger logger2 = log;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Device '");
                    stringBuilder2.append(registryItem.getItem());
                    stringBuilder2.append("' expires in seconds: ");
                    stringBuilder2.append(registryItem.getExpirationDetails().getSecondsUntilExpiration());
                    logger2.finest(stringBuilder2.toString());
                }
                if (registryItem.getExpirationDetails().hasExpired(false)) {
                    hashMap.put(registryItem.getKey(), registryItem.getItem());
                }
            }
            for (RemoteDevice remoteDevice : hashMap.values()) {
                if (log.isLoggable(Level.FINE)) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Removing expired: ");
                    stringBuilder.append(remoteDevice);
                    logger.fine(stringBuilder.toString());
                }
                remove(remoteDevice);
            }
            Set<RemoteGENASubscription> hashSet = new HashSet();
            for (RegistryItem registryItem2 : getSubscriptionItems()) {
                if (registryItem2.getExpirationDetails().hasExpired(true)) {
                    hashSet.add(registryItem2.getItem());
                }
            }
            for (RemoteGENASubscription remoteGENASubscription : hashSet) {
                if (log.isLoggable(Level.FINEST)) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Renewing outgoing subscription: ");
                    stringBuilder.append(remoteGENASubscription);
                    logger.fine(stringBuilder.toString());
                }
                renewOutgoingSubscription(remoteGENASubscription);
            }
        }
    }

    public void resume() {
        log.fine("Updating remote device expiration timestamps on resume");
        List<RemoteDeviceIdentity> arrayList = new ArrayList();
        for (RegistryItem item : getDeviceItems()) {
            arrayList.add(((RemoteDevice) item.getItem()).getIdentity());
        }
        for (RemoteDeviceIdentity update : arrayList) {
            update(update);
        }
    }

    void shutdown() {
        log.fine("Cancelling all outgoing subscriptions to remote devices during shutdown");
        List<RemoteGENASubscription> arrayList = new ArrayList();
        for (RegistryItem item : getSubscriptionItems()) {
            arrayList.add(item.getItem());
        }
        for (RemoteGENASubscription createSendingUnsubscribe : arrayList) {
            this.registry.getProtocolFactory().createSendingUnsubscribe(createSendingUnsubscribe).run();
        }
        log.fine("Removing all remote devices from registry during shutdown");
        removeAll(true);
    }

    protected void renewOutgoingSubscription(RemoteGENASubscription remoteGENASubscription) {
        RegistryImpl registryImpl = this.registry;
        registryImpl.executeAsyncProtocol(registryImpl.getProtocolFactory().createSendingRenewal(remoteGENASubscription));
    }
}
