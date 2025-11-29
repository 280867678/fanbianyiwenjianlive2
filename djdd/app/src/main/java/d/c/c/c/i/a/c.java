package d.c.c.c.i.a;

import android.content.Context;
import android.os.Process;
import d.c.c.c.b;
import d.c.c.c.e.a;
import d.c.c.c.f;
import d.c.c.c.h;
import d.c.c.c.m.n;
import d.c.c.c.o;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: BaseAssembly.java */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    protected f f7580a;

    /* renamed from: b  reason: collision with root package name */
    protected Context f7581b;

    /* renamed from: c  reason: collision with root package name */
    protected h f7582c = o.a().c();

    /* renamed from: d  reason: collision with root package name */
    protected b f7583d;

    /* renamed from: e  reason: collision with root package name */
    protected d f7584e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(f fVar, Context context, b bVar, d dVar) {
        this.f7580a = fVar;
        this.f7581b = context;
        this.f7583d = bVar;
        this.f7584e = dVar;
    }

    private void e(a aVar) {
        List<b> a2 = o.b().a(this.f7580a);
        if (a2 != null) {
            JSONObject jSONObject = new JSONObject();
            for (b bVar : a2) {
                Map<? extends String, ? extends String> a3 = bVar.a(this.f7580a);
                if (a3 != null) {
                    try {
                        for (String str : a3.keySet()) {
                            jSONObject.put(str, a3.get(str));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            aVar.a("custom", jSONObject);
        }
    }

    public a a(a aVar) {
        if (aVar == null) {
            aVar = new a();
        }
        b(aVar);
        e(aVar);
        return aVar;
    }

    protected boolean a() {
        return true;
    }

    void b(a aVar) {
        b bVar;
        if (b() && (bVar = this.f7583d) != null) {
            aVar.a(bVar);
        }
        aVar.a(o.f());
        aVar.a("is_background", Boolean.valueOf(!d.c.c.c.m.a.a(this.f7581b)));
        aVar.a("pid", Integer.valueOf(Process.myPid()));
        aVar.a("battery", Integer.valueOf(this.f7584e.a()));
        aVar.a(this.f7582c.e());
        aVar.b(o.i());
        aVar.a(o.j(), o.k());
        aVar.a(this.f7582c.f());
        aVar.a(n.a(this.f7581b));
        if (a()) {
            d(aVar);
        }
        aVar.a(this.f7582c.d());
        String g2 = o.g();
        if (g2 != null) {
            aVar.a("business", g2);
        }
        if (o.h()) {
            aVar.a("is_mp", (Object) 1);
        }
        aVar.c(o.b().a());
        aVar.a("crash_uuid", UUID.randomUUID().toString());
    }

    protected boolean b() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(a aVar) {
        Map<String, Object> a2 = o.a().a();
        if (a2 != null) {
            if (a2.containsKey("app_version")) {
                aVar.a("crash_version", a2.get("app_version"));
            }
            if (a2.containsKey("version_name")) {
                aVar.a("app_version", a2.get("version_name"));
            }
            if (a2.containsKey("version_code")) {
                try {
                    aVar.a("crash_version_code", Integer.valueOf(Integer.parseInt(a2.get("version_code").toString())));
                } catch (Exception unused) {
                    aVar.a("crash_version_code", a2.get("version_code"));
                }
            }
            if (a2.containsKey("update_version_code")) {
                try {
                    aVar.a("crash_update_version_code", Integer.valueOf(Integer.parseInt(a2.get("update_version_code").toString())));
                } catch (Exception unused2) {
                    aVar.a("crash_update_version_code", a2.get("update_version_code"));
                }
            }
        }
    }

    protected void d(a aVar) {
        aVar.b(d.c.c.c.i.f.a(o.e().b(), o.e().c()));
    }
}
