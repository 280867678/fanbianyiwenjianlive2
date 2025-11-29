package org.fourthline.cling.model.types;

public class NamedServiceType {
    private ServiceType serviceType;
    private UDN udn;

    public NamedServiceType(UDN udn, ServiceType serviceType) {
        this.udn = udn;
        this.serviceType = serviceType;
    }

    public UDN getUdn() {
        return this.udn;
    }

    public ServiceType getServiceType() {
        return this.serviceType;
    }

    public static org.fourthline.cling.model.types.NamedServiceType valueOf(java.lang.String r4) throws org.fourthline.cling.model.types.InvalidValueException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "::";
        r0 = r4.split(r0);
        r1 = r0.length;
        r2 = 2;
        if (r1 != r2) goto L_0x0037;
    L_0x000a:
        r4 = 0;
        r1 = r0[r4];	 Catch:{ Exception -> 0x001e }
        r4 = org.fourthline.cling.model.types.UDN.valueOf(r1);	 Catch:{ Exception -> 0x001e }
        r1 = 1;
        r0 = r0[r1];
        r0 = org.fourthline.cling.model.types.ServiceType.valueOf(r0);
        r1 = new org.fourthline.cling.model.types.NamedServiceType;
        r1.<init>(r4, r0);
        return r1;
    L_0x001e:
        r1 = new org.fourthline.cling.model.types.InvalidValueException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Can't parse UDN: ";
        r2.append(r3);
        r4 = r0[r4];
        r2.append(r4);
        r4 = r2.toString();
        r1.<init>(r4);
        throw r1;
    L_0x0037:
        r0 = new org.fourthline.cling.model.types.InvalidValueException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Can't parse UDN::ServiceType from: ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.types.NamedServiceType.valueOf(java.lang.String):org.fourthline.cling.model.types.NamedServiceType");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getUdn().toString());
        stringBuilder.append("::");
        stringBuilder.append(getServiceType().toString());
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (obj instanceof NamedServiceType) {
                NamedServiceType namedServiceType = (NamedServiceType) obj;
                return this.serviceType.equals(namedServiceType.serviceType) && this.udn.equals(namedServiceType.udn) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.udn.hashCode() * 31) + this.serviceType.hashCode();
    }
}
