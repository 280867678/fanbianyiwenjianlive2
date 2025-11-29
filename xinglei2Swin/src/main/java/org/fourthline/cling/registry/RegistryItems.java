package org.fourthline.cling.registry;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.fourthline.cling.model.gena.GENASubscription;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.resource.Resource;
import org.fourthline.cling.model.types.DeviceType;
import org.fourthline.cling.model.types.ServiceType;
import org.fourthline.cling.model.types.UDN;

abstract class RegistryItems<D extends Device, S extends GENASubscription> {
    protected final Set<RegistryItem<UDN, D>> deviceItems = new HashSet();
    protected final RegistryImpl registry;
    protected final Set<RegistryItem<String, S>> subscriptionItems = new HashSet();

    abstract void add(D d);

    abstract void maintain();

    abstract boolean remove(D d);

    abstract void removeAll();

    abstract void shutdown();

    RegistryItems(RegistryImpl registryImpl) {
        this.registry = registryImpl;
    }

    Set<RegistryItem<UDN, D>> getDeviceItems() {
        return this.deviceItems;
    }

    Set<RegistryItem<String, S>> getSubscriptionItems() {
        return this.subscriptionItems;
    }

    D get(UDN udn, boolean z) {
        for (RegistryItem registryItem : this.deviceItems) {
            Device device = (Device) registryItem.getItem();
            if (device.getIdentity().getUdn().equals(udn)) {
                return device;
            }
            if (!z) {
                D findDevice = ((Device) registryItem.getItem()).findDevice(udn);
                if (findDevice != null) {
                    return findDevice;
                }
            }
        }
        return null;
    }

    Collection<D> get(DeviceType deviceType) {
        Collection<D> hashSet = new HashSet();
        for (RegistryItem item : this.deviceItems) {
            Device[] findDevices = ((Device) item.getItem()).findDevices(deviceType);
            if (findDevices != null) {
                hashSet.addAll(Arrays.asList(findDevices));
            }
        }
        return hashSet;
    }

    Collection<D> get(ServiceType serviceType) {
        Collection<D> hashSet = new HashSet();
        for (RegistryItem item : this.deviceItems) {
            Device[] findDevices = ((Device) item.getItem()).findDevices(serviceType);
            if (findDevices != null) {
                hashSet.addAll(Arrays.asList(findDevices));
            }
        }
        return hashSet;
    }

    Collection<D> get() {
        Collection<D> hashSet = new HashSet();
        for (RegistryItem item : this.deviceItems) {
            hashSet.add(item.getItem());
        }
        return hashSet;
    }

    boolean contains(D d) {
        return contains(d.getIdentity().getUdn());
    }

    boolean contains(UDN udn) {
        return this.deviceItems.contains(new RegistryItem(udn));
    }

    void addSubscription(S s) {
        this.subscriptionItems.add(new RegistryItem(s.getSubscriptionId(), s, s.getActualDurationSeconds()));
    }

    boolean updateSubscription(S s) {
        if (!removeSubscription(s)) {
            return null;
        }
        addSubscription(s);
        return true;
    }

    boolean removeSubscription(S s) {
        return this.subscriptionItems.remove(new RegistryItem(s.getSubscriptionId()));
    }

    S getSubscription(String str) {
        for (RegistryItem registryItem : this.subscriptionItems) {
            if (((String) registryItem.getKey()).equals(str)) {
                return (GENASubscription) registryItem.getItem();
            }
        }
        return null;
    }

    Resource[] getResources(Device device) throws RegistrationException {
        try {
            return this.registry.getConfiguration().getNamespace().getResources(device);
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Resource discover error: ");
            stringBuilder.append(e.toString());
            throw new RegistrationException(stringBuilder.toString(), e);
        }
    }
}
