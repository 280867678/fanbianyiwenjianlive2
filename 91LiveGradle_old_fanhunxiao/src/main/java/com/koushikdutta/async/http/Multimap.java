package com.koushikdutta.async.http;

import android.text.TextUtils;
import com.j256.ormlite.stmt.query.SimpleComparison;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p007b.p012b.p013a.p016c.AbstractC0683g;
import p007b.p012b.p013a.p016c.C0626a;
import p007b.p012b.p013a.p016c.C0681e;
import p007b.p012b.p013a.p016c.C0682f;

public class Multimap extends LinkedHashMap<String, List<String>> implements Iterable<AbstractC0683g> {

    /* renamed from: a */
    public static final AbstractC2139a f1574a = new C0681e();

    /* renamed from: b */
    public static final AbstractC2139a f1575b = new C0682f();

    /* renamed from: com.koushikdutta.async.http.Multimap$a */
    public interface AbstractC2139a {
        String decode(String str);
    }

    /* renamed from: a */
    public static Multimap m1970a(String str, String str2, String str3, boolean z, AbstractC2139a aVar) {
        Multimap multimap = new Multimap();
        if (str == null) {
            return multimap;
        }
        for (String str4 : str.split(str2)) {
            String[] split = str4.split(str3, 2);
            String trim = split[0].trim();
            if (!TextUtils.isEmpty(trim)) {
                String str5 = null;
                if (split.length > 1) {
                    str5 = split[1];
                }
                if (str5 != null && z && str5.endsWith("\"") && str5.startsWith("\"")) {
                    str5 = str5.substring(1, str5.length() - 1);
                }
                if (!(str5 == null || aVar == null)) {
                    trim = aVar.decode(trim);
                    str5 = aVar.decode(str5);
                }
                multimap.mo34572a(trim, str5);
            }
        }
        return multimap;
    }

    /* renamed from: a */
    public static Multimap m1971a(String str, String str2, boolean z, AbstractC2139a aVar) {
        return m1970a(str, str2, SimpleComparison.EQUAL_TO_OPERATION, z, aVar);
    }

    /* renamed from: c */
    public static Multimap m1972c(String str) {
        return m1971a(str, ";", true, null);
    }

    /* renamed from: d */
    public static Multimap m1973d(String str) {
        return m1971a(str, "&", false, f1575b);
    }

    /* renamed from: a */
    public List<String> mo34570a() {
        return new ArrayList();
    }

    /* renamed from: a */
    public List<String> mo34571a(String str) {
        List<String> list = (List) get(str);
        if (list != null) {
            return list;
        }
        List<String> a = mo34570a();
        put(str, a);
        return a;
    }

    /* renamed from: a */
    public void mo34572a(String str, String str2) {
        mo34571a(str).add(str2);
    }

    /* renamed from: b */
    public String mo34573b(String str) {
        List list = (List) get(str);
        if (list == null || list.size() == 0) {
            return null;
        }
        return (String) list.get(0);
    }

    /* renamed from: b */
    public void mo34574b(String str, String str2) {
        List<String> a = mo34570a();
        a.add(str2);
        put(str, a);
    }

    @Override // java.lang.Iterable
    public Iterator<AbstractC0683g> iterator() {
        ArrayList arrayList = new ArrayList();
        for (String str : keySet()) {
            for (String str2 : (List) get(str)) {
                arrayList.add(new C0626a(str, str2));
            }
        }
        return arrayList.iterator();
    }
}
