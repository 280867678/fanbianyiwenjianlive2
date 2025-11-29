package com.io.liquidlink.p072g;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: com.io.liquidlink.g.e */
public class C2100e implements Cloneable {

    /* renamed from: a */
    private final long f1521a;

    /* renamed from: b */
    private final List f1522b = new ArrayList();

    public C2100e(long j) {
        this.f1521a = j;
    }

    /* renamed from: a */
    private byte[] m1903a(int i) {
        for (C2099d dVar : this.f1522b) {
            if (((Integer) dVar.f1519a).intValue() == i) {
                return ((C2101f) dVar.f1520b).mo33486a();
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m1904b(int i) {
        Iterator it = this.f1522b.iterator();
        while (it.hasNext()) {
            if (((Integer) ((C2099d) it.next()).f1519a).intValue() == i) {
                it.remove();
            }
        }
    }

    /* renamed from: a */
    public long mo33477a() {
        return this.f1521a + mo33481c();
    }

    /* renamed from: a */
    public void mo33478a(int i, byte[] bArr) {
        byte[] bArr2 = new byte[(bArr.length + 8 + 4)];
        ByteBuffer order = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
        order.putLong((long) (bArr2.length - 8)).putInt(i);
        order.put(bArr);
        C2099d dVar = new C2099d(Integer.valueOf(i), new C2101f(bArr2));
        ListIterator listIterator = this.f1522b.listIterator();
        while (listIterator.hasNext()) {
            if (((Integer) ((C2099d) listIterator.next()).f1519a).intValue() == i) {
                listIterator.set(dVar);
                return;
            }
        }
        this.f1522b.add(dVar);
    }

    /* renamed from: a */
    public void mo33479a(byte[] bArr) {
        if (bArr == null) {
            m1904b(987894612);
        } else {
            mo33478a(987894612, bArr);
        }
    }

    /* renamed from: b */
    public long mo33480b() {
        return this.f1521a;
    }

    /* renamed from: c */
    public long mo33481c() {
        long j = 32;
        for (C2099d dVar : this.f1522b) {
            j += (long) ((C2101f) dVar.f1520b).f1523a.length;
        }
        return j;
    }

    /* renamed from: d */
    public byte[] mo33483d() {
        return m1903a(987894612);
    }

    /* renamed from: e */
    public ByteBuffer[] mo33484e() {
        ByteBuffer[] byteBufferArr = new ByteBuffer[(this.f1522b.size() + 2)];
        long c = mo33481c() - 8;
        byteBufferArr[0] = (ByteBuffer) ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(c).flip();
        int i = 1;
        for (C2099d dVar : this.f1522b) {
            byteBufferArr[i] = ByteBuffer.wrap(((C2101f) dVar.f1520b).f1523a);
            i++;
        }
        byteBufferArr[i] = (ByteBuffer) ByteBuffer.allocate(24).order(ByteOrder.LITTLE_ENDIAN).putLong(c).putLong(2334950737559900225L).putLong(3617552046287187010L).flip();
        return byteBufferArr;
    }

    /* renamed from: f */
    public C2100e clone() {
        C2100e eVar = new C2100e(this.f1521a);
        for (C2099d dVar : this.f1522b) {
            eVar.f1522b.add(new C2099d(dVar.f1519a, dVar.f1520b));
        }
        return eVar;
    }
}
