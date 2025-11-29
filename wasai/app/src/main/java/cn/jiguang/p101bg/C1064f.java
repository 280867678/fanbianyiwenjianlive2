package cn.jiguang.p101bg;

import cn.jiguang.p097bc.C1037c;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: cn.jiguang.bg.f */
/* loaded from: classes.dex */
public class C1064f {

    /* renamed from: a */
    private LinkedHashSet<C1065g> f5669a = new LinkedHashSet<>();

    /* renamed from: b */
    private LinkedHashSet<C1065g> f5670b = new LinkedHashSet<>();

    /* renamed from: c */
    private List<Boolean> f5671c = new ArrayList();

    /* renamed from: a */
    private C1065g m20196a(boolean z, boolean z2) {
        LinkedHashSet<C1065g> linkedHashSet = z ? this.f5670b : this.f5669a;
        LinkedHashSet<C1065g> linkedHashSet2 = z2 ? null : z ? this.f5669a : this.f5670b;
        return (C1065g) ((linkedHashSet2 == null || linkedHashSet2.isEmpty() || (linkedHashSet != null && !linkedHashSet.isEmpty() && !m20197a(z))) ? m20198a(linkedHashSet) : m20198a(linkedHashSet2));
    }

    /* renamed from: a */
    private static <T> T m20198a(Collection<T> collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        Iterator<T> it2 = collection.iterator();
        if (!it2.hasNext()) {
            return null;
        }
        T next = it2.next();
        collection.remove(next);
        return next;
    }

    /* renamed from: a */
    private boolean m20197a(boolean z) {
        if (this.f5671c.size() < 2) {
            return false;
        }
        for (int size = this.f5671c.size() - 1; size >= this.f5671c.size() - 2; size--) {
            if (this.f5671c.get(size).booleanValue() != z) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public C1065g m20200a(int i) {
        C1065g gVar;
        C1037c.m20344c("IpPool", "current ipv4List=" + this.f5669a + " ipv6List=" + this.f5670b);
        switch (i) {
            case 0:
                gVar = m20196a(false, false);
                break;
            case 1:
                gVar = m20196a(false, true);
                break;
            case 2:
                gVar = m20196a(true, true);
                break;
            case 3:
                gVar = m20196a(true, false);
                break;
            default:
                gVar = null;
                break;
        }
        C1037c.m20344c("IpPool", "get ipPort=" + gVar);
        if (gVar != null) {
            if (gVar.f5674c instanceof Inet4Address) {
                this.f5671c.add(false);
            } else if (gVar.f5674c instanceof Inet6Address) {
                this.f5671c.add(true);
            }
        }
        return gVar;
    }

    /* renamed from: a */
    public void m20201a() {
        try {
            this.f5669a.clear();
            this.f5670b.clear();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public boolean m20199a(C1065g gVar) {
        LinkedHashSet<C1065g> linkedHashSet;
        if (gVar == null || !gVar.m20195a()) {
            return false;
        }
        if (gVar.f5674c instanceof Inet4Address) {
            linkedHashSet = this.f5669a;
        } else if (!(gVar.f5674c instanceof Inet6Address)) {
            return false;
        } else {
            linkedHashSet = this.f5670b;
        }
        return linkedHashSet.add(gVar);
    }
}
