package com.huawei.updatesdk.service.p373c;

import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p363b.p367c.C3512b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.huawei.updatesdk.service.c.c */
/* loaded from: classes.dex */
public final class C3535c {

    /* renamed from: a */
    private static C3535c f16560a = new C3535c();

    /* renamed from: b */
    private static AbstractC3533a f16561b = new AbstractC3533a() { // from class: com.huawei.updatesdk.service.c.c.1

        /* renamed from: a */
        private final List<AbstractC3534b> f16562a = new ArrayList();

        @Override // com.huawei.updatesdk.service.p373c.AbstractC3533a
        /* renamed from: a */
        public void mo7526a(int i, C3512b bVar) {
            synchronized (this.f16562a) {
                for (AbstractC3534b bVar2 : this.f16562a) {
                    bVar2.mo7441a(i, bVar);
                }
            }
        }

        @Override // com.huawei.updatesdk.service.p373c.AbstractC3533a
        /* renamed from: a */
        public void mo7525a(AbstractC3534b bVar) {
            String str;
            String str2;
            synchronized (this.f16562a) {
                if (bVar != null) {
                    if (!this.f16562a.contains(bVar)) {
                        try {
                            this.f16562a.add(bVar);
                        } catch (ClassCastException unused) {
                            str = "InstallObserverManager";
                            str2 = "registerObserver ClassCastException";
                            C3484a.m7777d(str, str2);
                        } catch (IllegalArgumentException unused2) {
                            str = "InstallObserverManager";
                            str2 = "registerObserver IllegalArgumentException";
                            C3484a.m7777d(str, str2);
                        } catch (UnsupportedOperationException unused3) {
                            str = "InstallObserverManager";
                            str2 = "registerObserver UnsupportedOperationException";
                            C3484a.m7777d(str, str2);
                        }
                    }
                }
            }
        }

        @Override // com.huawei.updatesdk.service.p373c.AbstractC3533a
        /* renamed from: b */
        public void mo7524b(AbstractC3534b bVar) {
            synchronized (this.f16562a) {
                try {
                    this.f16562a.remove(bVar);
                } catch (UnsupportedOperationException unused) {
                    C3484a.m7777d("InstallObserverManager", "unRegisterObserver UnsupportedOperationException");
                }
            }
        }
    };

    private C3535c() {
    }

    /* renamed from: a */
    public static C3535c m7531a() {
        return f16560a;
    }

    /* renamed from: b */
    public static AbstractC3533a m7529b() {
        return f16561b;
    }

    /* renamed from: a */
    public void m7530a(C3512b bVar) {
        f16561b.mo7526a(0, bVar);
    }

    /* renamed from: b */
    public void m7528b(C3512b bVar) {
        f16561b.mo7526a(1, bVar);
    }

    /* renamed from: c */
    public void m7527c(C3512b bVar) {
        f16561b.mo7526a(2, bVar);
    }
}
