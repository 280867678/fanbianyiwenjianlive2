package org.fourthline.cling.model.types;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.UUID;
import java.util.logging.Logger;
import org.fourthline.cling.model.ModelUtil;

public class UDN {
    public static final String PREFIX = "uuid:";
    private static final Logger log = Logger.getLogger(UDN.class.getName());
    private String identifierString;

    public UDN(String str) {
        this.identifierString = str;
    }

    public UDN(UUID uuid) {
        this.identifierString = uuid.toString();
    }

    public boolean isUDA11Compliant() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.identifierString;	 Catch:{ IllegalArgumentException -> 0x0007 }
        java.util.UUID.fromString(r0);	 Catch:{ IllegalArgumentException -> 0x0007 }
        r0 = 1;
        return r0;
    L_0x0007:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.types.UDN.isUDA11Compliant():boolean");
    }

    public String getIdentifierString() {
        return this.identifierString;
    }

    public static UDN valueOf(String str) {
        if (str.startsWith("uuid:")) {
            str = str.substring(5);
        }
        return new UDN(str);
    }

    public static UDN uniqueSystemIdentifier(String str) {
        String str2 = "UTF-8";
        StringBuilder stringBuilder = new StringBuilder();
        if (ModelUtil.ANDROID_RUNTIME) {
            throw new RuntimeException("This method does not create a unique identifier on Android, see the Javadoc and use new UDN(UUID) instead!");
        }
        try {
            stringBuilder.append(new String(ModelUtil.getFirstNetworkInterfaceHardwareAddress(), str2));
            try {
                return new UDN(new UUID(new BigInteger(-1, MessageDigest.getInstance("MD5").digest(stringBuilder.toString().getBytes(str2))).longValue(), (long) str.hashCode()));
            } catch (String str3) {
                throw new RuntimeException(str3);
            }
        } catch (String str32) {
            throw new RuntimeException(str32);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("uuid:");
        stringBuilder.append(getIdentifierString());
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (obj instanceof UDN) {
                return this.identifierString.equals(((UDN) obj).identifierString);
            }
        }
        return null;
    }

    public int hashCode() {
        return this.identifierString.hashCode();
    }
}
