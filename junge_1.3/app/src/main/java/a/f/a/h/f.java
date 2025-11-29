package a.f.a.h;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public List<d> f679a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f680b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f681c;

    /* renamed from: d  reason: collision with root package name */
    public List<d> f682d;

    /* renamed from: e  reason: collision with root package name */
    public List<d> f683e;

    /* renamed from: f  reason: collision with root package name */
    public HashSet<d> f684f;

    /* renamed from: g  reason: collision with root package name */
    public HashSet<d> f685g;
    public List<d> h;
    public List<d> i;

    public f(List<d> list) {
        this.f680b = false;
        this.f681c = new int[]{-1, -1};
        this.f682d = new ArrayList();
        this.f683e = new ArrayList();
        this.f684f = new HashSet<>();
        this.f685g = new HashSet<>();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.f679a = list;
    }

    public f(List<d> list, boolean z) {
        this.f680b = false;
        this.f681c = new int[]{-1, -1};
        this.f682d = new ArrayList();
        this.f683e = new ArrayList();
        this.f684f = new HashSet<>();
        this.f685g = new HashSet<>();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.f679a = list;
        this.f680b = z;
    }

    public void a(d dVar, int i) {
        HashSet<d> hashSet;
        if (i == 0) {
            hashSet = this.f684f;
        } else if (i == 1) {
            hashSet = this.f685g;
        } else {
            return;
        }
        hashSet.add(dVar);
    }

    public final void b(ArrayList<d> arrayList, d dVar) {
        d dVar2;
        if (!dVar.c0) {
            arrayList.add(dVar);
            dVar.c0 = true;
            if (!dVar.q()) {
                if (dVar instanceof h) {
                    h hVar = (h) dVar;
                    int i = hVar.j0;
                    for (int i2 = 0; i2 < i; i2++) {
                        b(arrayList, hVar.i0[i2]);
                    }
                }
                int length = dVar.A.length;
                for (int i3 = 0; i3 < length; i3++) {
                    c cVar = dVar.A[i3].f653d;
                    if (!(cVar == null || (dVar2 = cVar.f651b) == dVar.D)) {
                        b(arrayList, dVar2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(a.f.a.h.d r7) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.a.h.f.c(a.f.a.h.d):void");
    }
}
