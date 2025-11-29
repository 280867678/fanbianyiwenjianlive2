package com.io.liquidlink.g;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes3.dex */
public class e implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private final long f529a;

    /* renamed from: b  reason: collision with root package name */
    private final List f530b = new ArrayList();

    public e(long j) {
        this.f529a = j;
    }

    private byte[] a(int i) {
        for (d dVar : this.f530b) {
            if (((Integer) dVar.f527a).intValue() == i) {
                return ((f) dVar.f528b).a();
            }
        }
        return null;
    }

    private void b(int i) {
        Iterator it2 = this.f530b.iterator();
        while (it2.hasNext()) {
            if (((Integer) ((d) it2.next()).f527a).intValue() == i) {
                it2.remove();
            }
        }
    }

    public long a() {
        return this.f529a + c();
    }

    public void a(int i, byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 8 + 4];
        ByteBuffer order = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
        order.putLong(bArr2.length - 8).putInt(i);
        order.put(bArr);
        d dVar = new d(Integer.valueOf(i), new f(bArr2));
        ListIterator listIterator = this.f530b.listIterator();
        while (listIterator.hasNext()) {
            if (((Integer) ((d) listIterator.next()).f527a).intValue() == i) {
                listIterator.set(dVar);
                return;
            }
        }
        this.f530b.add(dVar);
    }

    public void a(byte[] bArr) {
        if (bArr == null) {
            b(987894612);
        } else {
            a(987894612, bArr);
        }
    }

    public long b() {
        return this.f529a;
    }

    public long c() {
        long j = 32;
        for (d dVar : this.f530b) {
            j += ((f) dVar.f528b).f531a.length;
        }
        return j;
    }

    public byte[] d() {
        return a(987894612);
    }

    public ByteBuffer[] e() {
        ByteBuffer[] byteBufferArr = new ByteBuffer[this.f530b.size() + 2];
        long c = c() - 8;
        byteBufferArr[0] = (ByteBuffer) ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(c).flip();
        int i = 1;
        for (d dVar : this.f530b) {
            i++;
            byteBufferArr[i] = ByteBuffer.wrap(((f) dVar.f528b).f531a);
        }
        byteBufferArr[i] = (ByteBuffer) ByteBuffer.allocate(24).order(ByteOrder.LITTLE_ENDIAN).putLong(c).putLong(2334950737559900225L).putLong(3617552046287187010L).flip();
        return byteBufferArr;
    }

    /* renamed from: f */
    public e clone() {
        e eVar = new e(this.f529a);
        for (d dVar : this.f530b) {
            eVar.f530b.add(new d(dVar.f527a, dVar.f528b));
        }
        return eVar;
    }
}
