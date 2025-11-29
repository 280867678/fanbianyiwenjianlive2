package com.huawei.hms.p329g;

import android.text.TextUtils;
import com.huawei.hms.p329g.C3355az;

/* renamed from: com.huawei.hms.g.n */
/* loaded from: classes.dex */
public class C3393n {

    /* renamed from: a */
    private static C3393n f15956a;

    /* renamed from: b */
    private String f15957b;

    /* renamed from: c */
    private String f15958c;

    /* renamed from: a */
    public static C3393n m8387a() {
        if (f15956a == null) {
            m8383d();
        }
        return f15956a;
    }

    /* renamed from: a */
    private boolean m8386a(String str) {
        C3385g.m8415b("RootKeyManager", "refresh sp aes key");
        String b = C3355az.m8605a().m8604a(C3355az.EnumC3357a.AES).mo8584b(m8381f(), str);
        if (TextUtils.isEmpty(b)) {
            C3385g.m8415b("RootKeyManager", "refreshLocalKey(): encrypted key is empty");
            return false;
        }
        C3397q.m8364a(AbstractC3328ab.m8724j(), "Privacy_MY", "PrivacyData", b);
        C3397q.m8365a(AbstractC3328ab.m8724j(), "Privacy_MY", "flashKeyTime", System.currentTimeMillis());
        return true;
    }

    /* renamed from: d */
    private static synchronized void m8383d() {
        synchronized (C3393n.class) {
            if (f15956a == null) {
                f15956a = new C3393n();
            }
        }
    }

    /* renamed from: e */
    private String m8382e() {
        String b = C3397q.m8360b(AbstractC3328ab.m8724j(), "Privacy_MY", "PrivacyData", "");
        C3355az a = C3355az.m8605a();
        if (TextUtils.isEmpty(b)) {
            String b2 = a.m8600b(C3355az.EnumC3357a.AES);
            m8386a(b2);
            return b2;
        }
        String a2 = a.m8604a(C3355az.EnumC3357a.AES).mo8588a(m8381f(), b);
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        String b3 = a.m8600b(C3355az.EnumC3357a.AES);
        m8386a(b3);
        return b3;
    }

    /* renamed from: f */
    private String m8381f() {
        if (TextUtils.isEmpty(this.f15958c)) {
            this.f15958c = new C3392m().m8395a();
        }
        return this.f15958c;
    }

    /* renamed from: b */
    public void m8385b() {
        String b = C3355az.m8605a().m8600b(C3355az.EnumC3357a.AES);
        if (m8386a(b)) {
            this.f15957b = b;
        }
    }

    /* renamed from: c */
    public String m8384c() {
        if (TextUtils.isEmpty(this.f15957b)) {
            this.f15957b = m8382e();
        }
        return this.f15957b;
    }
}
