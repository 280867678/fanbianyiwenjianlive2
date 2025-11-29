package org.fourthline.cling.support.model;

import java.util.Map;
import org.apache.commons.cli.HelpFormatter;
import org.fourthline.cling.model.action.ActionArgumentValue;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;
import org.fourthline.cling.model.types.UnsignedIntegerTwoBytes;

public class PortMapping {
    private String description;
    private boolean enabled;
    private UnsignedIntegerTwoBytes externalPort;
    private String internalClient;
    private UnsignedIntegerTwoBytes internalPort;
    private UnsignedIntegerFourBytes leaseDurationSeconds;
    private Protocol protocol;
    private String remoteHost;

    public enum Protocol {
        UDP,
        TCP
    }

    public PortMapping(Map<String, ActionArgumentValue<Service>> map) {
        this(((Boolean) ((ActionArgumentValue) map.get("NewEnabled")).getValue()).booleanValue(), (UnsignedIntegerFourBytes) ((ActionArgumentValue) map.get("NewLeaseDuration")).getValue(), (String) ((ActionArgumentValue) map.get("NewRemoteHost")).getValue(), (UnsignedIntegerTwoBytes) ((ActionArgumentValue) map.get("NewExternalPort")).getValue(), (UnsignedIntegerTwoBytes) ((ActionArgumentValue) map.get("NewInternalPort")).getValue(), (String) ((ActionArgumentValue) map.get("NewInternalClient")).getValue(), Protocol.valueOf(((ActionArgumentValue) map.get("NewProtocol")).toString()), (String) ((ActionArgumentValue) map.get("NewPortMappingDescription")).getValue());
    }

    public PortMapping(int i, String str, Protocol protocol) {
        long j = (long) i;
        this(true, new UnsignedIntegerFourBytes(0), null, new UnsignedIntegerTwoBytes(j), new UnsignedIntegerTwoBytes(j), str, protocol, null);
    }

    public PortMapping(int i, String str, Protocol protocol, String str2) {
        long j = (long) i;
        this(true, new UnsignedIntegerFourBytes(0), null, new UnsignedIntegerTwoBytes(j), new UnsignedIntegerTwoBytes(j), str, protocol, str2);
    }

    public PortMapping(String str, UnsignedIntegerTwoBytes unsignedIntegerTwoBytes, Protocol protocol) {
        this(true, new UnsignedIntegerFourBytes(0), str, unsignedIntegerTwoBytes, null, null, protocol, null);
    }

    public PortMapping(boolean z, UnsignedIntegerFourBytes unsignedIntegerFourBytes, String str, UnsignedIntegerTwoBytes unsignedIntegerTwoBytes, UnsignedIntegerTwoBytes unsignedIntegerTwoBytes2, String str2, Protocol protocol, String str3) {
        this.enabled = z;
        this.leaseDurationSeconds = unsignedIntegerFourBytes;
        this.remoteHost = str;
        this.externalPort = unsignedIntegerTwoBytes;
        this.internalPort = unsignedIntegerTwoBytes2;
        this.internalClient = str2;
        this.protocol = protocol;
        this.description = str3;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public UnsignedIntegerFourBytes getLeaseDurationSeconds() {
        return this.leaseDurationSeconds;
    }

    public void setLeaseDurationSeconds(UnsignedIntegerFourBytes unsignedIntegerFourBytes) {
        this.leaseDurationSeconds = unsignedIntegerFourBytes;
    }

    public boolean hasRemoteHost() {
        String str = this.remoteHost;
        return str != null && str.length() > 0;
    }

    public String getRemoteHost() {
        String str = this.remoteHost;
        return str == null ? HelpFormatter.DEFAULT_OPT_PREFIX : str;
    }

    public void setRemoteHost(String str) {
        if (str == null || str.equals(HelpFormatter.DEFAULT_OPT_PREFIX) || str.length() == 0) {
            str = null;
        }
        this.remoteHost = str;
    }

    public UnsignedIntegerTwoBytes getExternalPort() {
        return this.externalPort;
    }

    public void setExternalPort(UnsignedIntegerTwoBytes unsignedIntegerTwoBytes) {
        this.externalPort = unsignedIntegerTwoBytes;
    }

    public UnsignedIntegerTwoBytes getInternalPort() {
        return this.internalPort;
    }

    public void setInternalPort(UnsignedIntegerTwoBytes unsignedIntegerTwoBytes) {
        this.internalPort = unsignedIntegerTwoBytes;
    }

    public String getInternalClient() {
        return this.internalClient;
    }

    public void setInternalClient(String str) {
        this.internalClient = str;
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    public void setProtocol(Protocol protocol) {
        this.protocol = protocol;
    }

    public boolean hasDescription() {
        return this.description != null;
    }

    public String getDescription() {
        String str = this.description;
        return str == null ? HelpFormatter.DEFAULT_OPT_PREFIX : str;
    }

    public void setDescription(String str) {
        if (str == null || str.equals(HelpFormatter.DEFAULT_OPT_PREFIX) || str.length() == 0) {
            str = null;
        }
        this.description = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(PortMapping.class.getSimpleName());
        stringBuilder.append(") Protocol: ");
        stringBuilder.append(getProtocol());
        stringBuilder.append(", ");
        stringBuilder.append(getExternalPort());
        stringBuilder.append(" => ");
        stringBuilder.append(getInternalClient());
        return stringBuilder.toString();
    }
}
