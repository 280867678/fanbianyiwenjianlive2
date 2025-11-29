package com.tencent.beacon.pack;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class SocketRequestPackage extends JceStruct {
    public byte[] body;
    public Map<String, String> header;
    public static Map<String, String> cache_header = new HashMap();
    public static byte[] cache_body = new byte[1];

    static {
        cache_header.put("", "");
        cache_body[0] = 0;
    }

    public SocketRequestPackage() {
        this.header = null;
        this.body = null;
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void readFrom(JceInputStream aVar) {
        this.header = (Map) aVar.m12592a((JceInputStream) cache_header, 0, true);
        this.body = aVar.m12584a(cache_body, 1, true);
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(JceOutputStream bVar) {
        bVar.m12560a((Map) this.header, 0);
        bVar.m12557a(this.body, 1);
    }

    public SocketRequestPackage(Map<String, String> map, byte[] bArr) {
        this.header = null;
        this.body = null;
        this.header = map;
        this.body = bArr;
    }
}
