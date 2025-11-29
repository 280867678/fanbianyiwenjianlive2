package com.p037io.liquidlink.p044g;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: com.io.liquidlink.g.e */
/* loaded from: classes6.dex */
public class C3084e implements Cloneable {

    /* renamed from: a */
    private final long f1359a;

    /* renamed from: b */
    private final List f1360b = new ArrayList();

    public C3084e(long j) {
        this.f1359a = j;
    }

    /* renamed from: a */
    private byte[] m1475a(int i) {
        for (C3083d dVar : this.f1360b) {
            if (((Integer) dVar.f1357a).intValue() == i) {
                return ((C3085f) dVar.f1358b).m1466a();
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m1471b(int i) {
        Iterator it2 = this.f1360b.iterator();
        while (it2.hasNext()) {
            if (((Integer) ((C3083d) it2.next()).f1357a).intValue() == i) {
                it2.remove();
            }
        }
    }

    /* renamed from: a */
    public long m1476a() {
        return this.f1359a + m1470c();
    }

    /* renamed from: a */
    public void m1474a(int i, byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 8 + 4];
        ByteBuffer order = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
        order.putLong(bArr2.length - 8).putInt(i);
        order.put(bArr);
        C3083d dVar = new C3083d(Integer.valueOf(i), new C3085f(bArr2));
        ListIterator listIterator = this.f1360b.listIterator();
        while (listIterator.hasNext()) {
            if (((Integer) ((C3083d) listIterator.next()).f1357a).intValue() == i) {
                listIterator.set(dVar);
                return;
            }
        }
        this.f1360b.add(dVar);
    }

    /* renamed from: a */
    public void m1473a(byte[] bArr) {
        if (bArr == null) {
            m1471b(987894612);
        } else {
            m1474a(987894612, bArr);
        }
    }

    /* renamed from: b */
    public long m1472b() {
        return this.f1359a;
    }

    /* renamed from: c */
    public long m1470c() {
        long j = 32;
        for (C3083d dVar : this.f1360b) {
            j += ((C3085f) dVar.f1358b).f1361a.length;
        }
        return j;
    }

    /* renamed from: d */
    public byte[] m1469d() {
        return m1475a(987894612);
    }

    /* renamed from: e */
    public ByteBuffer[] m1468e() {
        ByteBuffer[] byteBufferArr = new ByteBuffer[this.f1360b.size() + 2];
        long c = m1470c() - 8;
        byteBufferArr[0] = (ByteBuffer) ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(c).flip();
        int i = 1;
        for (C3083d dVar : this.f1360b) {
            i++;
            byteBufferArr[i] = ByteBuffer.wrap(((C3085f) dVar.f1358b).f1361a);
        }
        byteBufferArr[i] = (ByteBuffer) ByteBuffer.allocate(24).order(ByteOrder.LITTLE_ENDIAN).putLong(c).putLong(2334950737559900225L).putLong(3617552046287187010L).flip();
        return byteBufferArr;
    }

    /* renamed from: f */
    public C3084e clone() {
        C3084e eVar = new C3084e(this.f1359a);
        for (C3083d dVar : this.f1360b) {
            eVar.f1360b.add(new C3083d(dVar.f1357a, dVar.f1358b));
        }
        return eVar;
    }
}
