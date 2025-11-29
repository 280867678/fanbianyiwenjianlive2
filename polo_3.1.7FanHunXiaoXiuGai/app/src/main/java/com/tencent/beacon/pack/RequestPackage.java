package com.tencent.beacon.pack;

/* loaded from: classes2.dex */
public final class RequestPackage extends JceStruct {
    public static byte[] cache_sBuffer;
    public String appVersion;
    public String appkey;
    public int cmd;
    public byte encryType;
    public String model;
    public String osVersion;
    public byte platformId;
    public String reserved;
    public byte[] sBuffer;
    public String sdkId;
    public String sdkVersion;
    public byte zipType;

    public RequestPackage() {
        this.platformId = (byte) 0;
        this.appkey = "";
        this.appVersion = "";
        this.sdkId = "";
        this.sdkVersion = "";
        this.cmd = 0;
        this.sBuffer = null;
        this.encryType = (byte) 0;
        this.zipType = (byte) 0;
        this.model = "";
        this.osVersion = "";
        this.reserved = "";
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void readFrom(JceInputStream aVar) {
        this.platformId = aVar.m12602a(this.platformId, 0, true);
        this.appkey = aVar.m12597a(1, true);
        this.appVersion = aVar.m12597a(2, true);
        this.sdkId = aVar.m12597a(3, true);
        this.sdkVersion = aVar.m12597a(4, true);
        this.cmd = aVar.m12598a(this.cmd, 5, true);
        if (cache_sBuffer == null) {
            cache_sBuffer = new byte[1];
            cache_sBuffer[0] = 0;
        }
        this.sBuffer = aVar.m12584a(cache_sBuffer, 6, true);
        this.encryType = aVar.m12602a(this.encryType, 7, true);
        this.zipType = aVar.m12602a(this.zipType, 8, true);
        this.model = aVar.m12597a(9, false);
        this.osVersion = aVar.m12597a(10, false);
        this.reserved = aVar.m12597a(11, false);
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(JceOutputStream bVar) {
        bVar.m12571a(this.platformId, 0);
        bVar.m12562a(this.appkey, 1);
        bVar.m12562a(this.appVersion, 2);
        bVar.m12562a(this.sdkId, 3);
        bVar.m12562a(this.sdkVersion, 4);
        bVar.m12567a(this.cmd, 5);
        bVar.m12557a(this.sBuffer, 6);
        bVar.m12571a(this.encryType, 7);
        bVar.m12571a(this.zipType, 8);
        String str = this.model;
        if (str != null) {
            bVar.m12562a(str, 9);
        }
        String str2 = this.osVersion;
        if (str2 != null) {
            bVar.m12562a(str2, 10);
        }
        String str3 = this.reserved;
        if (str3 != null) {
            bVar.m12562a(str3, 11);
        }
    }

    public RequestPackage(byte b, String str, String str2, String str3, String str4, int i, byte[] bArr, byte b2, byte b3, String str5, String str6, String str7) {
        this.platformId = (byte) 0;
        this.appkey = "";
        this.appVersion = "";
        this.sdkId = "";
        this.sdkVersion = "";
        this.cmd = 0;
        this.sBuffer = null;
        this.encryType = (byte) 0;
        this.zipType = (byte) 0;
        this.model = "";
        this.osVersion = "";
        this.reserved = "";
        this.platformId = b;
        this.appkey = str;
        this.appVersion = str2;
        this.sdkId = str3;
        this.sdkVersion = str4;
        this.cmd = i;
        this.sBuffer = bArr;
        this.encryType = b2;
        this.zipType = b3;
        this.model = str5;
        this.osVersion = str6;
        this.reserved = str7;
    }
}
