package com.tencent.beacon.pack;

/* loaded from: classes2.dex */
public final class ResponsePackage extends ResponseCommon {
    public static byte[] cache_sBuffer;
    public int cmd;
    public String encryKey;
    public String encryPublicKey;
    public byte encryType;
    public byte result;
    public byte[] sBuffer;
    public byte zipType;

    public ResponsePackage() {
        this.result = (byte) 0;
        this.cmd = 0;
        this.sBuffer = null;
        this.encryType = (byte) 0;
        this.zipType = (byte) 0;
        this.encryKey = "";
        this.encryPublicKey = "";
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void readFrom(JceInputStream aVar) {
        this.result = aVar.m12602a(this.result, 0, true);
        this.cmd = aVar.m12598a(this.cmd, 1, true);
        if (cache_sBuffer == null) {
            cache_sBuffer = new byte[1];
            cache_sBuffer[0] = 0;
        }
        this.sBuffer = aVar.m12584a(cache_sBuffer, 2, true);
        this.srcGatewayIp = aVar.m12597a(3, true);
        this.encryType = aVar.m12602a(this.encryType, 4, true);
        this.zipType = aVar.m12602a(this.zipType, 5, true);
        this.serverTime = aVar.m12596a(this.serverTime, 6, true);
        this.encryKey = aVar.m12597a(7, false);
        this.encryPublicKey = aVar.m12597a(8, false);
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(JceOutputStream bVar) {
        bVar.m12571a(this.result, 0);
        bVar.m12567a(this.cmd, 1);
        bVar.m12557a(this.sBuffer, 2);
        bVar.m12562a(this.srcGatewayIp, 3);
        bVar.m12571a(this.encryType, 4);
        bVar.m12571a(this.zipType, 5);
        bVar.m12566a(this.serverTime, 6);
        String str = this.encryKey;
        if (str != null) {
            bVar.m12562a(str, 7);
        }
        String str2 = this.encryPublicKey;
        if (str2 != null) {
            bVar.m12562a(str2, 8);
        }
    }

    public ResponsePackage(byte b, int i, byte[] bArr, String str, byte b2, byte b3, long j, String str2, String str3) {
        this.result = (byte) 0;
        this.cmd = 0;
        this.sBuffer = null;
        this.encryType = (byte) 0;
        this.zipType = (byte) 0;
        this.encryKey = "";
        this.encryPublicKey = "";
        this.result = b;
        this.cmd = i;
        this.sBuffer = bArr;
        this.srcGatewayIp = str;
        this.encryType = b2;
        this.zipType = b3;
        this.serverTime = j;
        this.encryKey = str2;
        this.encryPublicKey = str3;
    }
}
