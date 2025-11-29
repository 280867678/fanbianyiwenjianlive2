package p067e.p475x.p476a.p477a.p478j;

import java.util.HashMap;
import java.util.Map;

/* renamed from: e.x.a.a.j.g */
/* loaded from: classes2.dex */
public abstract class AbstractC6121g {

    /* renamed from: a */
    public Map<String, String> f20506a = new HashMap();

    /* renamed from: a */
    public void m775a(String str, String str2) {
        if (str2 != null && !C6130o.m739a(str2)) {
            this.f20506a.put(str, str2);
        }
    }

    /* renamed from: b */
    public void m773b(String str) {
        m775a("av", str);
    }

    /* renamed from: c */
    public void m772c(String str) {
        m775a("udid", str);
    }

    /* renamed from: a */
    public void m774a(String... strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr.length >= 1) {
            for (int i = 0; i < strArr.length - 1; i++) {
                sb.append(strArr[i]);
                sb.append(",");
            }
            sb.append(strArr[strArr.length - 1]);
            m775a("dn", sb.toString());
        }
    }

    /* renamed from: a */
    public void m776a(String str) {
        m775a("auid", str);
    }
}
