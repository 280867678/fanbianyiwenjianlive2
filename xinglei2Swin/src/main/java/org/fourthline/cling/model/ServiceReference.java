package org.fourthline.cling.model;

import org.fourthline.cling.model.types.ServiceId;
import org.fourthline.cling.model.types.UDN;

public class ServiceReference {
    public static final String DELIMITER = "/";
    private final ServiceId serviceId;
    private final UDN udn;

    public ServiceReference(String str) {
        str = str.split("/");
        if (str.length == 2) {
            this.udn = UDN.valueOf(str[0]);
            this.serviceId = ServiceId.valueOf(str[1]);
            return;
        }
        this.udn = null;
        this.serviceId = null;
    }

    public ServiceReference(UDN udn, ServiceId serviceId) {
        this.udn = udn;
        this.serviceId = serviceId;
    }

    public UDN getUdn() {
        return this.udn;
    }

    public ServiceId getServiceId() {
        return this.serviceId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (ServiceReference.class == obj.getClass()) {
                ServiceReference serviceReference = (ServiceReference) obj;
                return this.serviceId.equals(serviceReference.serviceId) && this.udn.equals(serviceReference.udn) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.udn.hashCode() * 31) + this.serviceId.hashCode();
    }

    public String toString() {
        if (this.udn != null) {
            if (this.serviceId != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.udn.toString());
                stringBuilder.append("/");
                stringBuilder.append(this.serviceId.toString());
                return stringBuilder.toString();
            }
        }
        return "";
    }
}
