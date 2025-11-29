package org.fourthline.cling.model.message.header;

import com.seven.movie.commonservice.api.ApiConstant;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Logger;

public abstract class UpnpHeader<T> {
    private static final Logger log = Logger.getLogger(UpnpHeader.class.getName());
    private T value;

    public enum Type {
        USN(r12, USNRootDeviceHeader.class, DeviceUSNHeader.class, ServiceUSNHeader.class, r4),
        NT(r14, r3, r2, r1, r0, ServiceTypeHeader.class, r4, NTEventHeader.class),
        NTS("NTS", NTSHeader.class),
        HOST("HOST", HostHeader.class),
        SERVER("SERVER", ServerHeader.class),
        LOCATION(ApiConstant.LOCATION, LocationHeader.class),
        MAX_AGE("CACHE-CONTROL", MaxAgeHeader.class),
        USER_AGENT("USER-AGENT", UserAgentHeader.class),
        CONTENT_TYPE("CONTENT-TYPE", ContentTypeHeader.class),
        MAN("MAN", MANHeader.class),
        MX("MX", MXHeader.class),
        ST("ST", STAllHeader.class, r3, r2, r1, r0, ServiceTypeHeader.class, r4),
        EXT("EXT", EXTHeader.class),
        SOAPACTION("SOAPACTION", SoapActionHeader.class),
        TIMEOUT("TIMEOUT", TimeoutHeader.class),
        CALLBACK("CALLBACK", CallbackHeader.class),
        SID("SID", SubscriptionIdHeader.class),
        SEQ("SEQ", EventSequenceHeader.class),
        RANGE("RANGE", RangeHeader.class),
        CONTENT_RANGE("CONTENT-RANGE", ContentRangeHeader.class),
        PRAGMA("PRAGMA", PragmaHeader.class),
        EXT_IFACE_MAC("X-CLING-IFACE-MAC", InterfaceMacHeader.class),
        EXT_AV_CLIENT_INFO("X-AV-CLIENT-INFO", AVClientInfoHeader.class);
        
        private static Map<String, Type> byName;
        private Class<? extends UpnpHeader>[] headerTypes;
        private String httpName;

        static {
            byName = new HashMap<String, Type>() {
                {
                    for (Type type : Type.values()) {
                        put(type.getHttpName(), type);
                    }
                }
            };
        }

        @SafeVarargs
        private Type(String str, Class<? extends UpnpHeader>... clsArr) {
            this.httpName = str;
            this.headerTypes = clsArr;
        }

        public String getHttpName() {
            return this.httpName;
        }

        public Class<? extends UpnpHeader>[] getHeaderTypes() {
            return this.headerTypes;
        }

        public boolean isValidHeaderType(Class<? extends UpnpHeader> cls) {
            for (Class isAssignableFrom : getHeaderTypes()) {
                if (isAssignableFrom.isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        }

        public static Type getByHttpName(String str) {
            return str == null ? null : (Type) byName.get(str.toUpperCase(Locale.ROOT));
        }
    }

    public abstract String getString();

    public abstract void setString(String str) throws InvalidHeaderException;

    public void setValue(T t) {
        this.value = t;
    }

    public T getValue() {
        return this.value;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.fourthline.cling.model.message.header.UpnpHeader newInstance(org.fourthline.cling.model.message.header.UpnpHeader.Type r7, java.lang.String r8) {
        /*
        r0 = 0;
        r1 = 0;
        r2 = r0;
    L_0x0003:
        r3 = r7.getHeaderTypes();
        r3 = r3.length;
        if (r1 >= r3) goto L_0x009f;
    L_0x000a:
        if (r2 != 0) goto L_0x009f;
    L_0x000c:
        r3 = r7.getHeaderTypes();
        r3 = r3[r1];
        r4 = log;	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r5 = new java.lang.StringBuilder;	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r5.<init>();	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r6 = "Trying to parse '";
        r5.append(r6);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r5.append(r7);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r6 = "' with class: ";
        r5.append(r6);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r6 = r3.getSimpleName();	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r5.append(r6);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r5 = r5.toString();	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r4.finest(r5);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r4 = r3.newInstance();	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r4 = (org.fourthline.cling.model.message.header.UpnpHeader) r4;	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        if (r8 == 0) goto L_0x0044;
    L_0x003c:
        r4.setString(r8);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0040 }
        goto L_0x0044;
    L_0x0040:
        r2 = move-exception;
        r3 = r2;
        r2 = r4;
        goto L_0x0047;
    L_0x0044:
        r2 = r4;
        goto L_0x009b;
    L_0x0046:
        r3 = move-exception;
    L_0x0047:
        r4 = log;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "Error instantiating header of type '";
        r5.append(r6);
        r5.append(r7);
        r6 = "' with value: ";
        r5.append(r6);
        r5.append(r8);
        r5 = r5.toString();
        r4.severe(r5);
        r4 = log;
        r5 = java.util.logging.Level.SEVERE;
        r3 = org.seamless.util.Exceptions.unwrap(r3);
        r6 = "Exception root cause: ";
        r4.log(r5, r6, r3);
        goto L_0x009b;
    L_0x0073:
        r2 = move-exception;
        r4 = log;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "Invalid header value for tested type: ";
        r5.append(r6);
        r3 = r3.getSimpleName();
        r5.append(r3);
        r3 = " - ";
        r5.append(r3);
        r2 = r2.getMessage();
        r5.append(r2);
        r2 = r5.toString();
        r4.finest(r2);
        r2 = r0;
    L_0x009b:
        r1 = r1 + 1;
        goto L_0x0003;
    L_0x009f:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.message.header.UpnpHeader.newInstance(org.fourthline.cling.model.message.header.UpnpHeader$Type, java.lang.String):org.fourthline.cling.model.message.header.UpnpHeader");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append(") '");
        stringBuilder.append(getValue());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}
