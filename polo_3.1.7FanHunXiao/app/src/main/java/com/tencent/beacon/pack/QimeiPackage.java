package com.tencent.beacon.pack;

/* loaded from: classes2.dex */
public final class QimeiPackage extends JceStruct implements Cloneable {
    public String qimei = "";
    public String imei = "";
    public String mac = "";
    public String imsi = "";
    public String androidId = "";
    public String model = "";
    public String brand = "";
    public String osVersion = "";
    public boolean broot = false;

    /* renamed from: qq */
    public String f10175qq = "";
    public String cid = "";

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void readFrom(JceInputStream aVar) {
        this.qimei = aVar.m12597a(0, false);
        this.imei = aVar.m12597a(1, false);
        this.mac = aVar.m12597a(2, false);
        this.imsi = aVar.m12597a(3, false);
        this.androidId = aVar.m12597a(4, false);
        this.model = aVar.m12597a(5, false);
        this.brand = aVar.m12597a(6, false);
        this.osVersion = aVar.m12597a(7, false);
        this.broot = aVar.m12586a(this.broot, 8, false);
        this.f10175qq = aVar.m12597a(9, false);
        this.cid = aVar.m12597a(10, false);
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(JceOutputStream bVar) {
        String str = this.qimei;
        if (str != null) {
            bVar.m12562a(str, 0);
        }
        String str2 = this.imei;
        if (str2 != null) {
            bVar.m12562a(str2, 1);
        }
        String str3 = this.mac;
        if (str3 != null) {
            bVar.m12562a(str3, 2);
        }
        String str4 = this.imsi;
        if (str4 != null) {
            bVar.m12562a(str4, 3);
        }
        String str5 = this.androidId;
        if (str5 != null) {
            bVar.m12562a(str5, 4);
        }
        String str6 = this.model;
        if (str6 != null) {
            bVar.m12562a(str6, 5);
        }
        String str7 = this.brand;
        if (str7 != null) {
            bVar.m12562a(str7, 6);
        }
        String str8 = this.osVersion;
        if (str8 != null) {
            bVar.m12562a(str8, 7);
        }
        bVar.m12558a(this.broot, 8);
        String str9 = this.f10175qq;
        if (str9 != null) {
            bVar.m12562a(str9, 9);
        }
        String str10 = this.cid;
        if (str10 != null) {
            bVar.m12562a(str10, 10);
        }
    }
}
