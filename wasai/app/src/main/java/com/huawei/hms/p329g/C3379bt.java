package com.huawei.hms.p329g;

import android.text.TextUtils;
import com.huawei.hms.p329g.C3355az;

/* renamed from: com.huawei.hms.g.bt */
/* loaded from: classes.dex */
public class C3379bt {

    /* renamed from: a */
    private static C3379bt f15931a = new C3379bt();

    /* renamed from: b */
    private final Object f15932b = new Object();

    /* renamed from: c */
    private String f15933c;

    /* renamed from: a */
    public static C3379bt m8453a() {
        return f15931a;
    }

    /* renamed from: c */
    private String m8450c() {
        return C3355az.m8605a().m8604a(C3355az.EnumC3357a.AES).mo8588a(C3393n.m8387a().m8384c(), C3397q.m8360b(AbstractC3328ab.m8724j(), "global_v2", "common_prop", ""));
    }

    /* renamed from: d */
    private void m8449d() {
        C3397q.m8364a(AbstractC3328ab.m8724j(), "global_v2", "common_prop", C3355az.m8605a().m8604a(C3355az.EnumC3357a.AES).mo8584b(C3393n.m8387a().m8384c(), this.f15933c));
    }

    /* renamed from: a */
    public void m8452a(String str) {
        synchronized (this.f15932b) {
            this.f15933c = str;
            m8449d();
        }
    }

    /* renamed from: b */
    public String m8451b() {
        String str;
        synchronized (this.f15932b) {
            if (TextUtils.isEmpty(this.f15933c)) {
                this.f15933c = m8450c();
            }
            str = this.f15933c;
        }
        return str;
    }
}
