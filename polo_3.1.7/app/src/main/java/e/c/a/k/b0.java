package e.c.a.k;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.blmvl.blvl.AppContext;
import e.c.a.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: SpUtil.java */
/* loaded from: classes.dex */
public class b0 {

    /* renamed from: b  reason: collision with root package name */
    public static b0 f8565b;

    /* renamed from: a  reason: collision with root package name */
    public SharedPreferences f8566a = AppContext.a().getSharedPreferences("sp_boluo", 0);

    public static b0 D() {
        if (f8565b == null) {
            synchronized (b0.class) {
                if (f8565b == null) {
                    f8565b = new b0();
                }
            }
        }
        return f8565b;
    }

    public boolean A() {
        return a("key_need_login", false);
    }

    public boolean B() {
        return a("key_is_rule_answered", false);
    }

    public int C() {
        return a("key_is_show_game", 0);
    }

    public String a(String str) {
        return this.f8566a.getString(str, "");
    }

    public void b(String str, String str2) {
        SharedPreferences sharedPreferences = this.f8566a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString(str, str2);
            edit.apply();
        }
    }

    public void c() {
        b("key_submitted_watch_history", "");
    }

    public void d(int i2) {
        b("key_watch_count", i2);
    }

    public void e(String str) {
        b("device_id", str);
    }

    public String f() {
        return a("key_base_url", "");
    }

    public void g(String str) {
        b("key_open_screen_ad", str);
    }

    public void h(String str) {
        try {
            String o = o();
            if (!TextUtils.isEmpty(o)) {
                ArrayList arrayList = new ArrayList(Arrays.asList(o.split(",")));
                arrayList.remove(str);
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(",");
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    String str2 = (String) arrayList.get(i2);
                    if (i2 == arrayList.size() - 1) {
                        sb.append(str2);
                    } else {
                        sb.append(str2);
                        sb.append(",");
                    }
                }
                b("search_history", sb.toString());
                return;
            }
            b("search_history", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void i(String str) {
        b("key_spare_url", str);
    }

    public long j() {
        return a("key_free_look_time", 0L);
    }

    public boolean k() {
        return a("key_is_showed_like_prompt", false);
    }

    public int l() {
        return a("key_left_watch_count", 0);
    }

    public String m() {
        return a("key_local_play_history");
    }

    public String n() {
        return a("key_open_screen_ad", "");
    }

    public String o() {
        return a("search_history", "");
    }

    public List<String> p() {
        try {
            String o = o();
            if (!TextUtils.isEmpty(o)) {
                return Arrays.asList(o.split(","));
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String q() {
        return a("key_spare_url", b.f7928a + "," + b.f7929b + "," + b.f7930c);
    }

    public String r() {
        return a("key_user_info", "");
    }

    public String s() {
        return a("key_video_list", "");
    }

    public int t() {
        return a("key_watch_count", 0);
    }

    public String u() {
        return a("key_watch_history");
    }

    public List<String> v() {
        ArrayList arrayList = new ArrayList();
        String u = u();
        return !TextUtils.isEmpty(u) ? new ArrayList(Arrays.asList(u.split(","))) : arrayList;
    }

    public long w() {
        return a("key_watch_time", 0L);
    }

    public String x() {
        return a("key_watch_time_history");
    }

    public boolean y() {
        return a("key_is_can_watch_live", false);
    }

    public boolean z() {
        return a("key_is_login", false);
    }

    public String a(String str, String str2) {
        return this.f8566a.getString(str, str2);
    }

    public void c(int i2) {
        b("key_left_watch_count", i2);
    }

    public void d() {
        b("key_watch_history", "");
    }

    public void e() {
        b("key_watch_time_history", "");
    }

    public void f(boolean z) {
        b("key_need_login", z);
    }

    public String g() {
        return a("key_config", "");
    }

    public String i() {
        return a("device_id", "");
    }

    public void j(String str) {
        b("key_user_info", str);
    }

    public void k(String str) {
        b("key_video_collect_show_tag", str);
    }

    public void l(String str) {
        b("key_watch_time_history", str);
    }

    public boolean a(String str, boolean z) {
        return this.f8566a.getBoolean(str, z);
    }

    public void c(String str) {
        b("key_config", str);
    }

    public void d(boolean z) {
        b("key_is_rule_answered", z);
    }

    public void e(boolean z) {
        b("key_is_showed_like_prompt", z);
    }

    public void f(String str) {
        b("key_local_play_history", str);
    }

    public int a(String str, int i2) {
        return this.f8566a.getInt(str, i2);
    }

    public boolean c(String str, boolean z) {
        int l;
        if (!z && l() < 1) {
            return false;
        }
        List<String> v = v();
        StringBuilder sb = new StringBuilder();
        if (v != null && !v.isEmpty()) {
            if (v.contains(str)) {
                return false;
            }
            int size = v.size();
            for (int i2 = 0; i2 < size; i2++) {
                sb.append(v.get(i2));
                sb.append(",");
            }
        }
        sb.append(str);
        b("key_watch_history", sb.toString());
        if (!z && (l = l() - 1) >= 0) {
            c(l);
        }
        return true;
    }

    public void d(String str) {
        b("key_cur_add_video_id", str);
    }

    public long a(String str, long j) {
        return this.f8566a.getLong(str, j);
    }

    public void b(String str, boolean z) {
        SharedPreferences sharedPreferences = this.f8566a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean(str, z);
            edit.apply();
        }
    }

    public void a(int i2) {
        b("key_fee_count_status", i2);
    }

    public void a(long j) {
        b("key_free_look_time", j);
    }

    public void a() {
        D().d();
        D().e();
        D().c();
        D().c(0);
        D().a(0L);
        D().j("");
    }

    public void b(String str, int i2) {
        SharedPreferences sharedPreferences = this.f8566a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putInt(str, i2);
            edit.apply();
        }
    }

    public void b(String str, long j) {
        SharedPreferences sharedPreferences = this.f8566a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putLong(str, j);
            edit.apply();
        }
    }

    public void a(boolean z) {
        b("key_is_can_watch_live", z);
    }

    public void c(boolean z) {
        b("key_is_real_user", z);
    }

    public void b(String str) {
        b("key_base_url", str);
    }

    public String h() {
        return a("key_cur_add_video_id", "");
    }

    public void b(boolean z) {
        b("key_is_login", z);
    }

    public void b(long j) {
        b("key_watch_time", j);
    }

    public void b() {
        b("search_history", "");
    }

    public void b(int i2) {
        b("key_is_show_game", i2);
    }
}
