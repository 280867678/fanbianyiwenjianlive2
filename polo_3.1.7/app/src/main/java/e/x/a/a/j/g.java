package e.x.a.a.j;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    public Map<String, String> f14243a = new HashMap();

    public void a(String str, String str2) {
        if (str2 != null && !o.a(str2)) {
            this.f14243a.put(str, str2);
        }
    }

    public void b(String str) {
        a("av", str);
    }

    public void c(String str) {
        a("udid", str);
    }

    public void a(String... strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr.length >= 1) {
            for (int i2 = 0; i2 < strArr.length - 1; i2++) {
                sb.append(strArr[i2]);
                sb.append(",");
            }
            sb.append(strArr[strArr.length - 1]);
            a("dn", sb.toString());
        }
    }

    public void a(String str) {
        a("auid", str);
    }
}
