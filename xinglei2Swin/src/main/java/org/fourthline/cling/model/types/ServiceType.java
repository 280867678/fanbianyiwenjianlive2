package org.fourthline.cling.model.types;

import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.fourthline.cling.model.Constants;

public class ServiceType {
    public static final Pattern BROKEN_PATTERN = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):serviceId:([a-zA-Z_0-9\\-]{1,64}):([0-9]+).*");
    public static final Pattern PATTERN = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):service:([a-zA-Z_0-9\\-]{1,64}):([0-9]+).*");
    private static final Logger log = Logger.getLogger(ServiceType.class.getName());
    private String namespace;
    private String type;
    private int version;

    public static org.fourthline.cling.model.types.ServiceType valueOf(java.lang.String r1) throws org.fourthline.cling.model.types.InvalidValueException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.fourthline.cling.model.types.ServiceType.valueOf(java.lang.String):org.fourthline.cling.model.types.ServiceType
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        if (r9 == 0) goto L_0x014a;
        r0 = 0;
        r1 = "\\s";
        r2 = "";
        r9 = r9.replaceAll(r1, r2);
        r0 = org.fourthline.cling.model.types.UDAServiceType.valueOf(r9);
        goto L_0x0011;
        if (r0 == 0) goto L_0x0014;
        return r0;
        r0 = 1;
        r1 = 2;
        r2 = PATTERN;
        r2 = r2.matcher(r9);
        r3 = r2.matches();
        r4 = 3;
        if (r3 == 0) goto L_0x0043;
        r3 = r2.groupCount();
        if (r3 < r4) goto L_0x0043;
        r3 = new org.fourthline.cling.model.types.ServiceType;
        r5 = r2.group(r0);
        r6 = r2.group(r1);
        r2 = r2.group(r4);
        r2 = java.lang.Integer.valueOf(r2);
        r2 = r2.intValue();
        r3.<init>(r5, r6, r2);
        return r3;
        r2 = BROKEN_PATTERN;
        r2 = r2.matcher(r9);
        r3 = r2.matches();
        if (r3 == 0) goto L_0x006f;
        r3 = r2.groupCount();
        if (r3 < r4) goto L_0x006f;
        r3 = new org.fourthline.cling.model.types.ServiceType;
        r5 = r2.group(r0);
        r6 = r2.group(r1);
        r2 = r2.group(r4);
        r2 = java.lang.Integer.valueOf(r2);
        r2 = r2.intValue();
        r3.<init>(r5, r6, r2);
        return r3;
        r2 = "urn:([a-zA-Z0-9\\-\\.]+):service:(.+?):([0-9]+).*";
        r2 = java.util.regex.Pattern.compile(r2);
        r2 = r2.matcher(r9);
        r3 = r2.matches();
        r5 = "' with: ";
        r6 = "UPnP specification violation, replacing invalid service type token '";
        r7 = "-";
        r8 = "[^a-zA-Z_0-9\\-]";
        if (r3 == 0) goto L_0x00c9;
        r3 = r2.groupCount();
        if (r3 < r4) goto L_0x00c9;
        r3 = r2.group(r1);
        r3 = r3.replaceAll(r8, r7);
        r7 = log;
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r8.append(r6);
        r6 = r2.group(r1);
        r8.append(r6);
        r8.append(r5);
        r8.append(r3);
        r5 = r8.toString();
        r7.warning(r5);
        r5 = new org.fourthline.cling.model.types.ServiceType;
        r6 = r2.group(r0);
        r2 = r2.group(r4);
        r2 = java.lang.Integer.valueOf(r2);
        r2 = r2.intValue();
        r5.<init>(r6, r3, r2);
        return r5;
        r2 = "urn:([a-zA-Z0-9\\-\\.]+):serviceId:(.+?):([0-9]+).*";
        r2 = java.util.regex.Pattern.compile(r2);
        r2 = r2.matcher(r9);
        r3 = r2.matches();
        if (r3 == 0) goto L_0x011b;
        r3 = r2.groupCount();
        if (r3 < r4) goto L_0x011b;
        r3 = r2.group(r1);
        r3 = r3.replaceAll(r8, r7);
        r7 = log;
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r8.append(r6);
        r6 = r2.group(r1);
        r8.append(r6);
        r8.append(r5);
        r8.append(r3);
        r5 = r8.toString();
        r7.warning(r5);
        r5 = new org.fourthline.cling.model.types.ServiceType;
        r6 = r2.group(r0);
        r2 = r2.group(r4);
        r2 = java.lang.Integer.valueOf(r2);
        r2 = r2.intValue();
        r5.<init>(r6, r3, r2);
        return r5;
        r0 = new org.fourthline.cling.model.types.InvalidValueException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Can't parse service type string (namespace/type/version): ";
        r1.append(r2);
        r1.append(r9);
        r9 = r1.toString();
        r0.<init>(r9);
        throw r0;
        r2 = move-exception;
        r3 = new org.fourthline.cling.model.types.InvalidValueException;
        r1 = new java.lang.Object[r1];
        r4 = 0;
        r1[r4] = r9;
        r9 = r2.toString();
        r1[r0] = r9;
        r9 = "Can't parse service type string (namespace/type/version) '%s': %s";
        r9 = java.lang.String.format(r9, r1);
        r3.<init>(r9);
        throw r3;
        r9 = new org.fourthline.cling.model.types.InvalidValueException;
        r0 = "Can't parse null string";
        r9.<init>(r0);
        throw r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.types.ServiceType.valueOf(java.lang.String):org.fourthline.cling.model.types.ServiceType");
    }

    public ServiceType(String str, String str2) {
        this(str, str2, 1);
    }

    public ServiceType(String str, String str2, int i) {
        this.version = 1;
        if (str != null) {
            if (!str.matches(Constants.REGEX_NAMESPACE)) {
                throw new IllegalArgumentException("Service type namespace contains illegal characters");
            }
        }
        this.namespace = str;
        if (str2 != null) {
            if (str2.matches(Constants.REGEX_TYPE) == null) {
                throw new IllegalArgumentException("Service type suffix too long (64) or contains illegal characters");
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

    public boolean implementsVersion(ServiceType serviceType) {
        if (serviceType != null && this.namespace.equals(serviceType.namespace) && this.type.equals(serviceType.type) && this.version >= serviceType.version) {
            return true;
        }
        return false;
    }

    public String toFriendlyString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getNamespace());
        String str = ":";
        stringBuilder.append(str);
        stringBuilder.append(getType());
        stringBuilder.append(str);
        stringBuilder.append(getVersion());
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("urn:");
        stringBuilder.append(getNamespace());
        stringBuilder.append(":service:");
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
            if (obj instanceof ServiceType) {
                ServiceType serviceType = (ServiceType) obj;
                return this.version == serviceType.version && this.namespace.equals(serviceType.namespace) && this.type.equals(serviceType.type) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.namespace.hashCode() * 31) + this.type.hashCode()) * 31) + this.version;
    }
}
