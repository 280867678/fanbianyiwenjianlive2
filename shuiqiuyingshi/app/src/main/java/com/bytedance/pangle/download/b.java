package com.bytedance.pangle.download;

import android.app.Activity;
import com.bytedance.pangle.Zeus;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private static volatile b f905b;

    /* renamed from: a  reason: collision with root package name */
    public final List<String> f906a = new CopyOnWriteArrayList();

    public b() {
        Zeus.getAppApplication().registerActivityLifecycleCallbacks(new com.bytedance.pangle.a() { // from class: com.bytedance.pangle.download.b.1
            @Override // com.bytedance.pangle.a, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Iterator it = b.this.f906a.iterator();
                while (it.hasNext()) {
                    it.next();
                    c.a();
                }
            }
        });
    }

    public static b a() {
        if (f905b == null) {
            synchronized (b.class) {
                if (f905b == null) {
                    f905b = new b();
                }
            }
        }
        return f905b;
    }
}
