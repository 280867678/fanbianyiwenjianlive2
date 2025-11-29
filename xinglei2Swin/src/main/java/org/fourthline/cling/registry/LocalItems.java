package org.fourthline.cling.registry;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.logging.Logger;
import org.fourthline.cling.model.DiscoveryOptions;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.gena.GENASubscription;
import org.fourthline.cling.model.gena.LocalGENASubscription;
import org.fourthline.cling.model.meta.LocalDevice;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.resource.Resource;
import org.fourthline.cling.model.types.UDN;

class LocalItems extends RegistryItems<LocalDevice, LocalGENASubscription> {
    private static Logger log = Logger.getLogger(Registry.class.getName());
    protected Map<UDN, DiscoveryOptions> discoveryOptions = new HashMap();
    protected long lastAliveIntervalTimestamp = 0;
    protected Random randomGenerator = new Random();

    LocalItems(RegistryImpl registryImpl) {
        super(registryImpl);
    }

    protected void setDiscoveryOptions(UDN udn, DiscoveryOptions discoveryOptions) {
        if (discoveryOptions != null) {
            this.discoveryOptions.put(udn, discoveryOptions);
        } else {
            this.discoveryOptions.remove(udn);
        }
    }

    protected DiscoveryOptions getDiscoveryOptions(UDN udn) {
        return (DiscoveryOptions) this.discoveryOptions.get(udn);
    }

    protected boolean isAdvertised(UDN udn) {
        if (getDiscoveryOptions(udn) != null) {
            if (getDiscoveryOptions(udn).isAdvertised() == null) {
                return null;
            }
        }
        return true;
    }

    protected boolean isByeByeBeforeFirstAlive(UDN udn) {
        return (getDiscoveryOptions(udn) == null || getDiscoveryOptions(udn).isByeByeBeforeFirstAlive() == null) ? null : true;
    }

    void add(LocalDevice localDevice) throws RegistrationException {
        add(localDevice, null);
    }

    void add(final LocalDevice localDevice, DiscoveryOptions discoveryOptions) throws RegistrationException {
        setDiscoveryOptions(localDevice.getIdentity().getUdn(), discoveryOptions);
        int i = 0;
        if (this.registry.getDevice(localDevice.getIdentity().getUdn(), false) != null) {
            discoveryOptions = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring addition, device already registered: ");
            stringBuilder.append(localDevice);
            discoveryOptions.fine(stringBuilder.toString());
            return;
        }
        discoveryOptions = log;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Adding local device to registry: ");
        stringBuilder.append(localDevice);
        discoveryOptions.fine(stringBuilder.toString());
        discoveryOptions = getResources(localDevice);
        int length = discoveryOptions.length;
        while (i < length) {
            Resource resource = discoveryOptions[i];
            if (this.registry.getResource(resource.getPathQuery()) == null) {
                this.registry.addResource(resource);
                Logger logger = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Registered resource: ");
                stringBuilder2.append(resource);
                logger.fine(stringBuilder2.toString());
                i++;
            } else {
                discoveryOptions = new StringBuilder();
                discoveryOptions.append("URI namespace conflict with already registered resource: ");
                discoveryOptions.append(resource);
                throw new RegistrationException(discoveryOptions.toString());
            }
        }
        discoveryOptions = log;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Adding item to registry with expiration in seconds: ");
        stringBuilder.append(localDevice.getIdentity().getMaxAgeSeconds());
        discoveryOptions.fine(stringBuilder.toString());
        discoveryOptions = new RegistryItem(localDevice.getIdentity().getUdn(), localDevice, localDevice.getIdentity().getMaxAgeSeconds().intValue());
        getDeviceItems().add(discoveryOptions);
        Logger logger2 = log;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Registered local device: ");
        stringBuilder3.append(discoveryOptions);
        logger2.fine(stringBuilder3.toString());
        if (isByeByeBeforeFirstAlive((UDN) discoveryOptions.getKey())) {
            advertiseByebye(localDevice, true);
        }
        if (isAdvertised((UDN) discoveryOptions.getKey()) != null) {
            advertiseAlive(localDevice);
        }
        for (final RegistryListener registryListener : this.registry.getListeners()) {
            this.registry.getConfiguration().getRegistryListenerExecutor().execute(new Runnable() {
                public void run() {
                    registryListener.localDeviceAdded(LocalItems.this.registry, localDevice);
                }
            });
        }
    }

    Collection<LocalDevice> get() {
        Collection hashSet = new HashSet();
        for (RegistryItem item : getDeviceItems()) {
            hashSet.add(item.getItem());
        }
        return Collections.unmodifiableCollection(hashSet);
    }

    boolean remove(LocalDevice localDevice) throws RegistrationException {
        return remove(localDevice, false);
    }

