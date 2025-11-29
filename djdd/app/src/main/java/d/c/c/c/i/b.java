package d.c.c.c.i;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.content.pm.PackageInfo;
import d.c.c.c.h;
import d.c.c.c.m.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CommonParams.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private Context f7593a;

    /* renamed from: b  reason: collision with root package name */
    private h f7594b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, Object> f7595c;

    public b(@g0 Context context, @g0 h hVar) {
        this.f7593a = context;
        this.f7594b = hVar;
    }

    @h0
    public Map<String, Object> a() {
        Map<String, Object> a2 = this.f7594b.a();
        if (a2 == null) {
            a2 = new HashMap<>(4);
        }
        if (a(a2)) {
            try {
                PackageInfo packageInfo = this.f7593a.getPackageManager().getPackageInfo(this.f7593a.getPackageName(), e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
                a2.put("version_name", packageInfo.versionName);
                a2.put("version_code", Integer.valueOf(packageInfo.versionCode));
                if (a2.get("update_version_code") == null) {
                    Object obj = null;
                    if (packageInfo.applicationInfo.metaData != null) {
                        obj = packageInfo.applicationInfo.metaData.get("UPDATE_VERSION_CODE");
                    }
                    if (obj == null) {
                        obj = a2.get("version_code");
                    }
                    a2.put("update_version_code", obj);
                }
            } catch (Throwable unused) {
                a2.put("version_name", a.e(this.f7593a));
                a2.put("version_code", Integer.valueOf(a.f(this.f7593a)));
                if (a2.get("update_version_code") == null) {
                    a2.put("update_version_code", a2.get("version_code"));
                }
            }
        }
        return a2;
    }

    @h0
    public Map<String, Object> b() {
        if (this.f7595c == null) {
            this.f7595c = this.f7594b.g();
        }
        return this.f7595c;
    }

    @g0
    public h c() {
        return this.f7594b;
    }

    public String d() {
        return a.d(this.f7593a);
    }

    public String e() {
        return this.f7594b.b();
    }

    public static boolean a(Map<String, Object> map) {
        return map == null || map.isEmpty() || (!map.containsKey("app_version") && !map.containsKey("version_name")) || !map.containsKey("version_code") || !map.containsKey("update_version_code");
    }
}
