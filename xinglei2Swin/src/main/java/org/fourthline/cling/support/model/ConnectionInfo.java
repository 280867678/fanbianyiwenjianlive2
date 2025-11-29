package org.fourthline.cling.support.model;

import org.fourthline.cling.model.ServiceReference;

public class ConnectionInfo {
    protected final int avTransportID;
    protected final int connectionID;
    protected Status connectionStatus;
    protected final Direction direction;
    protected final int peerConnectionID;
    protected final ServiceReference peerConnectionManager;
    protected final ProtocolInfo protocolInfo;
    protected final int rcsID;

    public enum Direction {
        Output,
        Input;

        public Direction getOpposite() {
            return equals(Output) ? Input : Output;
        }
    }

    public enum Status {
        OK,
        ContentFormatMismatch,
        InsufficientBandwidth,
        UnreliableChannel,
        Unknown
    }

    public ConnectionInfo() {
        this(0, 0, 0, null, null, -1, Direction.Input, Status.Unknown);
    }

    public ConnectionInfo(int i, int i2, int i3, ProtocolInfo protocolInfo, ServiceReference serviceReference, int i4, Direction direction, Status status) {
        this.connectionStatus = Status.Unknown;
        this.connectionID = i;
        this.rcsID = i2;
        this.avTransportID = i3;
        this.protocolInfo = protocolInfo;
        this.peerConnectionManager = serviceReference;
        this.peerConnectionID = i4;
        this.direction = direction;
        this.connectionStatus = status;
    }

    public int getConnectionID() {
        return this.connectionID;
    }

    public int getRcsID() {
        return this.rcsID;
    }

    public int getAvTransportID() {
        return this.avTransportID;
    }

    public ProtocolInfo getProtocolInfo() {
        return this.protocolInfo;
    }

    public ServiceReference getPeerConnectionManager() {
        return this.peerConnectionManager;
    }

    public int getPeerConnectionID() {
        return this.peerConnectionID;
    }

    public Direction getDirection() {
        return this.direction;
    }

    public synchronized Status getConnectionStatus() {
        return this.connectionStatus;
    }

    public synchronized void setConnectionStatus(Status status) {
        this.connectionStatus = status;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
        r4 = this;
        r0 = 1;
        if (r4 != r5) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = 0;
        if (r5 == 0) goto L_0x005f;
    L_0x0007:
        r2 = org.fourthline.cling.support.model.ConnectionInfo.class;
        r3 = r5.getClass();
        if (r2 == r3) goto L_0x0010;
    L_0x000f:
        goto L_0x005f;
    L_0x0010:
        r5 = (org.fourthline.cling.support.model.ConnectionInfo) r5;
        r2 = r4.avTransportID;
        r3 = r5.avTransportID;
        if (r2 == r3) goto L_0x0019;
    L_0x0018:
        return r1;
    L_0x0019:
        r2 = r4.connectionID;
        r3 = r5.connectionID;
        if (r2 == r3) goto L_0x0020;
    L_0x001f:
        return r1;
    L_0x0020:
        r2 = r4.peerConnectionID;
        r3 = r5.peerConnectionID;
        if (r2 == r3) goto L_0x0027;
    L_0x0026:
        return r1;
    L_0x0027:
        r2 = r4.rcsID;
        r3 = r5.rcsID;
        if (r2 == r3) goto L_0x002e;
    L_0x002d:
        return r1;
    L_0x002e:
        r2 = r4.connectionStatus;
        r3 = r5.connectionStatus;
        if (r2 == r3) goto L_0x0035;
    L_0x0034:
        return r1;
    L_0x0035:
        r2 = r4.direction;
        r3 = r5.direction;
        if (r2 == r3) goto L_0x003c;
    L_0x003b:
        return r1;
    L_0x003c:
        r2 = r4.peerConnectionManager;
        if (r2 == 0) goto L_0x0049;
    L_0x0040:
        r3 = r5.peerConnectionManager;
        r2 = r2.equals(r3);
        if (r2 != 0) goto L_0x004e;
    L_0x0048:
        goto L_0x004d;
    L_0x0049:
        r2 = r5.peerConnectionManager;
        if (r2 == 0) goto L_0x004e;
    L_0x004d:
        return r1;
    L_0x004e:
        r2 = r4.protocolInfo;
        r5 = r5.protocolInfo;
        if (r2 == 0) goto L_0x005b;
    L_0x0054:
        r5 = r2.equals(r5);
        if (r5 != 0) goto L_0x005e;
    L_0x005a:
        goto L_0x005d;
    L_0x005b:
        if (r5 == 0) goto L_0x005e;
    L_0x005d:
        return r1;
    L_0x005e:
        return r0;
    L_0x005f:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.ConnectionInfo.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int i = ((((this.connectionID * 31) + this.rcsID) * 31) + this.avTransportID) * 31;
        ProtocolInfo protocolInfo = this.protocolInfo;
        int i2 = 0;
        i = (i + (protocolInfo != null ? protocolInfo.hashCode() : 0)) * 31;
        ServiceReference serviceReference = this.peerConnectionManager;
        if (serviceReference != null) {
            i2 = serviceReference.hashCode();
        }
        return ((((((i + i2) * 31) + this.peerConnectionID) * 31) + this.direction.hashCode()) * 31) + this.connectionStatus.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(ConnectionInfo.class.getSimpleName());
        stringBuilder.append(") ID: ");
        stringBuilder.append(getConnectionID());
        stringBuilder.append(", Status: ");
        stringBuilder.append(getConnectionStatus());
        return stringBuilder.toString();
    }
}
