package com.tencent.beacon.pack;

/* loaded from: classes2.dex */
public final class ResponsePackageV2 extends ResponseCommon implements Cloneable {
    public int result = 0;
    public String msg = "";

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void readFrom(JceInputStream aVar) {
        this.result = aVar.m12598a(this.result, 0, true);
        this.srcGatewayIp = aVar.m12597a(1, true);
        this.serverTime = aVar.m12596a(this.serverTime, 2, true);
        this.msg = aVar.m12597a(3, true);
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(JceOutputStream bVar) {
        bVar.m12567a(this.result, 0);
        bVar.m12562a(this.srcGatewayIp, 1);
        bVar.m12566a(this.serverTime, 2);
        bVar.m12562a(this.msg, 3);
    }
}
