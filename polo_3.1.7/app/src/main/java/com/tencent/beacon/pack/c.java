package com.tencent.beacon.pack;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: PacketUtil.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static HashMap<String, byte[]> f6231a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    public HashMap<String, byte[]> f6232b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    public a f6233c = new a();

    /* renamed from: d  reason: collision with root package name */
    public String f6234d = "GBK";

    /* renamed from: e  reason: collision with root package name */
    public final RequestPacket f6235e = new RequestPacket();

    static {
        f6231a.put("", new byte[0]);
    }

    public void a(int i2) {
        this.f6235e.iRequestId = i2;
    }

    public void b(String str) {
        this.f6235e.sServantName = str;
    }

    public void a(String str) {
        this.f6235e.sFuncName = str;
    }

    public <T> void b(String str, T t) {
        if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        } else if (t == null) {
            throw new IllegalArgumentException("put value can not is null");
        } else if (!(t instanceof Set)) {
            b bVar = new b();
            bVar.a(this.f6234d);
            bVar.a(t, 0);
            this.f6232b.put(str, a(bVar.a()));
        } else {
            throw new IllegalArgumentException("can not support Set");
        }
    }

    public byte[] a() {
        b bVar = new b(0);
        bVar.a(this.f6234d);
        bVar.a((Map) this.f6232b, 0);
        RequestPacket requestPacket = this.f6235e;
        requestPacket.iVersion = (short) 3;
        requestPacket.sBuffer = a(bVar.a());
        b bVar2 = new b(0);
        bVar2.a(this.f6234d);
        this.f6235e.writeTo(bVar2);
        byte[] a2 = a(bVar2.a());
        int length = a2.length + 4;
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length).put(a2).flip();
        return allocate.array();
    }

    private void b() {
        a aVar = new a(this.f6235e.sBuffer);
        aVar.a(this.f6234d);
        this.f6232b = aVar.a((Map) f6231a, 0, false);
    }

    public void a(byte[] bArr) {
        if (bArr.length >= 4) {
            try {
                a aVar = new a(bArr, 4);
                aVar.a(this.f6234d);
                this.f6235e.readFrom(aVar);
                b();
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        } else {
            throw new IllegalArgumentException("decode package must include size head");
        }
    }

    public <T> T a(String str, T t) throws Exception {
        if (!this.f6232b.containsKey(str)) {
            return null;
        }
        try {
            return (T) a(this.f6232b.get(str), t);
        } catch (Exception e2) {
            throw new Exception(e2);
        }
    }

    private Object a(byte[] bArr, Object obj) {
        this.f6233c.a(bArr);
        this.f6233c.a(this.f6234d);
        return this.f6233c.a((a) obj, 0, true);
    }

    private byte[] a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.position()];
        System.arraycopy(byteBuffer.array(), 0, bArr, 0, bArr.length);
        return bArr;
    }
}
