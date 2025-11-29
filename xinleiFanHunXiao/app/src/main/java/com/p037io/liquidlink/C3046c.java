package com.p037io.liquidlink;

import android.content.SharedPreferences;
import com.p037io.liquidlink.p038a.C3042c;
import com.p037io.liquidlink.p039b.C3045b;
import com.p054pm.liquidlink.p055a.C3578a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: com.io.liquidlink.c */
/* loaded from: classes6.dex */
public class C3046c {

    /* renamed from: a */
    private Future f1261a;

    /* renamed from: c */
    private final String f1263c = "";

    /* renamed from: b */
    private final Map f1262b = new HashMap();

    public C3046c(Future future) {
        this.f1261a = future;
    }

    /* renamed from: a */
    public C3578a m1599a() {
        try {
            return C3578a.m1417a(((SharedPreferences) this.f1261a.get()).getInt("FM_init_state", C3578a.f1468a.m1418a()));
        } catch (InterruptedException | ExecutionException unused) {
            return C3578a.f1468a;
        }
    }

    /* renamed from: a */
    public C3578a m1596a(String str) {
        try {
            return C3578a.m1417a(((SharedPreferences) this.f1261a.get()).getInt(str, C3578a.f1468a.m1418a()));
        } catch (InterruptedException | ExecutionException unused) {
            return C3578a.f1468a;
        }
    }

    /* renamed from: a */
    public void m1598a(C3042c cVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putString("FM_pb_data", C3042c.m1637a(cVar));
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: a */
    public void m1597a(C3045b bVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putString("FM_config_data", bVar.toString());
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: a */
    public void m1595a(String str, C3578a aVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putInt(str, aVar.m1418a());
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: a */
    public void m1594a(boolean z) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putBoolean("FM_first_background", z);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: b */
    public String m1593b() {
        try {
            return ((SharedPreferences) this.f1261a.get()).getString("FM_init_data", "");
        } catch (InterruptedException | ExecutionException unused) {
            return "";
        }
    }

    /* renamed from: b */
    public void m1592b(String str) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putString("FM_init_data", str);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: c */
    public String m1591c() {
        try {
            return ((SharedPreferences) this.f1261a.get()).getString("FM_init_msg", "");
        } catch (InterruptedException | ExecutionException unused) {
            return "";
        }
    }

    /* renamed from: c */
    public void m1590c(String str) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putString("FM_init_msg", str);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: d */
    public C3045b m1589d() {
        try {
            return C3045b.m1609b(((SharedPreferences) this.f1261a.get()).getString("FM_config_data", ""));
        } catch (InterruptedException | ExecutionException unused) {
            return new C3045b();
        }
    }

    /* renamed from: e */
    public C3042c m1588e() {
        try {
            return C3042c.m1630c(((SharedPreferences) this.f1261a.get()).getString("FM_pb_data", ""));
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public boolean m1587f() {
        try {
            return ((SharedPreferences) this.f1261a.get()).getBoolean("FM_first_background", true);
        } catch (InterruptedException | ExecutionException unused) {
            return true;
        }
    }

    /* renamed from: g */
    public void m1586g() {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.clear();
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }
}
