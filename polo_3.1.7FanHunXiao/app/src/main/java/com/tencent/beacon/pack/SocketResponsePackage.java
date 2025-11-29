package com.tencent.beacon.pack;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class SocketResponsePackage extends JceStruct {
    public byte[] body;
    public Map<String, String> header;
    public String msg;
    public int statusCode;
    public static Map<String, String> cache_header = new HashMap();
    public static byte[] cache_body = new byte[1];

    static {
        cache_header.put("", "");
        cache_body[0] = 0;
    }

    public SocketResponsePackage() {
        this.statusCode = 0;
        this.header = null;
        this.body = null;
        this.msg = "";
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void readFrom(JceInputStream aVar) {
        this.statusCode = aVar.m12598a(this.statusCode, 0, true);
        this.header = (Map) aVar.m12592a((JceInputStream) cache_header, 1, true);
        this.body = aVar.m12584a(cache_body, 2, true);
        this.msg = aVar.m12597a(3, false);
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(JceOutputStream bVar) {
        bVar.m12567a(this.statusCode, 0);
        bVar.m12560a((Map) this.header, 1);
        bVar.m12557a(this.body, 2);
        String str = this.msg;
        if (str != null) {
            bVar.m12562a(str, 3);
        }
    }

    public SocketResponsePackage(int i, Map<String, String> map, byte[] bArr, String str) {
        this.statusCode = 0;
        this.header = null;
        this.body = null;
        this.msg = "";
        this.statusCode = i;
        this.header = map;
        this.body = bArr;
        this.msg = str;
    }
}
