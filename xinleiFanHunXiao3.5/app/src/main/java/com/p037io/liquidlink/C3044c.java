package com.p037io.liquidlink;

import android.content.SharedPreferences;
import com.p037io.liquidlink.p038a.C3040c;
import com.p037io.liquidlink.p039b.C3043b;
import com.p054pm.liquidlink.p055a.C3566a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: com.io.liquidlink.c */
/* loaded from: classes7.dex */
public class C3044c {

    /* renamed from: a */
    private Future f1261a;

    /* renamed from: c */
    private final String f1263c = "";

    /* renamed from: b */
    private final Map f1262b = new HashMap();

    public C3044c(Future future) {
        this.f1261a = future;
    }

    /* renamed from: a */
    public C3566a m1472a() {
        try {
            return C3566a.m1290a(((SharedPreferences) this.f1261a.get()).getInt("FM_init_state", C3566a.f1467a.m1291a()));
        } catch (InterruptedException | ExecutionException unused) {
            return C3566a.f1467a;
        }
    }

    /* renamed from: a */
    public C3566a m1469a(String str) {
        try {
            return C3566a.m1290a(((SharedPreferences) this.f1261a.get()).getInt(str, C3566a.f1467a.m1291a()));
        } catch (InterruptedException | ExecutionException unused) {
            return C3566a.f1467a;
        }
    }

    /* renamed from: a */
    public void m1471a(C3040c cVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putString("FM_pb_data", C3040c.m1510a(cVar));
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: a */
    public void m1470a(C3043b bVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putString("FM_config_data", bVar.toString());
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: a */
    public void m1468a(String str, C3566a aVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putInt(str, aVar.m1291a());
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: a */
    public void m1467a(boolean z) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putBoolean("FM_first_background", z);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: b */
    public String m1466b() {
        try {
            return ((SharedPreferences) this.f1261a.get()).getString("FM_init_data", "");
        } catch (InterruptedException | ExecutionException unused) {
            return "";
        }
    }

    /* renamed from: b */
    public void m1465b(String str) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putString("FM_init_data", str);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: c */
    public String m1464c() {
        try {
            return ((SharedPreferences) this.f1261a.get()).getString("FM_init_msg", "");
        } catch (InterruptedException | ExecutionException unused) {
            return "";
        }
    }

    /* renamed from: c */
    public void m1463c(String str) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.putString("FM_init_msg", str);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: d */
    public C3043b m1462d() {
        try {
            return C3043b.m1482b(((SharedPreferences) this.f1261a.get()).getString("FM_config_data", ""));
        } catch (InterruptedException | ExecutionException unused) {
            return new C3043b();
        }
    }

    /* renamed from: e */
    public C3040c m1461e() {
        try {
            return C3040c.m1503c(((SharedPreferences) this.f1261a.get()).getString("FM_pb_data", ""));
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public boolean m1460f() {
        try {
            return ((SharedPreferences) this.f1261a.get()).getBoolean("FM_first_background", true);
        } catch (InterruptedException | ExecutionException unused) {
            return true;
        }
    }

    /* renamed from: g */
    public void m1459g() {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1261a.get()).edit();
            edit.clear();
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }
}
