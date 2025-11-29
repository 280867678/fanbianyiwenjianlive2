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
    public void readFrom(a aVar) {
        this.statusCode = aVar.a(this.statusCode, 0, true);
        this.header = (Map) aVar.a((a) cache_header, 1, true);
        this.body = aVar.a(cache_body, 2, true);
        this.msg = aVar.a(3, false);
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(b bVar) {
        bVar.a(this.statusCode, 0);
        bVar.a((Map) this.header, 1);
        bVar.a(this.body, 2);
        String str = this.msg;
        if (str != null) {
            bVar.a(str, 3);
        }
    }

    public SocketResponsePackage(int i2, Map<String, String> map, byte[] bArr, String str) {
        this.statusCode = 0;
        this.header = null;
        this.body = null;
        this.msg = "";
        this.statusCode = i2;
        this.header = map;
        this.body = bArr;
        this.msg = str;
    }
}
