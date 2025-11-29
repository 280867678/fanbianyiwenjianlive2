package p007b.p023c.p024a.p028d;

import java.util.Date;
import java.util.HashMap;

/* renamed from: b.c.a.d.c */
public class C0762c {

    /* renamed from: a */
    public static C0762c f533a;

    /* renamed from: b */
    public String f534b;

    /* renamed from: c */
    public HashMap<String, C0764e> f535c = new HashMap<>();

    /* renamed from: a */
    public static C0762c m584a() {
        if (f533a == null) {
            synchronized (C0762c.class) {
                f533a = new C0762c();
            }
        }
        return f533a;
    }

    /* renamed from: a */
    public String mo11617a(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        synchronized (this) {
            C0764e eVar = this.f535c.get(str);
            if (eVar == null || eVar.f552a != 1) {
                return null;
            }
            return eVar.f554c;
        }
    }

    /* renamed from: a */
    public void mo11618a(String str, String str2) {
        synchronized (this) {
            C0764e eVar = this.f535c.get(str);
            if (eVar == null) {
                eVar = new C0764e();
                this.f535c.put(str, eVar);
            }
            eVar.f552a = 1;
            eVar.f554c = str2;
            eVar.f553b = new Date().getTime();
        }
    }

    /* renamed from: b */
    public void mo11619b(String str) {
        String str2;
        if (str != null && !str.equals("") && (str2 = this.f534b) != null && !str2.equals("")) {
            synchronized (this) {
                C0764e eVar = this.f535c.get(str);
                if (eVar != null) {
                    if (eVar.f552a == 1) {
                        eVar.f554c = null;
                        eVar.f552a = 0;
                    } else {
                        return;
                    }
                }
                RunnableC0771l.m670a().mo11711a(new RunnableC0761b(this, str));
            }
        }
    }

    /* renamed from: c */
    public void mo11620c(String str) {
        this.f534b = str;
    }
}
