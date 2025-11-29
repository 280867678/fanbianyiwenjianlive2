package d.l.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.service.g0;
import com.xiaomi.push.service.h;
import d.l.c.j;
import d.l.c.y0;

/* loaded from: classes.dex */
public class m0 {
    private static volatile m0 m;

    /* renamed from: e  reason: collision with root package name */
    private Context f10597e;

    /* renamed from: f  reason: collision with root package name */
    private String f10598f;

    /* renamed from: g  reason: collision with root package name */
    private String f10599g;

    /* renamed from: h  reason: collision with root package name */
    private b1 f10600h;

    /* renamed from: i  reason: collision with root package name */
    private d1 f10601i;

    /* renamed from: a  reason: collision with root package name */
    private final String f10593a = "push_stat_sp";

    /* renamed from: b  reason: collision with root package name */
    private final String f10594b = "upload_time";

    /* renamed from: c  reason: collision with root package name */
    private final String f10595c = "delete_time";

    /* renamed from: d  reason: collision with root package name */
    private final String f10596d = "check_time";

    /* renamed from: j  reason: collision with root package name */
    private j.a f10602j = new n0(this);

    /* renamed from: k  reason: collision with root package name */
    private j.a f10603k = new o0(this);
    private j.a l = new p0(this);

    private m0(Context context) {
        this.f10597e = context;
    }

    public static m0 a(Context context) {
        if (m == null) {
            synchronized (m0.class) {
                if (m == null) {
                    m = new m0(context);
                }
            }
        }
        return m;
    }

    private boolean a() {
        return h.a(this.f10597e).a(t6.StatDataSwitch.a(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        SharedPreferences.Editor edit = this.f10597e.getSharedPreferences("push_stat_sp", 0).edit();
        edit.putLong(str, System.currentTimeMillis());
        f9.a(edit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        return this.f10597e.getDatabasePath(q0.f45a).getAbsolutePath();
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5836a() {
        return this.f10598f;
    }

    public void a(s6 s6Var) {
        if (a() && g0.a(s6Var.e())) {
            a(v0.a(this.f10597e, c(), s6Var));
        }
    }

    public void a(y0.a aVar) {
        y0.a(this.f10597e).a(aVar);
    }

    public void a(String str) {
        if (a() && !TextUtils.isEmpty(str)) {
            a(e1.a(this.f10597e, str));
        }
    }

    public void a(String str, String str2, Boolean bool) {
        if (this.f10600h == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.f10600h.b(this.f10597e, str2, str);
        } else {
            this.f10600h.a(this.f10597e, str2, str);
        }
    }

    public String b() {
        return this.f10599g;
    }
}
