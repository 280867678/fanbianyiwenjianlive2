package com.koushikdutta.async.http;

import android.text.TextUtils;
import b.b.a.c.e;
import b.b.a.c.f;
import b.b.a.c.g;
import com.j256.ormlite.stmt.query.SimpleComparison;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes3.dex */
public class Multimap extends LinkedHashMap<String, List<String>> implements Iterable<g> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f548a = new e();

    /* renamed from: b  reason: collision with root package name */
    public static final a f549b = new f();

    /* loaded from: classes3.dex */
    public interface a {
        String decode(String str);
    }

    public static Multimap a(String str, String str2, String str3, boolean z, a aVar) {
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
                multimap.a(trim, str5);
            }
        }
        return multimap;
    }

    public static Multimap a(String str, String str2, boolean z, a aVar) {
        return a(str, str2, SimpleComparison.EQUAL_TO_OPERATION, z, aVar);
    }

    public static Multimap c(String str) {
        return a(str, ";", true, null);
    }

    public static Multimap d(String str) {
        return a(str, "&", false, f549b);
    }

    public List<String> a() {
        return new ArrayList();
    }

    public List<String> a(String str) {
        List<String> list = get(str);
        if (list != null) {
            return list;
        }
        List<String> a2 = a();
        put(str, a2);
        return a2;
    }

    public void a(String str, String str2) {
        a(str).add(str2);
    }

    public String b(String str) {
        List<String> list = get(str);
        if (list == null || list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    public void b(String str, String str2) {
        List<String> a2 = a();
        a2.add(str2);
        put(str, a2);
    }

    @Override // java.lang.Iterable
    public Iterator<g> iterator() {
        ArrayList arrayList = new ArrayList();
        for (String str : keySet()) {
            for (String str2 : (List) get(str)) {
                arrayList.add(new b.b.a.c.a(str, str2));
            }
        }
        return arrayList.iterator();
    }
}
