package com.huawei.hms.p329g;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: com.huawei.hms.g.aj */
/* loaded from: classes.dex */
public abstract class AbstractC3337aj {
    /* renamed from: a */
    private C3333ag m8692a(int i, Context context) {
        String str = "";
        if ((i & 4) != 0 && (i & 1) != 0) {
            return new C3333ag(EnumC3334ah.UDID, mo8690a(m8687b(context)));
        }
        if ((i & 1) != 0) {
            str = m8687b(context);
            if (!TextUtils.isEmpty(str)) {
                return new C3333ag(EnumC3334ah.SN, str);
            }
        }
        if ((i & 2) == 0) {
            return new C3333ag(EnumC3334ah.EMPTY, str);
        }
        return new C3333ag(EnumC3334ah.IMEI, m8685c(context));
    }

    /* renamed from: b */
    private C3333ag m8688b(int i, Context context) {
        String str = "";
        if (i != 0) {
            str = m8682f();
            if (!TextUtils.isEmpty(str)) {
                return new C3333ag(EnumC3334ah.UDID, str);
            }
        }
        if ((i & 2) != 0) {
            str = m8685c(context);
            if (!TextUtils.isEmpty(str)) {
                return new C3333ag(EnumC3334ah.IMEI, str);
            }
        }
        if ((i & 1) == 0) {
            return new C3333ag(EnumC3334ah.EMPTY, str);
        }
        return new C3333ag(EnumC3334ah.SN, m8687b(context));
    }

    /* renamed from: b */
    private String m8687b(Context context) {
        C3371bl c = C3368bi.m8567a().m8563c();
        if (TextUtils.isEmpty(c.m8510d())) {
            c.m8515a(C3338ak.m8679b(context));
        }
        return c.m8510d();
    }

    /* renamed from: c */
    private String m8685c(Context context) {
        C3371bl c = C3368bi.m8567a().m8563c();
        if (TextUtils.isEmpty(c.m8504g())) {
            c.m8509d(C3338ak.m8680a(context));
        }
        return c.m8504g();
    }

    /* renamed from: e */
    private boolean m8683e() {
        C3371bl c = C3368bi.m8567a().m8563c();
        if (TextUtils.isEmpty(c.m8506f())) {
            c.m8511c(C3338ak.m8579b());
        }
        return !TextUtils.isEmpty(c.m8506f());
    }

    /* renamed from: f */
    private String m8682f() {
        C3371bl c = C3368bi.m8567a().m8563c();
        if (TextUtils.isEmpty(c.m8502h())) {
            c.m8507e(C3338ak.m8681a());
        }
        return c.m8502h();
    }

    /* renamed from: a */
    public C3333ag m8691a(Context context) {
        String a = mo8693a();
        if (!TextUtils.isEmpty(a)) {
            return new C3333ag(EnumC3334ah.UDID, a);
        }
        String b = mo8689b();
        if (!TextUtils.isEmpty(b)) {
            return new C3333ag(EnumC3334ah.IMEI, b);
        }
        boolean e = m8683e();
        String c = mo8686c();
        return !TextUtils.isEmpty(c) ? e ? new C3333ag(EnumC3334ah.SN, c) : new C3333ag(EnumC3334ah.UDID, mo8690a(c)) : e ? m8688b(mo8684d(), context) : m8692a(mo8684d(), context);
    }

    /* renamed from: a */
    public abstract String mo8693a();

    /* renamed from: a */
    public abstract String mo8690a(String str);

    /* renamed from: b */
    public abstract String mo8689b();

    /* renamed from: c */
    public abstract String mo8686c();

    /* renamed from: d */
    public abstract int mo8684d();
}
