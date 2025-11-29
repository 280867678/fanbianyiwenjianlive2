package org.java_websocket.protocols;

import com.slzhibo.library.utils.ConstantUtils;
import java.util.regex.Pattern;

public class Protocol implements IProtocol {
    private static final Pattern patternComma = Pattern.compile(",");
    private static final Pattern patternSpace = Pattern.compile(ConstantUtils.PLACEHOLDER_STR_ONE);
    private final String providedProtocol;

    public Protocol(String str) {
        if (str != null) {
            this.providedProtocol = str;
            return;
        }
        throw new IllegalArgumentException();
    }

    public boolean acceptProvidedProtocol(String str) {
        for (Object equals : patternComma.split(patternSpace.matcher(str).replaceAll(""))) {
            if (this.providedProtocol.equals(equals)) {
                return true;
            }
        }
        return false;
    }

    public String getProvidedProtocol() {
        return this.providedProtocol;
    }

    public IProtocol copyInstance() {
        return new Protocol(getProvidedProtocol());
    }

    public String toString() {
        return getProvidedProtocol();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (Protocol.class == obj.getClass()) {
                return this.providedProtocol.equals(((Protocol) obj).providedProtocol);
            }
        }
        return null;
    }

    public int hashCode() {
        return this.providedProtocol.hashCode();
    }
}
