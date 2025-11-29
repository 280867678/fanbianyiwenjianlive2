package com.huawei.hms.p304a.p305a;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.huawei.hms.a.a.a */
/* loaded from: classes.dex */
public final class SystemManager {

    /* renamed from: a */
    private static SystemManager f15306a = new SystemManager();

    /* renamed from: b */
    private static final Object f15307b = new Object();

    /* renamed from: c */
    private static SystemNotifier f15308c = new SystemNotifier() { // from class: com.huawei.hms.a.a.a.1

        /* renamed from: a */
        private final List<SystemObserver> f15309a = new ArrayList();

        @Override // com.huawei.hms.p304a.p305a.SystemNotifier
        /* renamed from: a */
        public void mo9398a(SystemObserver cVar) {
            if (cVar != null && !this.f15309a.contains(cVar)) {
                synchronized (SystemManager.f15307b) {
                    this.f15309a.add(cVar);
                }
            }
        }

        @Override // com.huawei.hms.p304a.p305a.SystemNotifier
        /* renamed from: a */
        public void mo9399a(Intent intent, String str) {
            synchronized (SystemManager.f15307b) {
                Iterator<SystemObserver> it2 = this.f15309a.iterator();
                while (it2.hasNext()) {
                    if (it2.next().mo9363a(intent, str)) {
                        it2.remove();
                    }
                }
            }
        }

        @Override // com.huawei.hms.p304a.p305a.SystemNotifier
        /* renamed from: a */
        public void mo9400a(int i) {
            synchronized (SystemManager.f15307b) {
                Iterator<SystemObserver> it2 = this.f15309a.iterator();
                while (it2.hasNext()) {
                    if (it2.next().mo9364a(i)) {
                        it2.remove();
                    }
                }
            }
        }
    };

    private SystemManager() {
    }

    /* renamed from: a */
    public static SystemManager m9404a() {
        return f15306a;
    }

    /* renamed from: b */
    public static SystemNotifier m9402b() {
        return f15308c;
    }

    /* renamed from: a */
    public void m9403a(Intent intent, String str) {
        f15308c.mo9399a(intent, str);
    }

    public void a(int i) {
        f15308c.mo9400a(i);
    }
}
