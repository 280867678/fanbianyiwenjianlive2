package com.xiaomi.push;

import android.util.Pair;
import com.alipay.sdk.util.C2794j;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.xiaomi.push.dw */
/* loaded from: classes3.dex */
public class C16910dw {

    /* renamed from: a */
    private static Vector<Pair<String, Long>> f53110a = new Vector<>();

    /* renamed from: b */
    private static ConcurrentHashMap<String, Long> f53111b = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static String m20749a() {
        StringBuilder sb = new StringBuilder();
        synchronized (f53110a) {
            for (int i = 0; i < f53110a.size(); i++) {
                Pair<String, Long> elementAt = f53110a.elementAt(i);
                sb.append((String) elementAt.first);
                sb.append(C16737c.f52579I);
                sb.append(elementAt.second);
                if (i < f53110a.size() - 1) {
                    sb.append(C2794j.f5764b);
                }
            }
            f53110a.clear();
        }
        return sb.toString();
    }
}
