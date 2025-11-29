package org.fourthline.cling.model.meta;

import com.slzhibo.library.utils.ConstantUtils;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.Namespace;
import org.fourthline.cling.model.Validatable;
import org.fourthline.cling.model.ValidationError;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.profile.RemoteClientInfo;
import org.fourthline.cling.model.resource.Resource;
import org.fourthline.cling.model.types.DeviceType;
import org.fourthline.cling.model.types.ServiceId;
import org.fourthline.cling.model.types.ServiceType;
import org.fourthline.cling.model.types.UDN;

public abstract class Device<DI extends DeviceIdentity, D extends Device, S extends Service> implements Validatable {
    private static final Logger log = Logger.getLogger(Device.class.getName());
    private final DeviceDetails details;
    protected final D[] embeddedDevices;
    private final Icon[] icons;
    private final DI identity;
    private D parentDevice;
    protected final S[] services;
    private final DeviceType type;
    private final UDAVersion version;

    public abstract Resource[] discoverResources(Namespace namespace);

    public abstract D findDevice(UDN udn);

    public abstract D[] getEmbeddedDevices();

    public abstract D getRoot();

    public abstract S[] getServices();

    public abstract D newInstance(UDN udn, UDAVersion uDAVersion, DeviceType deviceType, DeviceDetails deviceDetails, Icon[] iconArr, S[] sArr, List<D> list) throws ValidationException;

    public abstract S newInstance(ServiceType serviceType, ServiceId serviceId, URI uri, URI uri2, URI uri3, Action<S>[] actionArr, StateVariable<S>[] stateVariableArr) throws ValidationException;

    public abstract S[] newServiceArray(int i);

    public abstract D[] toDeviceArray(Collection<D> collection);

    public abstract S[] toServiceArray(Collection<S> collection);

    public Device(DI di) throws ValidationException {
        this(di, null, null, null, null, null);
    }

    public Device(DI di, DeviceType deviceType, DeviceDetails deviceDetails, Icon[] iconArr, S[] sArr) throws ValidationException {
        this(di, null, deviceType, deviceDetails, iconArr, sArr, null);
    }

    public Device(DI di, DeviceType deviceType, DeviceDetails deviceDetails, Icon[] iconArr, S[] sArr, D[] dArr) throws ValidationException {
        this(di, null, deviceType, deviceDetails, iconArr, sArr, dArr);
    }

    public Device(DI di, UDAVersion uDAVersion, DeviceType deviceType, DeviceDetails deviceDetails, Icon[] iconArr, S[] sArr, D[] dArr) throws ValidationException {
        this.identity = di;
        if (uDAVersion == null) {
            uDAVersion = new UDAVersion();
        }
        this.version = uDAVersion;
        this.type = deviceType;
        this.details = deviceDetails;
        di = new ArrayList();
        if (iconArr != null) {
            for (Icon icon : iconArr) {
                if (icon != null) {
                    icon.setDevice(this);
                    List validate = icon.validate();
                    if (validate.isEmpty()) {
                        di.add(icon);
                    } else {
                        Logger logger = log;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Discarding invalid '");
                        stringBuilder.append(icon);
                        stringBuilder.append("': ");
                        stringBuilder.append(validate);
                        logger.warning(stringBuilder.toString());
                    }
                }
            }
        }
        this.icons = (Icon[]) di.toArray(new Icon[di.size()]);
        di = true;
        if (sArr != null) {
            iconArr = 1;
            for (Service service : sArr) {
                if (service != null) {
                    service.setDevice(this);
                    iconArr = null;
                }
            }
        } else {
            iconArr = 1;
        }
        deviceType = null;
        if (sArr == null || r10 != null) {
            sArr = null;
        }
        this.services = sArr;
        if (dArr != null) {
            iconArr = 1;
            for (S[] sArr2 : dArr) {
                if (sArr2 != null) {
                    sArr2.setParentDevice(this);
                    iconArr = null;
                }
            }
            di = iconArr;
        }
        if (dArr != null) {
            if (di == null) {
                deviceType = dArr;
            }
        }
        this.embeddedDevices = deviceType;
        List<ValidationError> validate2 = validate();
        if (validate2.size() > null) {
            if (log.isLoggable(Level.FINEST) != null) {
                for (ValidationError validationError : validate2) {
                    log.finest(validationError.toString());
                }
            }
            throw new ValidationException("Validation of device graph failed, call getErrors() on exception", (List) validate2);
        }
    }

    public DI getIdentity() {
        return this.identity;
    }

