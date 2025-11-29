package com.tencent.beacon.pack;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class RequestPacket extends JceStruct {
    public static Map<String, String> cache_context;
    public static byte[] cache_sBuffer;
    public Map<String, String> context;
    public byte[] sBuffer;
    public Map<String, String> status;
    public short iVersion = 3;
    public byte cPacketType = 0;
    public int iMessageType = 0;
    public int iRequestId = 0;
    public String sServantName = null;
    public String sFuncName = null;
    public int iTimeout = 0;

    @Override // com.tencent.beacon.pack.JceStruct
    public void readFrom(JceInputStream aVar) {
        try {
            this.iVersion = aVar.m12587a(this.iVersion, 1, true);
            this.cPacketType = aVar.m12602a(this.cPacketType, 2, true);
            this.iMessageType = aVar.m12598a(this.iMessageType, 3, true);
            this.iRequestId = aVar.m12598a(this.iRequestId, 4, true);
            this.sServantName = aVar.m12597a(5, true);
            this.sFuncName = aVar.m12597a(6, true);
            if (cache_sBuffer == null) {
                cache_sBuffer = new byte[]{0};
            }
            this.sBuffer = aVar.m12584a(cache_sBuffer, 7, true);
            this.iTimeout = aVar.m12598a(this.iTimeout, 8, true);
            if (cache_context == null) {
                cache_context = new HashMap();
                cache_context.put("", "");
            }
            this.context = (Map) aVar.m12592a((JceInputStream) cache_context, 9, true);
            if (cache_context == null) {
                cache_context = new HashMap();
                cache_context.put("", "");
            }
            this.status = (Map) aVar.m12592a((JceInputStream) cache_context, 10, true);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override // com.tencent.beacon.pack.JceStruct
    public void writeTo(JceOutputStream bVar) {
        bVar.m12559a(this.iVersion, 1);
        bVar.m12571a(this.cPacketType, 2);
        bVar.m12567a(this.iMessageType, 3);
        bVar.m12567a(this.iRequestId, 4);
        bVar.m12562a(this.sServantName, 5);
        bVar.m12562a(this.sFuncName, 6);
        bVar.m12557a(this.sBuffer, 7);
        bVar.m12567a(this.iTimeout, 8);
        bVar.m12560a((Map) this.context, 9);
        bVar.m12560a((Map) this.status, 10);
    }
}
