package com.liulishuo.filedownloader.h0;

import com.liulishuo.filedownloader.j0.c;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.h;
import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: RedirectHandler.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final int f7861a = 10;

    /* renamed from: b  reason: collision with root package name */
    private static final int f7862b = 307;

    /* renamed from: c  reason: collision with root package name */
    private static final int f7863c = 308;

    public static b a(Map<String, List<String>> map, b bVar, List<String> list) throws IOException, IllegalAccessException {
        int d2 = bVar.d();
        String a2 = bVar.a(HttpHeaders.HEAD_KEY_LOCATION);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (a(d2)) {
            if (a2 != null) {
                if (e.f7971a) {
                    e.a(d.class, "redirect to %s with %d, %s", a2, Integer.valueOf(d2), arrayList);
                }
                bVar.e();
                bVar = a(map, a2);
                arrayList.add(a2);
                bVar.b();
                d2 = bVar.d();
                a2 = bVar.a(HttpHeaders.HEAD_KEY_LOCATION);
                i++;
                if (i >= 10) {
                    throw new IllegalAccessException(h.a("redirect too many times! %s", arrayList));
                }
            } else {
                throw new IllegalAccessException(h.a("receive %d (redirect) but the location is null with response [%s]", Integer.valueOf(d2), bVar.c()));
            }
        }
        if (list != null) {
            list.addAll(arrayList);
        }
        return bVar;
    }

    private static boolean a(int i) {
        return i == 301 || i == 302 || i == 303 || i == 300 || i == 307 || i == 308;
    }

    private static b a(Map<String, List<String>> map, String str) throws IOException {
        b a2 = c.i().a(str);
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (value != null) {
                for (String str2 : value) {
                    a2.a(key, str2);
                }
            }
        }
        return a2;
    }
}
