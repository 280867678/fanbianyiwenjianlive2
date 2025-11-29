package com.io.liquidlink;

import android.content.SharedPreferences;
import com.io.liquidlink.p066a.C2058c;
import com.io.liquidlink.p067b.C2061b;
import com.pm.liquidlink.p087a.C2706a;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: com.io.liquidlink.c */
public class C2062c {

    /* renamed from: a */
    private Future f1439a;

    public C2062c(Future future) {
        this.f1439a = future;
        new HashMap();
    }

    /* renamed from: a */
    public C2706a mo33385a() {
        try {
            return C2706a.m2064a(((SharedPreferences) this.f1439a.get()).getInt("FM_init_state", C2706a.f1779a.mo39744a()));
        } catch (InterruptedException | ExecutionException unused) {
            return C2706a.f1779a;
        }
    }

    /* renamed from: a */
    public C2706a mo33386a(String str) {
        try {
            return C2706a.m2064a(((SharedPreferences) this.f1439a.get()).getInt(str, C2706a.f1779a.mo39744a()));
        } catch (InterruptedException | ExecutionException unused) {
            return C2706a.f1779a;
        }
    }

    /* renamed from: a */
    public void mo33387a(C2058c cVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1439a.get()).edit();
            edit.putString("FM_pb_data", C2058c.m1732a(cVar));
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: a */
    public void mo33388a(C2061b bVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1439a.get()).edit();
            edit.putString("FM_config_data", bVar.toString());
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: a */
    public void mo33389a(String str, C2706a aVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1439a.get()).edit();
            edit.putInt(str, aVar.mo39744a());
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: a */
    public void mo33390a(boolean z) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1439a.get()).edit();
            edit.putBoolean("FM_first_background", z);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: b */
    public String mo33391b() {
        try {
            return ((SharedPreferences) this.f1439a.get()).getString("FM_init_data", "");
        } catch (InterruptedException | ExecutionException unused) {
            return "";
        }
    }

    /* renamed from: b */
    public void mo33392b(String str) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1439a.get()).edit();
            edit.putString("FM_init_data", str);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: c */
    public String mo33393c() {
        try {
            return ((SharedPreferences) this.f1439a.get()).getString("FM_init_msg", "");
        } catch (InterruptedException | ExecutionException unused) {
            return "";
        }
    }

    /* renamed from: c */
    public void mo33394c(String str) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1439a.get()).edit();
            edit.putString("FM_init_msg", str);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: d */
    public C2061b mo33395d() {
        try {
            return C2061b.m1749b(((SharedPreferences) this.f1439a.get()).getString("FM_config_data", ""));
        } catch (InterruptedException | ExecutionException unused) {
            return new C2061b();
        }
    }

    /* renamed from: e */
    public C2058c mo33396e() {
        try {
            return C2058c.m1733c(((SharedPreferences) this.f1439a.get()).getString("FM_pb_data", ""));
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public boolean mo33397f() {
        try {
            return ((SharedPreferences) this.f1439a.get()).getBoolean("FM_first_background", true);
        } catch (InterruptedException | ExecutionException unused) {
            return true;
        }
    }

    /* renamed from: g */
    public void mo33398g() {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f1439a.get()).edit();
            edit.clear();
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }
}
