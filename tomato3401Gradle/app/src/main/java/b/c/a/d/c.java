package b.c.a.d;

import java.util.Date;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static c f196a;

    /* renamed from: b  reason: collision with root package name */
    public String f197b;
    public HashMap<String, e> c = new HashMap<>();

    public static c a() {
        if (f196a == null) {
            synchronized (c.class) {
                f196a = new c();
            }
        }
        return f196a;
    }

    public String a(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        synchronized (this) {
            e eVar = this.c.get(str);
            if (eVar == null || eVar.f198a != 1) {
                return null;
            }
            return eVar.c;
        }
    }

    public void a(String str, String str2) {
        synchronized (this) {
            e eVar = this.c.get(str);
            if (eVar == null) {
                eVar = new e();
                this.c.put(str, eVar);
            }
            eVar.f198a = 1;
            eVar.c = str2;
            eVar.f199b = new Date().getTime();
        }
    }

    public void b(String str) {
        String str2;
        if (str != null && !str.equals("") && (str2 = this.f197b) != null && !str2.equals("")) {
            synchronized (this) {
                e eVar = this.c.get(str);
                if (eVar != null) {
                    if (eVar.f198a == 1) {
                        eVar.c = null;
                        eVar.f198a = 0;
                    } else {
                        return;
                    }
                }
                l.a().a(new b(this, str));
            }
        }
    }

    public void c(String str) {
        this.f197b = str;
    }
}