    public UDAVersion getVersion() {
        return this.version;
    }

    public DeviceType getType() {
        return this.type;
    }

    public DeviceDetails getDetails() {
        return this.details;
    }

    public DeviceDetails getDetails(RemoteClientInfo remoteClientInfo) {
        return getDetails();
    }

    public Icon[] getIcons() {
        return this.icons;
    }

    public boolean hasIcons() {
        return getIcons() != null && getIcons().length > 0;
    }

    public boolean hasServices() {
        return getServices() != null && getServices().length > 0;
    }

    public boolean hasEmbeddedDevices() {
        return getEmbeddedDevices() != null && getEmbeddedDevices().length > 0;
    }

    public D getParentDevice() {
        return this.parentDevice;
    }

    void setParentDevice(D d) {
        if (this.parentDevice == null) {
            this.parentDevice = d;
            return;
        }
        throw new IllegalStateException("Final value has been set already, model is immutable");
    }

    public boolean isRoot() {
        return getParentDevice() == null;
    }

    public D[] findEmbeddedDevices() {
        return toDeviceArray(findEmbeddedDevices(this));
    }

    public D[] findDevices(DeviceType deviceType) {
        return toDeviceArray(find(deviceType, this));
    }

    public D[] findDevices(ServiceType serviceType) {
        return toDeviceArray(find(serviceType, this));
    }

    public Icon[] findIcons() {
        List arrayList = new ArrayList();
        if (hasIcons()) {
            arrayList.addAll(Arrays.asList(getIcons()));
        }
        for (Device device : findEmbeddedDevices()) {
            if (device.hasIcons()) {
                arrayList.addAll(Arrays.asList(device.getIcons()));
            }
        }
        return (Icon[]) arrayList.toArray(new Icon[arrayList.size()]);
    }

    public S[] findServices() {
        return toServiceArray(findServices(null, null, this));
    }

    public S[] findServices(ServiceType serviceType) {
        return toServiceArray(findServices(serviceType, null, this));
    }

    protected D find(UDN udn, D d) {
        if (d.getIdentity() != null && d.getIdentity().getUdn() != null && d.getIdentity().getUdn().equals(udn)) {
            return d;
        }
        if (d.hasEmbeddedDevices()) {
            for (Device find : d.getEmbeddedDevices()) {
                D find2 = find(udn, find);
                if (find2 != null) {
                    return find2;
                }
            }
        }
        return null;
    }

    protected Collection<D> findEmbeddedDevices(D d) {
        Collection<D> hashSet = new HashSet();
        if (!(d.isRoot() || d.getIdentity().getUdn() == null)) {
            hashSet.add(d);
        }
        if (d.hasEmbeddedDevices()) {
            for (Device findEmbeddedDevices : d.getEmbeddedDevices()) {
                hashSet.addAll(findEmbeddedDevices(findEmbeddedDevices));
            }
        }
        return hashSet;
    }

    protected Collection<D> find(DeviceType deviceType, D d) {
        Collection<D> hashSet = new HashSet();
        if (d.getType() != null && d.getType().implementsVersion(deviceType)) {
            hashSet.add(d);
        }
        if (d.hasEmbeddedDevices()) {
            for (Device find : d.getEmbeddedDevices()) {
                hashSet.addAll(find(deviceType, find));
            }
        }
        return hashSet;
    }

    protected Collection<D> find(ServiceType serviceType, D d) {
        ServiceType<Service> findServices = findServices(serviceType, null, d);
        d = new HashSet();
        for (Service device : findServices) {
            d.add(device.getDevice());
        }
        return d;
    }

    protected Collection<S> findServices(ServiceType serviceType, ServiceId serviceId, D d) {
        Collection<S> hashSet = new HashSet();
        if (d.hasServices()) {
            for (Service service : d.getServices()) {
                if (isMatch(service, serviceType, serviceId)) {
                    hashSet.add(service);
                }
            }
        }
        D<Device> findEmbeddedDevices = findEmbeddedDevices(d);
        if (findEmbeddedDevices != null) {
            for (Device device : findEmbeddedDevices) {
                if (device.hasServices()) {
                    for (Service service2 : device.getServices()) {
                        if (isMatch(service2, serviceType, serviceId)) {
                            hashSet.add(service2);
                        }
                    }
                }
            }
        }
        return hashSet;
    }

    public S findService(ServiceId serviceId) {
        serviceId = findServices(null, serviceId, this);
        if (serviceId.size() == 1) {
            return (Service) serviceId.iterator().next();
        }
        return null;
    }

