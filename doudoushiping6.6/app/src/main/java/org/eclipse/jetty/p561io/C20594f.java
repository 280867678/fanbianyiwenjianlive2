package org.eclipse.jetty.p561io;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.util.StringMap;

/* renamed from: org.eclipse.jetty.io.f */
/* loaded from: classes.dex */
public class C20594f {

    /* renamed from: a */
    private final HashMap f63973a = new HashMap();

    /* renamed from: b */
    private final StringMap f63974b = new StringMap(true);

    /* renamed from: c */
    private final ArrayList f63975c = new ArrayList();

    /* renamed from: a */
    public C20595a m5431a(String str, int i) {
        C20595a aVar = new C20595a(str, i);
        this.f63973a.put(aVar, aVar);
        this.f63974b.put(str, (Object) aVar);
        while (i - this.f63975c.size() >= 0) {
            this.f63975c.add(null);
        }
        if (this.f63975c.get(i) == null) {
            this.f63975c.add(i, aVar);
        }
        return aVar;
    }

    /* renamed from: b */
    public C20595a m5428b(int i) {
        if (i < 0 || i >= this.f63975c.size()) {
            return null;
        }
        return (C20595a) this.f63975c.get(i);
    }

    /* renamed from: a */
    public C20595a m5430a(AbstractC20592e eVar) {
        return (C20595a) this.f63973a.get(eVar);
    }

    /* renamed from: a */
    public C20595a m5432a(String str) {
        return (C20595a) this.f63974b.get(str);
    }

    /* renamed from: b */
    public AbstractC20592e m5426b(AbstractC20592e eVar) {
        if (eVar instanceof C20595a) {
            return eVar;
        }
        C20595a a = m5430a(eVar);
        return a == null ? eVar instanceof AbstractC20592e.AbstractC20593a ? eVar : new C20599j.C20600a(eVar.mo5463a(), 0, eVar.mo5441o(), 0) : a;
    }

    /* renamed from: a */
    public C20595a m5429a(byte[] bArr, int i, int i2) {
        Map.Entry bestEntry = this.f63974b.getBestEntry(bArr, i, i2);
        if (bestEntry != null) {
            return (C20595a) bestEntry.getValue();
        }
        return null;
    }

    /* renamed from: b */
    public AbstractC20592e m5427b(String str) {
        C20595a a = m5432a(str);
        return a == null ? new C20595a(str, -1) : a;
    }

    /* renamed from: c */
    public String m5424c(AbstractC20592e eVar) {
        return m5426b(eVar).toString();
    }

    /* renamed from: c */
    public int m5425c(String str) {
        C20595a aVar = (C20595a) this.f63974b.get(str);
        if (aVar == null) {
            return -1;
        }
        return aVar.m5422C();
    }

    /* renamed from: d */
    public int m5423d(AbstractC20592e eVar) {
        if (eVar instanceof C20595a) {
            return ((C20595a) eVar).m5422C();
        }
        AbstractC20592e b = m5426b(eVar);
        if (b == null || !(b instanceof C20595a)) {
            return -1;
        }
        return ((C20595a) b).m5422C();
    }

    /* renamed from: org.eclipse.jetty.io.f$a */
    /* loaded from: classes.dex */
    public static class C20595a extends C20599j.C20600a {

        /* renamed from: w */
        private final int f63976w;

        /* renamed from: x */
        private HashMap f63977x = null;

        public C20595a(String str, int i) {
            super(str);
            this.f63976w = i;
        }

        /* renamed from: C */
        public int m5422C() {
            return this.f63976w;
        }

        /* renamed from: a */
        public C20595a m5421a(Object obj) {
            HashMap hashMap = this.f63977x;
            if (hashMap == null) {
                return null;
            }
            return (C20595a) hashMap.get(obj);
        }

        /* renamed from: a */
        public void m5420a(Object obj, C20595a aVar) {
            if (this.f63977x == null) {
                this.f63977x = new HashMap();
            }
            this.f63977x.put(obj, aVar);
        }
    }

    public String toString() {
        return "CACHE[bufferMap=" + this.f63973a + ",stringMap=" + this.f63974b + ",index=" + this.f63975c + "]";
    }
}
