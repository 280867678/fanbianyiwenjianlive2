package org.fourthline.cling.support.model.dlna;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Logger;

public abstract class DLNAAttribute<T> {
    private static final Logger log = Logger.getLogger(DLNAAttribute.class.getName());
    private T value;

    public enum Type {
        DLNA_ORG_PN("DLNA.ORG_PN", DLNAProfileAttribute.class),
        DLNA_ORG_OP("DLNA.ORG_OP", DLNAOperationsAttribute.class),
        DLNA_ORG_PS("DLNA.ORG_PS", DLNAPlaySpeedAttribute.class),
        DLNA_ORG_CI("DLNA.ORG_CI", DLNAConversionIndicatorAttribute.class),
        DLNA_ORG_FLAGS("DLNA.ORG_FLAGS", DLNAFlagsAttribute.class);
        
        private static Map<String, Type> byName;
        private String attributeName;
        private Class<? extends DLNAAttribute>[] attributeTypes;

        static {
            byName = new HashMap<String, Type>() {
                {
                    for (Type type : Type.values()) {
                        put(type.getAttributeName().toUpperCase(Locale.ROOT), type);
                    }
                }
            };
        }

        @SafeVarargs
        private Type(String str, Class<? extends DLNAAttribute>... clsArr) {
            this.attributeName = str;
            this.attributeTypes = clsArr;
        }

        public String getAttributeName() {
            return this.attributeName;
        }

        public Class<? extends DLNAAttribute>[] getAttributeTypes() {
            return this.attributeTypes;
        }

        public static Type valueOfAttributeName(String str) {
            return str == null ? null : (Type) byName.get(str.toUpperCase(Locale.ROOT));
        }
    }

    public abstract String getString();

    public abstract void setString(String str, String str2) throws InvalidDLNAProtocolAttributeException;

    public void setValue(T t) {
        this.value = t;
    }

    public T getValue() {
        return this.value;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.fourthline.cling.support.model.dlna.DLNAAttribute newInstance(org.fourthline.cling.support.model.dlna.DLNAAttribute.Type r7, java.lang.String r8, java.lang.String r9) {
        /*
        r0 = 0;
        r1 = 0;
        r2 = r0;
    L_0x0003:
        r3 = r7.getAttributeTypes();
        r3 = r3.length;
        if (r1 >= r3) goto L_0x009f;
    L_0x000a:
        if (r2 != 0) goto L_0x009f;
    L_0x000c:
        r3 = r7.getAttributeTypes();
        r3 = r3[r1];
        r4 = log;	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        r5 = new java.lang.StringBuilder;	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        r5.<init>();	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        r6 = "Trying to parse DLNA '";
        r5.append(r6);	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        r5.append(r7);	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        r6 = "' with class: ";
        r5.append(r6);	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        r6 = r3.getSimpleName();	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        r5.append(r6);	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        r5 = r5.toString();	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        r4.finest(r5);	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        r4 = r3.newInstance();	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        r4 = (org.fourthline.cling.support.model.dlna.DLNAAttribute) r4;	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0046 }
        if (r8 == 0) goto L_0x0044;
    L_0x003c:
        r4.setString(r8, r9);	 Catch:{ InvalidDLNAProtocolAttributeException -> 0x0073, Exception -> 0x0040 }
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
        r6 = "Error instantiating DLNA attribute of type '";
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
        r6 = "Invalid DLNA attribute value for tested type: ";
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
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.DLNAAttribute.newInstance(org.fourthline.cling.support.model.dlna.DLNAAttribute$Type, java.lang.String, java.lang.String):org.fourthline.cling.support.model.dlna.DLNAAttribute");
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