    public S findService(ServiceType serviceType) {
        serviceType = findServices(serviceType, null, this);
        if (serviceType.size() > 0) {
            return (Service) serviceType.iterator().next();
        }
        return null;
    }

    public ServiceType[] findServiceTypes() {
        Collection<Service> findServices = findServices(null, null, this);
        Collection hashSet = new HashSet();
        for (Service serviceType : findServices) {
            hashSet.add(serviceType.getServiceType());
        }
        return (ServiceType[]) hashSet.toArray(new ServiceType[hashSet.size()]);
    }

    private boolean isMatch(Service service, ServiceType serviceType, ServiceId serviceId) {
        if (serviceType != null) {
            if (service.getServiceType().implementsVersion(serviceType) == null) {
                serviceType = null;
                if (serviceId != null) {
                    if (service.getServiceId().equals(serviceId) != null) {
                        service = null;
                        if (serviceType == null && r4 != null) {
                            return true;
                        }
                    }
                }
                service = true;
                return serviceType == null ? false : false;
            }
        }
        serviceType = true;
        if (serviceId != null) {
            if (service.getServiceId().equals(serviceId) != null) {
                service = null;
                if (serviceType == null) {
                }
            }
        }
        service = true;
        if (serviceType == null) {
        }
    }

    public boolean isFullyHydrated() {
        for (Service hasStateVariables : findServices()) {
            if (hasStateVariables.hasStateVariables()) {
                return true;
            }
        }
        return false;
    }

    public String getDisplayString() {
        String str;
        String str2 = null;
        String str3 = "";
        if (getDetails() == null || getDetails().getModelDetails() == null) {
            str = null;
        } else {
            ModelDetails modelDetails = getDetails().getModelDetails();
            if (modelDetails.getModelName() != null) {
                if (modelDetails.getModelNumber() == null || !modelDetails.getModelName().endsWith(modelDetails.getModelNumber())) {
                    str2 = modelDetails.getModelName();
                } else {
                    str2 = modelDetails.getModelName().substring(0, modelDetails.getModelName().length() - modelDetails.getModelNumber().length());
                }
            }
            str = str2 != null ? (modelDetails.getModelNumber() == null || str2.startsWith(modelDetails.getModelNumber())) ? str3 : modelDetails.getModelNumber() : modelDetails.getModelNumber();
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (!(getDetails() == null || getDetails().getManufacturerDetails() == null)) {
            if (!(str2 == null || getDetails().getManufacturerDetails().getManufacturer() == null)) {
                if (str2.startsWith(getDetails().getManufacturerDetails().getManufacturer())) {
                    str2 = str2.substring(getDetails().getManufacturerDetails().getManufacturer().length()).trim();
                } else {
                    str2 = str2.trim();
                }
            }
            if (getDetails().getManufacturerDetails().getManufacturer() != null) {
                stringBuilder.append(getDetails().getManufacturerDetails().getManufacturer());
            }
        }
        String str4 = ConstantUtils.PLACEHOLDER_STR_ONE;
        if (str2 == null || str2.length() <= 0) {
            str2 = str3;
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str4);
            stringBuilder2.append(str2);
            str2 = stringBuilder2.toString();
        }
        stringBuilder.append(str2);
        if (str != null && str.length() > 0) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str4);
            stringBuilder3.append(str.trim());
            str3 = stringBuilder3.toString();
        }
        stringBuilder.append(str3);
        return stringBuilder.toString();
    }

    public List<ValidationError> validate() {
        List<ValidationError> arrayList = new ArrayList();
        if (getType() != null) {
            arrayList.addAll(getVersion().validate());
            if (getIdentity() != null) {
                arrayList.addAll(getIdentity().validate());
            }
            if (getDetails() != null) {
                arrayList.addAll(getDetails().validate());
            }
            if (hasServices()) {
                for (Service service : getServices()) {
                    if (service != null) {
                        arrayList.addAll(service.validate());
                    }
                }
            }
            if (hasEmbeddedDevices()) {
                for (Device device : getEmbeddedDevices()) {
                    if (device != null) {
                        arrayList.addAll(device.validate());
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (getClass() == obj.getClass()) {
                return this.identity.equals(((Device) obj).identity) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.identity.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append(") Identity: ");
        stringBuilder.append(getIdentity().toString());
        stringBuilder.append(", Root: ");
        stringBuilder.append(isRoot());
        return stringBuilder.toString();
    }
}
