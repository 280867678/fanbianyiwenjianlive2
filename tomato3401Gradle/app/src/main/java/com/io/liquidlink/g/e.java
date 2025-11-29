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
    private final long f558a;

    /* renamed from: b  reason: collision with root package name */
    private final List f559b = new ArrayList();

    public e(long j) {
        this.f558a = j;
    }

    private byte[] a(int i) {
        for (d dVar : this.f559b) {
            if (((Integer) dVar.f556a).intValue() == i) {
                return ((f) dVar.f557b).a();
            }
        }
        return null;
    }

    private void b(int i) {
        Iterator it2 = this.f559b.iterator();
        while (it2.hasNext()) {
            if (((Integer) ((d) it2.next()).f556a).intValue() == i) {
                it2.remove();
            }
        }
    }

    public long a() {
        return this.f558a + c();
    }

    public void a(int i, byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 8 + 4];
        ByteBuffer order = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
        order.putLong(bArr2.length - 8).putInt(i);
        order.put(bArr);
        d dVar = new d(Integer.valueOf(i), new f(bArr2));
        ListIterator listIterator = this.f559b.listIterator();
        while (listIterator.hasNext()) {
            if (((Integer) ((d) listIterator.next()).f556a).intValue() == i) {
                listIterator.set(dVar);
                return;
            }
        }
        this.f559b.add(dVar);
    }

    public void a(byte[] bArr) {
        if (bArr == null) {
            b(987894612);
        } else {
            a(987894612, bArr);
        }
    }

    public long b() {
        return this.f558a;
    }

    public long c() {
        long j = 32;
        for (d dVar : this.f559b) {
            j += ((f) dVar.f557b).f560a.length;
        }
        return j;
    }

    public byte[] d() {
        return a(987894612);
    }

    public ByteBuffer[] e() {
        ByteBuffer[] byteBufferArr = new ByteBuffer[this.f559b.size() + 2];
        long c = c() - 8;
        byteBufferArr[0] = (ByteBuffer) ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(c).flip();
        int i = 1;
        for (d dVar : this.f559b) {
            i++;
            byteBufferArr[i] = ByteBuffer.wrap(((f) dVar.f557b).f560a);
        }
        byteBufferArr[i] = (ByteBuffer) ByteBuffer.allocate(24).order(ByteOrder.LITTLE_ENDIAN).putLong(c).putLong(2334950737559900225L).putLong(3617552046287187010L).flip();
        return byteBufferArr;
    }

    /* renamed from: f */
    public e clone() {
        e eVar = new e(this.f558a);
        for (d dVar : this.f559b) {
            eVar.f559b.add(new d(dVar.f556a, dVar.f557b));
        }
        return eVar;
    }
}
