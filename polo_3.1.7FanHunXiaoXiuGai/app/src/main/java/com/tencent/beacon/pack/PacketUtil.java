package com.tencent.beacon.pack;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.tencent.beacon.pack.c */
/* loaded from: classes2.dex */
public class PacketUtil {

    /* renamed from: a */
    public static HashMap<String, byte[]> f10184a = new HashMap<>();

    /* renamed from: b */
    public HashMap<String, byte[]> f10185b = new HashMap<>();

    /* renamed from: c */
    public JceInputStream f10186c = new JceInputStream();

    /* renamed from: d */
    public String f10187d = "GBK";

    /* renamed from: e */
    public final RequestPacket f10188e = new RequestPacket();

    static {
        f10184a.put("", new byte[0]);
    }

    /* renamed from: a */
    public void m12546a(int i) {
        this.f10188e.iRequestId = i;
    }

    /* renamed from: b */
    public void m12539b(String str) {
        this.f10188e.sServantName = str;
    }

    /* renamed from: a */
    public void m12545a(String str) {
        this.f10188e.sFuncName = str;
    }

    /* renamed from: b */
    public <T> void m12538b(String str, T t) {
        if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        } else if (t == null) {
            throw new IllegalArgumentException("put value can not is null");
        } else if (!(t instanceof Set)) {
            JceOutputStream bVar = new JceOutputStream();
            bVar.m12563a(this.f10187d);
            bVar.m12564a(t, 0);
            this.f10185b.put(str, m12543a(bVar.m12572a()));
        } else {
            throw new IllegalArgumentException("can not support Set");
        }
    }

    /* renamed from: a */
    public byte[] m12547a() {
        JceOutputStream bVar = new JceOutputStream(0);
        bVar.m12563a(this.f10187d);
        bVar.m12560a((Map) this.f10185b, 0);
        RequestPacket requestPacket = this.f10188e;
        requestPacket.iVersion = (short) 3;
        requestPacket.sBuffer = m12543a(bVar.m12572a());
        JceOutputStream bVar2 = new JceOutputStream(0);
        bVar2.m12563a(this.f10187d);
        this.f10188e.writeTo(bVar2);
        byte[] a = m12543a(bVar2.m12572a());
        int length = a.length + 4;
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length).put(a).flip();
        return allocate.array();
    }

    /* renamed from: b */
    private void m12540b() {
        JceInputStream aVar = new JceInputStream(this.f10188e.sBuffer);
        aVar.m12591a(this.f10187d);
        this.f10185b = aVar.m12589a((Map) f10184a, 0, false);
    }

    /* renamed from: a */
    public void m12542a(byte[] bArr) {
        if (bArr.length >= 4) {
            try {
                JceInputStream aVar = new JceInputStream(bArr, 4);
                aVar.m12591a(this.f10187d);
                this.f10188e.readFrom(aVar);
                m12540b();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new IllegalArgumentException("decode package must include size head");
        }
    }

    /* renamed from: a */
    public <T> T m12544a(String str, T t) throws Exception {
        if (!this.f10185b.containsKey(str)) {
            return null;
        }
        try {
            return (T) m12541a(this.f10185b.get(str), t);
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    /* renamed from: a */
    private Object m12541a(byte[] bArr, Object obj) {
        this.f10186c.m12585a(bArr);
        this.f10186c.m12591a(this.f10187d);
        return this.f10186c.m12592a((JceInputStream) obj, 0, true);
    }

    /* renamed from: a */
    private byte[] m12543a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.position()];
        System.arraycopy(byteBuffer.array(), 0, bArr, 0, bArr.length);
        return bArr;
    }
}
