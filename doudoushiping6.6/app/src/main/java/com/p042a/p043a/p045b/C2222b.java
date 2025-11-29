package com.p042a.p043a.p045b;

import com.p042a.p043a.p044a.AbstractC2161u;
import com.p042a.p043a.p045b.C2223c;
import com.p042a.p043a.p046c.C2249f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.a.a.b.b */
/* loaded from: classes2.dex */
public final class C2222b {
    private C2222b() {
    }

    /* renamed from: a */
    public static <T> List<T> m68250a(Iterator<? extends T> it2) {
        ArrayList arrayList = new ArrayList();
        while (it2.hasNext()) {
            arrayList.add(it2.next());
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T, R> R[] m68249a(Iterator<? extends T> it2, AbstractC2161u<R[]> uVar) {
        List a = m68250a(it2);
        int size = a.size();
        C2221a.m68257a(size);
        Object[] array = a.toArray(C2221a.m68258a(size, new Object[0]));
        R[] b = uVar.mo67813b(size);
        System.arraycopy(array, 0, b, 0, size);
        return b;
    }

    /* renamed from: a */
    public static int[] m68252a(C2249f.AbstractC2251b bVar) {
        C2223c.C2226b bVar2 = new C2223c.C2226b();
        while (bVar.hasNext()) {
            bVar2.mo68241a(bVar.mo68056a());
        }
        return bVar2.m68219f();
    }

    /* renamed from: a */
    public static long[] m68251a(C2249f.AbstractC2252c cVar) {
        C2223c.C2228c cVar2 = new C2223c.C2228c();
        while (cVar.hasNext()) {
            cVar2.mo68234a(cVar.mo68005a());
        }
        return cVar2.m68219f();
    }

    /* renamed from: a */
    public static double[] m68253a(C2249f.AbstractC2250a aVar) {
        C2223c.C2224a aVar2 = new C2223c.C2224a();
        while (aVar.hasNext()) {
            aVar2.mo68247a(aVar.mo68125a());
        }
        return aVar2.m68219f();
    }
}
