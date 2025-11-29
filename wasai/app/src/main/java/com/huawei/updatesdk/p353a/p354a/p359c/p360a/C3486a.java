package com.huawei.updatesdk.p353a.p354a.p359c.p360a;

import android.content.Context;
import com.huawei.updatesdk.p353a.p354a.p359c.C3501e;
import com.huawei.updatesdk.p353a.p363b.p368d.p369a.AbstractC3515b;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: com.huawei.updatesdk.a.a.c.a.a */
/* loaded from: classes.dex */
public class C3486a extends AbstractC3515b {

    /* renamed from: a */
    private String f16407a;

    /* renamed from: b */
    private int f16408b;

    /* renamed from: c */
    private String f16409c;

    /* renamed from: d */
    private String f16410d;

    /* renamed from: com.huawei.updatesdk.a.a.c.a.a$a */
    /* loaded from: classes.dex */
    public static class C3488a {

        /* renamed from: a */
        private final Context f16411a;

        /* renamed from: b */
        private boolean f16412b;

        /* renamed from: c */
        private Set<String> f16413c;

        /* renamed from: d */
        private String[] f16414d;

        /* renamed from: e */
        private boolean f16415e;

        public C3488a(Context context) {
            this.f16411a = context;
        }

        /* renamed from: b */
        private String m7768b() {
            List arrayList = new ArrayList(C3489b.m7757c(this.f16411a));
            Set<String> set = this.f16413c;
            if (set != null) {
                for (String str : set) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
            if (this.f16415e) {
                arrayList = C3489b.m7761a(arrayList, this.f16414d);
            }
            return C3501e.m7704a(arrayList, ",");
        }

        /* renamed from: a */
        public C3488a m7769a(boolean z) {
            this.f16412b = z;
            return this;
        }

        /* renamed from: a */
        public C3486a m7770a() {
            C3486a aVar = new C3486a();
            aVar.f16407a = C3501e.m7702a(C3489b.m7758c(), ",");
            aVar.f16408b = Integer.parseInt(C3489b.m7766a(this.f16411a));
            aVar.f16409c = m7768b();
            if (this.f16412b) {
                aVar.f16410d = C3489b.m7759b(this.f16411a);
            }
            return aVar;
        }
    }

    private C3486a() {
    }
}
