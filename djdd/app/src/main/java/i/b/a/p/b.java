package i.b.a.p;

import i.b.a.l;

/* compiled from: SimpleSubscriberInfo.java */
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: d  reason: collision with root package name */
    private final e[] f12672d;

    public b(Class cls, boolean z, e[] eVarArr) {
        super(cls, null, z);
        this.f12672d = eVarArr;
    }

    @Override // i.b.a.p.c
    public synchronized l[] a() {
        l[] lVarArr;
        int length = this.f12672d.length;
        lVarArr = new l[length];
        for (int i2 = 0; i2 < length; i2++) {
            e eVar = this.f12672d[i2];
            lVarArr[i2] = a(eVar.f12673a, eVar.f12675c, eVar.f12674b, eVar.f12676d, eVar.f12677e);
        }
        return lVarArr;
    }
}
