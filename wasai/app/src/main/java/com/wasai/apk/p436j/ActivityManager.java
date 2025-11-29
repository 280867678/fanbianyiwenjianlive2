package com.wasai.apk.p436j;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.wasai.apk.j.a */
/* loaded from: classes2.dex */
public class ActivityManager {

    /* renamed from: b */
    private static ActivityManager f23036b;

    /* renamed from: a */
    private List<WeakReference<Activity>> f23037a = new ArrayList();

    private ActivityManager() {
    }

    /* renamed from: a */
    public static synchronized ActivityManager m3927a() {
        ActivityManager aVar;
        synchronized (ActivityManager.class) {
            if (f23036b == null) {
                f23036b = new ActivityManager();
            }
            aVar = f23036b;
        }
        return aVar;
    }

    /* renamed from: a */
    public void m3926a(Activity activity) {
        List<WeakReference<Activity>> list = this.f23037a;
        if (list != null && activity != null) {
            list.add(new WeakReference<>(activity));
        }
    }

    /* renamed from: b */
    public void m3925b(Activity activity) {
        List<WeakReference<Activity>> list = this.f23037a;
        if (list != null && activity != null) {
            Iterator<WeakReference<Activity>> it2 = list.iterator();
            while (it2.hasNext()) {
                WeakReference<Activity> next = it2.next();
                Activity activity2 = null;
                if (next == null || (activity2 = next.get()) == null) {
                    if (next != null && activity2 == null) {
                        it2.remove();
                    }
                } else if (activity2 == activity) {
                    it2.remove();
                }
            }
        }
    }
}
