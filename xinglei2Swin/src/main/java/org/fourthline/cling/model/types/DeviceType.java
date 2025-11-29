package org.fourthline.cling.model.types;

import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.fourthline.cling.model.Constants;

public class DeviceType {
    public static final Pattern PATTERN = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):device:([a-zA-Z_0-9\\-]{1,64}):([0-9]+).*");
    public static final String UNKNOWN = "UNKNOWN";
    private static final Logger log = Logger.getLogger(DeviceType.class.getName());
    private String namespace;
    private String type;
    private int version;

    public DeviceType(String str, String str2) {
        this(str, str2, 1);
    }

    public DeviceType(String str, String str2, int i) {
        this.version = 1;
        if (str != null) {
            if (!str.matches(Constants.REGEX_NAMESPACE)) {
                throw new IllegalArgumentException("Device type namespace contains illegal characters");
            }
        }
        this.namespace = str;
        if (str2 != null) {
            if (str2.matches(Constants.REGEX_TYPE) == null) {
                throw new IllegalArgumentException("Device type suffix too long (64) or contains illegal characters");
            }
        }
        this.type = str2;
        this.version = i;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public String getType() {
        return this.type;
    }

    public int getVersion() {
        return this.version;
    }

    public static org.fourthline.cling.model.types.DeviceType valueOf(java.lang.String r8) throws org.fourthline.cling.model.types.InvalidValueException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "\\s";
        r1 = "";
        r8 = r8.replaceAll(r0, r1);
        r0 = org.fourthline.cling.model.types.UDADeviceType.valueOf(r8);	 Catch:{ Exception -> 0x000d }
        goto L_0x000e;
    L_0x000d:
        r0 = 0;
    L_0x000e:
        if (r0 == 0) goto L_0x0011;
    L_0x0010:
        return r0;
    L_0x0011:
        r0 = 1;
        r1 = 2;
        r2 = PATTERN;	 Catch:{ RuntimeException -> 0x00ef }
        r2 = r2.matcher(r8);	 Catch:{ RuntimeException -> 0x00ef }
        r3 = r2.matches();	 Catch:{ RuntimeException -> 0x00ef }
        r4 = 3;	 Catch:{ RuntimeException -> 0x00ef }
        if (r3 == 0) goto L_0x003a;	 Catch:{ RuntimeException -> 0x00ef }
    L_0x0020:
        r3 = new org.fourthline.cling.model.types.DeviceType;	 Catch:{ RuntimeException -> 0x00ef }
        r5 = r2.group(r0);	 Catch:{ RuntimeException -> 0x00ef }
        r6 = r2.group(r1);	 Catch:{ RuntimeException -> 0x00ef }
        r2 = r2.group(r4);	 Catch:{ RuntimeException -> 0x00ef }
        r2 = java.lang.Integer.valueOf(r2);	 Catch:{ RuntimeException -> 0x00ef }
        r2 = r2.intValue();	 Catch:{ RuntimeException -> 0x00ef }
        r3.<init>(r5, r6, r2);	 Catch:{ RuntimeException -> 0x00ef }
        return r3;	 Catch:{ RuntimeException -> 0x00ef }
    L_0x003a:
        r2 = "urn:([a-zA-Z0-9\\-\\.]+):device::([0-9]+).*";	 Catch:{ RuntimeException -> 0x00ef }
        r2 = java.util.regex.Pattern.compile(r2);	 Catch:{ RuntimeException -> 0x00ef }
        r2 = r2.matcher(r8);	 Catch:{ RuntimeException -> 0x00ef }
        r3 = r2.matches();	 Catch:{ RuntimeException -> 0x00ef }
        if (r3 == 0) goto L_0x007e;	 Catch:{ RuntimeException -> 0x00ef }
    L_0x004a:
        r3 = r2.groupCount();	 Catch:{ RuntimeException -> 0x00ef }
        if (r3 < r1) goto L_0x007e;	 Catch:{ RuntimeException -> 0x00ef }
    L_0x0050:
        r3 = log;	 Catch:{ RuntimeException -> 0x00ef }
        r4 = new java.lang.StringBuilder;	 Catch:{ RuntimeException -> 0x00ef }
        r4.<init>();	 Catch:{ RuntimeException -> 0x00ef }
        r5 = "UPnP specification violation, no device type token, defaulting to UNKNOWN: ";	 Catch:{ RuntimeException -> 0x00ef }
        r4.append(r5);	 Catch:{ RuntimeException -> 0x00ef }
        r4.append(r8);	 Catch:{ RuntimeException -> 0x00ef }
        r4 = r4.toString();	 Catch:{ RuntimeException -> 0x00ef }
        r3.warning(r4);	 Catch:{ RuntimeException -> 0x00ef }
        r3 = new org.fourthline.cling.model.types.DeviceType;	 Catch:{ RuntimeException -> 0x00ef }
        r4 = r2.group(r0);	 Catch:{ RuntimeException -> 0x00ef }
        r5 = "UNKNOWN";	 Catch:{ RuntimeException -> 0x00ef }
        r2 = r2.group(r1);	 Catch:{ RuntimeException -> 0x00ef }
        r2 = java.lang.Integer.valueOf(r2);	 Catch:{ RuntimeException -> 0x00ef }
        r2 = r2.intValue();	 Catch:{ RuntimeException -> 0x00ef }
        r3.<init>(r4, r5, r2);	 Catch:{ RuntimeException -> 0x00ef }
        return r3;	 Catch:{ RuntimeException -> 0x00ef }
    L_0x007e:
        r2 = "urn:([a-zA-Z0-9\\-\\.]+):device:(.+?):([0-9]+).*";	 Catch:{ RuntimeException -> 0x00ef }
        r2 = java.util.regex.Pattern.compile(r2);	 Catch:{ RuntimeException -> 0x00ef }
        r2 = r2.matcher(r8);	 Catch:{ RuntimeException -> 0x00ef }
        r3 = r2.matches();	 Catch:{ RuntimeException -> 0x00ef }
        if (r3 == 0) goto L_0x00d8;	 Catch:{ RuntimeException -> 0x00ef }
    L_0x008e:
        r3 = r2.groupCount();	 Catch:{ RuntimeException -> 0x00ef }
        if (r3 < r4) goto L_0x00d8;	 Catch:{ RuntimeException -> 0x00ef }
    L_0x0094:
        r3 = r2.group(r1);	 Catch:{ RuntimeException -> 0x00ef }
        r5 = "[^a-zA-Z_0-9\\-]";	 Catch:{ RuntimeException -> 0x00ef }
        r6 = "-";	 Catch:{ RuntimeException -> 0x00ef }
        r3 = r3.replaceAll(r5, r6);	 Catch:{ RuntimeException -> 0x00ef }
        r5 = log;	 Catch:{ RuntimeException -> 0x00ef }
        r6 = new java.lang.StringBuilder;	 Catch:{ RuntimeException -> 0x00ef }
        r6.<init>();	 Catch:{ RuntimeException -> 0x00ef }
        r7 = "UPnP specification violation, replacing invalid device type token '";	 Catch:{ RuntimeException -> 0x00ef }
        r6.append(r7);	 Catch:{ RuntimeException -> 0x00ef }
        r7 = r2.group(r1);	 Catch:{ RuntimeException -> 0x00ef }
        r6.append(r7);	 Catch:{ RuntimeException -> 0x00ef }
        r7 = "' with: ";	 Catch:{ RuntimeException -> 0x00ef }
        r6.append(r7);	 Catch:{ RuntimeException -> 0x00ef }
        r6.append(r3);	 Catch:{ RuntimeException -> 0x00ef }
        r6 = r6.toString();	 Catch:{ RuntimeException -> 0x00ef }
        r5.warning(r6);	 Catch:{ RuntimeException -> 0x00ef }
        r5 = new org.fourthline.cling.model.types.DeviceType;	 Catch:{ RuntimeException -> 0x00ef }
        r6 = r2.group(r0);	 Catch:{ RuntimeException -> 0x00ef }
        r2 = r2.group(r4);	 Catch:{ RuntimeException -> 0x00ef }
        r2 = java.lang.Integer.valueOf(r2);	 Catch:{ RuntimeException -> 0x00ef }
        r2 = r2.intValue();	 Catch:{ RuntimeException -> 0x00ef }
        r5.<init>(r6, r3, r2);	 Catch:{ RuntimeException -> 0x00ef }
        return r5;
    L_0x00d8:
        r0 = new org.fourthline.cling.model.types.InvalidValueException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Can't parse device type string (namespace/type/version): ";
        r1.append(r2);
        r1.append(r8);
        r8 = r1.toString();
        r0.<init>(r8);
        throw r0;
    L_0x00ef:
        r2 = move-exception;
        r3 = new org.fourthline.cling.model.types.InvalidValueException;
        r1 = new java.lang.Object[r1];
        r4 = 0;
        r1[r4] = r8;
        r8 = r2.toString();
        r1[r0] = r8;
        r8 = "Can't parse device type string (namespace/type/version) '%s': %s";
        r8 = java.lang.String.format(r8, r1);
        r3.<init>(r8);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.types.DeviceType.valueOf(java.lang.String):org.fourthline.cling.model.types.DeviceType");
    }

    public boolean implementsVersion(DeviceType deviceType) {
        if (this.namespace.equals(deviceType.namespace) && this.type.equals(deviceType.type) && this.version >= deviceType.version) {
            return true;
        }
        return false;
    }

    public String getDisplayString() {
        return getType();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("urn:");
        stringBuilder.append(getNamespace());
        stringBuilder.append(":device:");
        stringBuilder.append(getType());
        stringBuilder.append(":");
        stringBuilder.append(getVersion());
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (obj instanceof DeviceType) {
                DeviceType deviceType = (DeviceType) obj;
                return this.version == deviceType.version && this.namespace.equals(deviceType.namespace) && this.type.equals(deviceType.type) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.namespace.hashCode() * 31) + this.type.hashCode()) * 31) + this.version;
    }
}
