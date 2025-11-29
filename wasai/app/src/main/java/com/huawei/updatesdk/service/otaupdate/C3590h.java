package com.huawei.updatesdk.service.otaupdate;

import com.huawei.updatesdk.p353a.p363b.p368d.p369a.AbstractC3514a;
import com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3517c;
import com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3518d;
import com.huawei.updatesdk.service.p371b.p372a.C3527a;
import com.huawei.updatesdk.service.p371b.p372a.C3529b;
import com.huawei.updatesdk.service.p371b.p372a.C3532c;
import com.huawei.updatesdk.service.p375e.p376a.C3550b;
import java.util.List;

/* renamed from: com.huawei.updatesdk.service.otaupdate.h */
/* loaded from: classes.dex */
public class C3590h {

    /* renamed from: a */
    private static String f16682a = "com.huawei.appmarket";

    /* renamed from: b */
    private static AbstractC3584d f16683b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.huawei.updatesdk.service.otaupdate.h$a */
    /* loaded from: classes.dex */
    public static class C3592a implements AbstractC3514a {
        private C3592a() {
        }

        @Override // com.huawei.updatesdk.p353a.p363b.p368d.p369a.AbstractC3514a
        /* renamed from: a */
        public void mo7349a(C3517c cVar, C3518d dVar) {
        }

        @Override // com.huawei.updatesdk.p353a.p363b.p368d.p369a.AbstractC3514a
        /* renamed from: b */
        public void mo7348b(C3517c cVar, C3518d dVar) {
            if (dVar instanceof C3532c) {
                C3532c cVar2 = (C3532c) dVar;
                if (dVar.m7634b() == 0 && dVar.m7631d() == 0) {
                    if ((cVar2.f16558a != null && cVar2.f16558a.size() != 0) || (cVar2.f16559b != null && cVar2.f16559b.size() != 0)) {
                        C3527a b = C3590h.m7350b(cVar2.f16558a);
                        if (C3590h.f16683b != null) {
                            C3590h.f16683b.mo7374a(b);
                        }
                    } else if (C3590h.f16683b != null) {
                        C3590h.f16683b.mo7373b(dVar.m7634b());
                    }
                } else if (C3590h.f16683b != null) {
                    C3590h.f16683b.mo7375a(dVar.m7634b());
                }
            } else if (C3590h.f16683b != null) {
                C3590h.f16683b.mo7373b(dVar.m7634b());
            }
        }
    }

    /* renamed from: a */
    public static void m7353a(AbstractC3584d dVar) {
        f16683b = dVar;
    }

    /* renamed from: a */
    public static void m7352a(String str) {
        f16682a = str;
        C3550b.m7477a(C3529b.m7544e(f16682a), new C3592a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static C3527a m7350b(List<C3527a> list) {
        if (list == null) {
            return null;
        }
        for (C3527a aVar : list) {
            String str = f16682a;
            if (str != null && str.equals(aVar.m7576g())) {
                return aVar;
            }
        }
        return null;
    }
}