    boolean remove(final LocalDevice localDevice, boolean z) throws RegistrationException {
        LocalDevice localDevice2 = (LocalDevice) get(localDevice.getIdentity().getUdn(), true);
        int i = 0;
        if (localDevice2 == null) {
            return false;
        }
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Removing local device from registry: ");
        stringBuilder.append(localDevice);
        logger.fine(stringBuilder.toString());
        setDiscoveryOptions(localDevice.getIdentity().getUdn(), null);
        getDeviceItems().remove(new RegistryItem(localDevice.getIdentity().getUdn()));
        Resource[] resources = getResources(localDevice);
        int length = resources.length;
        while (i < length) {
            Resource resource = resources[i];
            if (this.registry.removeResource(resource)) {
                Logger logger2 = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Unregistered resource: ");
                stringBuilder2.append(resource);
                logger2.fine(stringBuilder2.toString());
            }
            i++;
        }
        Iterator it = getSubscriptionItems().iterator();
        while (it.hasNext()) {
            final RegistryItem registryItem = (RegistryItem) it.next();
            if (((LocalService) ((LocalGENASubscription) registryItem.getItem()).getService()).getDevice().getIdentity().getUdn().equals(localDevice2.getIdentity().getUdn())) {
                Logger logger3 = log;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Removing incoming subscription: ");
                stringBuilder3.append((String) registryItem.getKey());
                logger3.fine(stringBuilder3.toString());
                it.remove();
                if (!z) {
                    this.registry.getConfiguration().getRegistryListenerExecutor().execute(new Runnable() {
                        public void run() {
                            ((LocalGENASubscription) registryItem.getItem()).end(CancelReason.DEVICE_WAS_REMOVED);
                        }
                    });
                }
            }
        }
        if (isAdvertised(localDevice.getIdentity().getUdn())) {
            advertiseByebye(localDevice, z ^ 1);
        }
        if (!z) {
            for (final RegistryListener registryListener : this.registry.getListeners()) {
                this.registry.getConfiguration().getRegistryListenerExecutor().execute(new Runnable() {
                    public void run() {
                        registryListener.localDeviceRemoved(LocalItems.this.registry, localDevice);
                    }
                });
            }
        }
        return true;
    }

    void removeAll() {
        removeAll(false);
    }

    void removeAll(boolean z) {
        for (LocalDevice remove : (LocalDevice[]) get().toArray(new LocalDevice[get().size()])) {
            remove(remove, z);
        }
    }

    public void advertiseLocalDevices() {
        for (RegistryItem registryItem : this.deviceItems) {
            if (isAdvertised((UDN) registryItem.getKey())) {
                advertiseAlive((LocalDevice) registryItem.getItem());
            }
        }
    }

    void maintain() {
        if (!getDeviceItems().isEmpty()) {
            Logger logger;
            StringBuilder stringBuilder;
            Set<RegistryItem> hashSet = new HashSet();
            int aliveIntervalMillis = this.registry.getConfiguration().getAliveIntervalMillis();
            Logger logger2;
            StringBuilder stringBuilder2;
            if (aliveIntervalMillis > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - this.lastAliveIntervalTimestamp > ((long) aliveIntervalMillis)) {
                    this.lastAliveIntervalTimestamp = currentTimeMillis;
                    for (RegistryItem registryItem : getDeviceItems()) {
                        if (isAdvertised((UDN) registryItem.getKey())) {
                            logger2 = log;
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Flooding advertisement of local item: ");
                            stringBuilder2.append(registryItem);
                            logger2.finer(stringBuilder2.toString());
                            hashSet.add(registryItem);
                        }
                    }
                }
            } else {
                this.lastAliveIntervalTimestamp = 0;
                for (RegistryItem registryItem2 : getDeviceItems()) {
                    if (isAdvertised((UDN) registryItem2.getKey()) && registryItem2.getExpirationDetails().hasExpired(true)) {
                        logger2 = log;
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Local item has expired: ");
                        stringBuilder2.append(registryItem2);
                        logger2.finer(stringBuilder2.toString());
                        hashSet.add(registryItem2);
                    }
                }
            }
            for (RegistryItem registryItem3 : hashSet) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Refreshing local device advertisement: ");
                stringBuilder.append(registryItem3.getItem());
                logger.fine(stringBuilder.toString());
                advertiseAlive((LocalDevice) registryItem3.getItem());
                registryItem3.getExpirationDetails().stampLastRefresh();
            }
            hashSet = new HashSet();
            for (RegistryItem registryItem22 : getSubscriptionItems()) {
                if (registryItem22.getExpirationDetails().hasExpired(false)) {
                    hashSet.add(registryItem22);
                }
            }
            for (RegistryItem registryItem32 : hashSet) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Removing expired: ");
                stringBuilder.append(registryItem32);
                logger.fine(stringBuilder.toString());
                removeSubscription((GENASubscription) registryItem32.getItem());
                ((LocalGENASubscription) registryItem32.getItem()).end(CancelReason.EXPIRED);
            }
        }
    }

    void shutdown() {
        log.fine("Clearing all registered subscriptions to local devices during shutdown");
        getSubscriptionItems().clear();
        log.fine("Removing all local devices from registry during shutdown");
        removeAll(true);
    }

    protected void advertiseAlive(final LocalDevice localDevice) {
        this.registry.executeAsyncProtocol(new Runnable() {
            public void run() {
                try {
                    LocalItems.log.finer("Sleeping some milliseconds to avoid flooding the network with ALIVE msgs");
                    Thread.sleep((long) LocalItems.this.randomGenerator.nextInt(100));
                } catch (InterruptedException e) {
                    Logger access$000 = LocalItems.log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Background execution interrupted: ");
                    stringBuilder.append(e.getMessage());
                    access$000.severe(stringBuilder.toString());
                }
                LocalItems.this.registry.getProtocolFactory().createSendingNotificationAlive(localDevice).run();
            }
        });
    }

    protected void advertiseByebye(LocalDevice localDevice, boolean z) {
        localDevice = this.registry.getProtocolFactory().createSendingNotificationByebye(localDevice);
        if (z) {
            this.registry.executeAsyncProtocol(localDevice);
        } else {
            localDevice.run();
        }
    }
}
