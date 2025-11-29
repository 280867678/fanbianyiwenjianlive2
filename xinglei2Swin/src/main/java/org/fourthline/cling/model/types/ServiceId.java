package org.fourthline.cling.model.types;

import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.fourthline.cling.model.Constants;

public class ServiceId {
    public static final Pattern BROKEN_PATTERN = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):service:([a-zA-Z_0-9\\-:\\.]{1,64})");
    public static final Pattern PATTERN = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):serviceId:([a-zA-Z_0-9\\-:\\.]{1,64})");
    public static final String UNKNOWN = "UNKNOWN";
    private static final Logger log = Logger.getLogger(ServiceId.class.getName());
    private String id;
    private String namespace;

    public ServiceId(String str, String str2) {
        if (str != null) {
            if (!str.matches(Constants.REGEX_NAMESPACE)) {
                throw new IllegalArgumentException("Service ID namespace contains illegal characters");
            }
        }
        this.namespace = str;
        if (str2 != null) {
            if (str2.matches(Constants.REGEX_ID) == null) {
                throw new IllegalArgumentException("Service ID suffix too long (64) or contains illegal characters");
            }
        }
        this.id = str2;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public String getId() {
        return this.id;
    }

    public static org.fourthline.cling.model.types.ServiceId valueOf(java.lang.String r5) throws org.fourthline.cling.model.types.InvalidValueException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = org.fourthline.cling.model.types.UDAServiceId.valueOf(r5);	 Catch:{ Exception -> 0x0005 }
        goto L_0x0006;
    L_0x0005:
        r0 = 0;
    L_0x0006:
        if (r0 == 0) goto L_0x0009;
    L_0x0008:
        return r0;
    L_0x0009:
        r0 = PATTERN;
        r0 = r0.matcher(r5);
        r1 = r0.matches();
        r2 = 2;
        r3 = 1;
        if (r1 == 0) goto L_0x002b;
    L_0x0017:
        r1 = r0.groupCount();
        if (r1 < r2) goto L_0x002b;
    L_0x001d:
        r5 = new org.fourthline.cling.model.types.ServiceId;
        r1 = r0.group(r3);
        r0 = r0.group(r2);
        r5.<init>(r1, r0);
        return r5;
    L_0x002b:
        r0 = BROKEN_PATTERN;
        r0 = r0.matcher(r5);
        r1 = r0.matches();
        if (r1 == 0) goto L_0x004b;
    L_0x0037:
        r1 = r0.groupCount();
        if (r1 < r2) goto L_0x004b;
    L_0x003d:
        r5 = new org.fourthline.cling.model.types.ServiceId;
        r1 = r0.group(r3);
        r0 = r0.group(r2);
        r5.<init>(r1, r0);
        return r5;
    L_0x004b:
        r0 = "urn:([a-zA-Z0-9\\-\\.]+):serviceId:";
        r0 = java.util.regex.Pattern.compile(r0);
        r0 = r0.matcher(r5);
        r1 = r0.matches();
        if (r1 == 0) goto L_0x0083;
    L_0x005b:
        r1 = r0.groupCount();
        if (r1 < r3) goto L_0x0083;
    L_0x0061:
        r1 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r4 = "UPnP specification violation, no service ID token, defaulting to UNKNOWN: ";
        r2.append(r4);
        r2.append(r5);
        r5 = r2.toString();
        r1.warning(r5);
        r5 = new org.fourthline.cling.model.types.ServiceId;
        r0 = r0.group(r3);
        r1 = "UNKNOWN";
        r5.<init>(r0, r1);
        return r5;
    L_0x0083:
        r0 = "[:]";
        r0 = r5.split(r0);
        r1 = r0.length;
        r2 = 4;
        if (r1 != r2) goto L_0x00ae;
    L_0x008d:
        r1 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r4 = "UPnP specification violation, trying a simple colon-split of: ";
        r2.append(r4);
        r2.append(r5);
        r5 = r2.toString();
        r1.warning(r5);
        r5 = new org.fourthline.cling.model.types.ServiceId;
        r1 = r0[r3];
        r2 = 3;
        r0 = r0[r2];
        r5.<init>(r1, r0);
        return r5;
    L_0x00ae:
        r0 = new org.fourthline.cling.model.types.InvalidValueException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Can't parse service ID string (namespace/id): ";
        r1.append(r2);
        r1.append(r5);
        r5 = r1.toString();
        r0.<init>(r5);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.types.ServiceId.valueOf(java.lang.String):org.fourthline.cling.model.types.ServiceId");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("urn:");
        stringBuilder.append(getNamespace());
        stringBuilder.append(":serviceId:");
        stringBuilder.append(getId());
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (obj instanceof ServiceId) {
                ServiceId serviceId = (ServiceId) obj;
                return this.id.equals(serviceId.id) && this.namespace.equals(serviceId.namespace) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.namespace.hashCode() * 31) + this.id.hashCode();
    }
}
