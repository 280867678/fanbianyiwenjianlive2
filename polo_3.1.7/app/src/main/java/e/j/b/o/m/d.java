package e.j.b.o.m;

import java.util.ArrayList;
import java.util.List;

/* compiled from: ReedSolomonEncoder.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final a f11103a;

    /* renamed from: b  reason: collision with root package name */
    public final List<b> f11104b = new ArrayList();

    public d(a aVar) {
        this.f11103a = aVar;
        this.f11104b.add(new b(aVar, new int[]{1}));
    }

    public final b a(int i2) {
        if (i2 >= this.f11104b.size()) {
            List<b> list = this.f11104b;
            b bVar = list.get(list.size() - 1);
            for (int size = this.f11104b.size(); size <= i2; size++) {
                a aVar = this.f11103a;
                bVar = bVar.c(new b(aVar, new int[]{1, aVar.a((size - 1) + aVar.a())}));
                this.f11104b.add(bVar);
            }
        }
        return this.f11104b.get(i2);
    }

    public void a(int[] iArr, int i2) {
        if (i2 != 0) {
            int length = iArr.length - i2;
            if (length > 0) {
                b a2 = a(i2);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] a3 = new b(this.f11103a, iArr2).a(i2, 1).b(a2)[1].a();
                int length2 = i2 - a3.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    iArr[length + i3] = 0;
                }
                System.arraycopy(a3, 0, iArr, length + length2, a3.length);
                return;
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
