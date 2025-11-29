package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: k7  reason: default package */
/* loaded from: classes.dex */
public class k7 implements Cloneable {
    private final long a;
    private final List b = new ArrayList();

    public k7(long j) {
        this.a = j;
    }

    private byte[] a(int i) {
        for (j7 j7Var : this.b) {
            if (((Integer) j7Var.a).intValue() == i) {
                return ((l7) j7Var.b).a();
            }
        }
        return null;
    }

    public void a(int i, byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 8 + 4];
        ByteBuffer order = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
        order.putLong(bArr2.length - 8).putInt(i);
        order.put(bArr);
        j7 j7Var = new j7(Integer.valueOf(i), new l7(bArr2));
        ListIterator listIterator = this.b.listIterator();
        while (listIterator.hasNext()) {
            if (((Integer) ((j7) listIterator.next()).a).intValue() == i) {
                listIterator.set(j7Var);
                return;
            }
        }
        this.b.add(j7Var);
    }

    public byte[] a() {
        return a(987894612);
    }

    /* renamed from: b */
    public k7 clone() {
        k7 k7Var = new k7(this.a);
        for (j7 j7Var : this.b) {
            k7Var.b.add(new j7(j7Var.a, j7Var.b));
        }
        return k7Var;
    }
}
