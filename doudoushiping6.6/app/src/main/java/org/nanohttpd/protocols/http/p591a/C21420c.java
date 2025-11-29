package org.nanohttpd.protocols.http.p591a;

import com.alipay.sdk.util.C2794j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.nanohttpd.protocols.http.response.Response;

/* renamed from: org.nanohttpd.protocols.http.a.c */
/* loaded from: classes.dex */
public class C21420c implements Iterable<String> {

    /* renamed from: a */
    private final HashMap<String, String> f66195a = new HashMap<>();

    /* renamed from: b */
    private final ArrayList<C21419b> f66196b = new ArrayList<>();

    public C21420c(Map<String, String> map) {
        String str = map.get("cookie");
        if (str != null) {
            for (String str2 : str.split(C2794j.f5764b)) {
                String[] split = str2.trim().split("=");
                if (split.length == 2) {
                    this.f66195a.put(split[0], split[1]);
                }
            }
        }
    }

    /* renamed from: a */
    public void m1604a(String str) {
        m1603a(str, "-delete-", -30);
    }

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return this.f66195a.keySet().iterator();
    }

    /* renamed from: b */
    public String m1600b(String str) {
        return this.f66195a.get(str);
    }

    /* renamed from: a */
    public void m1602a(C21419b bVar) {
        this.f66196b.add(bVar);
    }

    /* renamed from: a */
    public void m1603a(String str, String str2, int i) {
        this.f66196b.add(new C21419b(str, str2, C21419b.m1605a(i)));
    }

    /* renamed from: a */
    public void m1601a(Response response) {
        Iterator<C21419b> it2 = this.f66196b.iterator();
        while (it2.hasNext()) {
            response.m1555a(it2.next().m1606a());
        }
    }
}
