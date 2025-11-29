package d.c.c.c.i;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import d.c.c.c.o;

/* compiled from: SettingManager.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f7626a;

    public k(Context context) {
        this.f7626a = context.getSharedPreferences("npth", 0);
    }

    public void a(String str) {
        this.f7626a.edit().putString("device_id", str).apply();
    }

    public String a() {
        String e2 = o.a().e();
        return (TextUtils.isEmpty(e2) || "0".equals(e2)) ? this.f7626a.getString("device_id", "0") : e2;
    }
}
