package com.huawei.hms.p329g;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.UUID;

/* renamed from: com.huawei.hms.g.ai */
/* loaded from: classes.dex */
public class C3335ai {

    /* renamed from: b */
    private static C3335ai f15808b;

    /* renamed from: a */
    private Context f15809a;

    /* renamed from: com.huawei.hms.g.ai$a */
    /* loaded from: classes.dex */
    private static class C3336a extends AbstractC3337aj {

        /* renamed from: a */
        String f15810a;

        /* renamed from: b */
        String f15811b;

        public C3336a(String str, String str2) {
            this.f15810a = str;
            this.f15811b = str2;
        }

        @Override // com.huawei.hms.p329g.AbstractC3337aj
        /* renamed from: a */
        public String mo8693a() {
            return AbstractC3326a.m8751b(this.f15810a, this.f15811b);
        }

        @Override // com.huawei.hms.p329g.AbstractC3337aj
        /* renamed from: a */
        public String mo8690a(String str) {
            return C3355az.m8605a().m8603a(str);
        }

        @Override // com.huawei.hms.p329g.AbstractC3337aj
        /* renamed from: b */
        public String mo8689b() {
            return AbstractC3326a.m8752a(this.f15810a, this.f15811b);
        }

        @Override // com.huawei.hms.p329g.AbstractC3337aj
        /* renamed from: c */
        public String mo8686c() {
            return AbstractC3326a.m8749d(this.f15810a, this.f15811b);
        }

        @Override // com.huawei.hms.p329g.AbstractC3337aj
        /* renamed from: d */
        public int mo8684d() {
            int i = 0;
            int i2 = (AbstractC3326a.m8745h(this.f15810a, this.f15811b) ? 4 : 0) | 0;
            if (AbstractC3326a.m8746g(this.f15810a, this.f15811b)) {
                i = 2;
            }
            return i2 | i | (AbstractC3326a.m8743j(this.f15810a, this.f15811b) ? 1 : 0);
        }
    }

    /* renamed from: a */
    public static C3335ai m8702a() {
        C3335ai aiVar;
        synchronized (C3335ai.class) {
            if (f15808b == null) {
                f15808b = new C3335ai();
            }
            aiVar = f15808b;
        }
        return aiVar;
    }

    /* renamed from: a */
    public C3333ag m8700a(String str, String str2) {
        return new C3336a(str, str2).m8691a(this.f15809a);
    }

    /* renamed from: a */
    public String m8699a(boolean z) {
        if (!z) {
            return "";
        }
        String g = AbstractC3328ab.m8727g();
        if (TextUtils.isEmpty(g)) {
            g = C3397q.m8360b(this.f15809a, "global_v2", "uuid", "");
            if (TextUtils.isEmpty(g)) {
                g = UUID.randomUUID().toString().replace("-", "");
                C3397q.m8364a(this.f15809a, "global_v2", "uuid", g);
            }
            AbstractC3328ab.m8735a(g);
        }
        return g;
    }

    /* renamed from: a */
    public void m8701a(Context context) {
        if (this.f15809a == null) {
            this.f15809a = context;
        }
    }

    /* renamed from: b */
    public Pair<String, String> m8698b(String str, String str2) {
        if (!AbstractC3326a.m8747f(str, str2)) {
            return new Pair<>("", "");
        }
        String n = C3368bi.m8567a().m8563c().m8490n();
        String o = C3368bi.m8567a().m8563c().m8489o();
        if (!TextUtils.isEmpty(n) && !TextUtils.isEmpty(o)) {
            return new Pair<>(n, o);
        }
        Pair<String, String> c = C3338ak.m8678c(this.f15809a);
        C3368bi.m8567a().m8563c().m8493l((String) c.first);
        C3368bi.m8567a().m8563c().m8491m((String) c.second);
        return c;
    }

    /* renamed from: c */
    public String m8697c(String str, String str2) {
        return AbstractC3339al.m8675b(str, str2);
    }

    /* renamed from: d */
    public String m8696d(String str, String str2) {
        return AbstractC3339al.m8573a(this.f15809a, str, str2);
    }

    /* renamed from: e */
    public String m8695e(String str, String str2) {
        return AbstractC3339al.m8572b(this.f15809a, str, str2);
    }

    /* renamed from: f */
    public String m8694f(String str, String str2) {
        return AbstractC3339al.m8676a(str, str2);
    }
}
