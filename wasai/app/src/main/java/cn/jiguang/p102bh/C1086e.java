package cn.jiguang.p102bh;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* renamed from: cn.jiguang.bh.e */
/* loaded from: classes.dex */
public class C1086e implements Cloneable {

    /* renamed from: d */
    private static AbstractC1090i[] f5754d = new AbstractC1090i[0];

    /* renamed from: e */
    private static C1089h[] f5755e = new C1089h[0];

    /* renamed from: a */
    private C1085d f5756a;

    /* renamed from: b */
    private List[] f5757b;

    /* renamed from: c */
    private int f5758c;

    public C1086e() {
        this(new C1085d());
    }

    C1086e(C1083b bVar) {
        this(new C1085d(bVar));
        for (int i = 0; i < 4; i++) {
            try {
                int c = this.f5756a.m20099c(i);
                if (c > 0) {
                    this.f5757b[i] = new ArrayList(c);
                }
                for (int i2 = 0; i2 < c; i2++) {
                    this.f5757b[i].add(AbstractC1090i.m20047a(bVar, i));
                }
            } catch (IOException e) {
                throw e;
            }
        }
        this.f5758c = bVar.m20128a();
    }

    private C1086e(C1085d dVar) {
        this.f5757b = new List[4];
        this.f5756a = dVar;
    }

    public C1086e(byte[] bArr) {
        this(new C1083b(bArr));
    }

    /* renamed from: a */
    private int m20093a(C1084c cVar, int i, C1080a aVar, int i2) {
        int size = this.f5757b[i].size();
        int a = cVar.m20116a();
        AbstractC1090i iVar = null;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC1090i iVar2 = (AbstractC1090i) this.f5757b[i].get(i5);
            if (i == 3) {
                i3++;
            } else {
                if (iVar != null && !m20090a(iVar2, iVar)) {
                    a = cVar.m20116a();
                    i4 = i5;
                }
                iVar2.m20046a(cVar, i, aVar);
                if (cVar.m20116a() > i2) {
                    cVar.m20115a(a);
                    return (size - i4) + i3;
                }
                iVar = iVar2;
            }
        }
        return i3;
    }

    /* renamed from: a */
    public static C1086e m20092a(AbstractC1090i iVar) {
        C1086e eVar = new C1086e();
        eVar.m20091a(iVar, 0);
        return eVar;
    }

    /* renamed from: a */
    private boolean m20094a(C1084c cVar, int i) {
        if (i < 12) {
            return false;
        }
        cVar.m20116a();
        this.f5756a.m20103a(cVar);
        C1080a aVar = new C1080a();
        this.f5756a.m20100c();
        for (int i2 = 0; i2 < 4; i2++) {
            if (this.f5757b[i2] != null) {
                m20093a(cVar, i2, aVar, i);
            }
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m20090a(AbstractC1090i iVar, AbstractC1090i iVar2) {
        return iVar.m20035f() == iVar2.m20035f() && iVar.m20034g() == iVar2.m20034g() && iVar.m20037d().equals(iVar2.m20037d());
    }

    /* renamed from: a */
    public AbstractC1090i m20096a() {
        List list = this.f5757b[0];
        if (list == null || list.size() == 0) {
            return null;
        }
        return (AbstractC1090i) list.get(0);
    }

    /* renamed from: a */
    public void m20091a(AbstractC1090i iVar, int i) {
        List[] listArr = this.f5757b;
        if (listArr[i] == null) {
            listArr[i] = new LinkedList();
        }
        this.f5756a.m20101b(i);
        this.f5757b[i].add(iVar);
    }

    /* renamed from: a */
    public AbstractC1090i[] m20095a(int i) {
        List[] listArr = this.f5757b;
        if (listArr[i] == null) {
            return f5754d;
        }
        List list = listArr[i];
        return (AbstractC1090i[]) list.toArray(new AbstractC1090i[list.size()]);
    }

    /* renamed from: b */
    public C1089h[] m20089b(int i) {
        if (this.f5757b[i] == null) {
            return f5755e;
        }
        LinkedList linkedList = new LinkedList();
        AbstractC1090i[] a = m20095a(i);
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < a.length; i2++) {
            C1088g d = a[i2].m20037d();
            boolean z = true;
            if (hashSet.contains(d)) {
                int size = linkedList.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    C1089h hVar = (C1089h) linkedList.get(size);
                    if (hVar.m20053c() == a[i2].m20035f() && hVar.m20052d() == a[i2].m20034g() && hVar.m20055b().equals(d)) {
                        hVar.m20058a(a[i2]);
                        z = false;
                        break;
                    }
                    size--;
                }
            }
            if (z) {
                linkedList.add(new C1089h(a[i2]));
                hashSet.add(d);
            }
        }
        return (C1089h[]) linkedList.toArray(new C1089h[linkedList.size()]);
    }

    /* renamed from: c */
    public byte[] m20088c(int i) {
        C1084c cVar = new C1084c();
        m20094a(cVar, i);
        this.f5758c = cVar.m20116a();
        return cVar.m20109b();
    }

    public Object clone() {
        C1086e eVar = new C1086e();
        int i = 0;
        while (true) {
            List[] listArr = this.f5757b;
            if (i < listArr.length) {
                if (listArr[i] != null) {
                    eVar.f5757b[i] = new LinkedList(listArr[i]);
                }
                i++;
            } else {
                eVar.f5756a = (C1085d) this.f5756a.clone();
                eVar.f5758c = this.f5758c;
                return eVar;
            }
        }
    }
}
