package com.xiaomi.push;

import android.util.Pair;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.xiaomi.push.eq */
/* loaded from: classes2.dex */
public class C6457eq {

    /* renamed from: a */
    private static Vector<Pair<String, Long>> f24455a = new Vector<>();

    /* renamed from: a */
    private static ConcurrentHashMap<String, Long> f24456a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static String m1994a() {
        StringBuilder sb = new StringBuilder();
        synchronized (f24455a) {
            for (int i = 0; i < f24455a.size(); i++) {
                Pair<String, Long> elementAt = f24455a.elementAt(i);
                sb.append((String) elementAt.first);
                sb.append(":");
                sb.append(elementAt.second);
                if (i < f24455a.size() - 1) {
                    sb.append(";");
                }
            }
            f24455a.clear();
        }
        return sb.toString();
    }
}
