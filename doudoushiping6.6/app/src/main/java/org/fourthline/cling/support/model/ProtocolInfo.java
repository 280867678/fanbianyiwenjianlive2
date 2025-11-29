package org.fourthline.cling.support.model;

import com.xiaomi.mipush.sdk.C16737c;
import org.fourthline.cling.model.types.InvalidValueException;
import org.seamless.util.C21483e;

/* loaded from: classes.dex */
public class ProtocolInfo {
    public static final String WILDCARD = "*";
    protected String additionalInfo;
    protected String contentFormat;
    protected String network;
    protected Protocol protocol;

    public ProtocolInfo(String str) throws InvalidValueException {
        this.protocol = Protocol.ALL;
        this.network = "*";
        this.contentFormat = "*";
        this.additionalInfo = "*";
        if (str != null) {
            String trim = str.trim();
            String[] split = trim.split(C16737c.f52579I);
            if (split.length == 4) {
                this.protocol = Protocol.value(split[0]);
                this.network = split[1];
                this.contentFormat = split[2];
                this.additionalInfo = split[3];
                return;
            }
            throw new InvalidValueException("Can't parse ProtocolInfo string: " + trim);
        }
        throw new NullPointerException();
    }

    public ProtocolInfo(C21483e eVar) {
        this.protocol = Protocol.ALL;
        this.network = "*";
        this.contentFormat = "*";
        this.additionalInfo = "*";
        this.protocol = Protocol.HTTP_GET;
        this.contentFormat = eVar.toString();
    }

    public ProtocolInfo(Protocol protocol, String str, String str2, String str3) {
        this.protocol = Protocol.ALL;
        this.network = "*";
        this.contentFormat = "*";
        this.additionalInfo = "*";
        this.protocol = protocol;
        this.network = str;
        this.contentFormat = str2;
        this.additionalInfo = str3;
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    public String getNetwork() {
        return this.network;
    }

    public String getContentFormat() {
        return this.contentFormat;
    }

    public C21483e getContentFormatMimeType() throws IllegalArgumentException {
        return C21483e.m1289a(this.contentFormat);
    }

    public String getAdditionalInfo() {
        return this.additionalInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ProtocolInfo protocolInfo = (ProtocolInfo) obj;
        return this.additionalInfo.equals(protocolInfo.additionalInfo) && this.contentFormat.equals(protocolInfo.contentFormat) && this.network.equals(protocolInfo.network) && this.protocol == protocolInfo.protocol;
    }

    public int hashCode() {
        return (((((this.protocol.hashCode() * 31) + this.network.hashCode()) * 31) + this.contentFormat.hashCode()) * 31) + this.additionalInfo.hashCode();
    }

    public String toString() {
        return this.protocol.toString() + C16737c.f52579I + this.network + C16737c.f52579I + this.contentFormat + C16737c.f52579I + this.additionalInfo;
    }
}
