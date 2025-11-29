package com.io.liquidlink;

import android.content.SharedPreferences;
import com.io.liquidlink.b.b;
import com.pm.liquidlink.a.a;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private Future f518a;

    public c(Future future) {
        this.f518a = future;
        new HashMap();
    }

    public a a() {
        try {
            return a.a(((SharedPreferences) this.f518a.get()).getInt("FM_init_state", a.f631a.a()));
        } catch (InterruptedException | ExecutionException unused) {
            return a.f631a;
        }
    }

    public a a(String str) {
        try {
            return a.a(((SharedPreferences) this.f518a.get()).getInt(str, a.f631a.a()));
        } catch (InterruptedException | ExecutionException unused) {
            return a.f631a;
        }
    }

    public void a(com.io.liquidlink.a.c cVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f518a.get()).edit();
            edit.putString("FM_pb_data", com.io.liquidlink.a.c.a(cVar));
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    public void a(b bVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f518a.get()).edit();
            edit.putString("FM_config_data", bVar.toString());
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    public void a(String str, a aVar) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f518a.get()).edit();
            edit.putInt(str, aVar.a());
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    public void a(boolean z) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f518a.get()).edit();
            edit.putBoolean("FM_first_background", z);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    public String b() {
        try {
            return ((SharedPreferences) this.f518a.get()).getString("FM_init_data", "");
        } catch (InterruptedException | ExecutionException unused) {
            return "";
        }
    }

    public void b(String str) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f518a.get()).edit();
            edit.putString("FM_init_data", str);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    public String c() {
        try {
            return ((SharedPreferences) this.f518a.get()).getString("FM_init_msg", "");
        } catch (InterruptedException | ExecutionException unused) {
            return "";
        }
    }

    public void c(String str) {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f518a.get()).edit();
            edit.putString("FM_init_msg", str);
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    public b d() {
        try {
            return b.b(((SharedPreferences) this.f518a.get()).getString("FM_config_data", ""));
        } catch (InterruptedException | ExecutionException unused) {
            return new b();
        }
    }

    public com.io.liquidlink.a.c e() {
        try {
            return com.io.liquidlink.a.c.c(((SharedPreferences) this.f518a.get()).getString("FM_pb_data", ""));
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    public boolean f() {
        try {
            return ((SharedPreferences) this.f518a.get()).getBoolean("FM_first_background", true);
        } catch (InterruptedException | ExecutionException unused) {
            return true;
        }
    }

    public void g() {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f518a.get()).edit();
            edit.clear();
            edit.apply();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }
}
