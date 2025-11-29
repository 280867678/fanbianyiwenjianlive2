package org.greenrobot.eventbus.util;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* renamed from: org.greenrobot.eventbus.util.d */
/* loaded from: classes.dex */
public class C21125d {

    /* renamed from: a */
    public final Map<Class<? extends Throwable>, Integer> f65613a = new HashMap();

    /* renamed from: a */
    public Integer m2791a(Throwable th) {
        Throwable th2 = th;
        int i = 20;
        do {
            Integer b = m2790b(th2);
            if (b == null) {
                th2 = th2.getCause();
                i--;
                if (i <= 0 || th2 == th) {
                    break;
                }
            } else {
                return b;
            }
        } while (th2 != null);
        Log.d("EventBus", "No specific message resource ID found for " + th);
        return null;
    }

    /* renamed from: b */
    protected Integer m2790b(Throwable th) {
        Class<?> cls = th.getClass();
        Integer num = this.f65613a.get(cls);
        if (num == null) {
            Class<? extends Throwable> cls2 = null;
            for (Map.Entry<Class<? extends Throwable>, Integer> entry : this.f65613a.entrySet()) {
                Class<? extends Throwable> key = entry.getKey();
                if (key.isAssignableFrom(cls) && (cls2 == null || cls2.isAssignableFrom(key))) {
                    num = entry.getValue();
                    cls2 = key;
                }
            }
        }
        return num;
    }

    /* renamed from: a */
    public C21125d m2792a(Class<? extends Throwable> cls, int i) {
        this.f65613a.put(cls, Integer.valueOf(i));
        return this;
    }
}
