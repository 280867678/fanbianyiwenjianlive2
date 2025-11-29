package j.a.i;

import android.content.Context;
import android.content.SharedPreferences;
import com.stub.StubApp;

/* compiled from: SkinPreference.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: d  reason: collision with root package name */
    private static final String f12861d = "meta-data";

    /* renamed from: e  reason: collision with root package name */
    private static final String f12862e = "skin-name";

    /* renamed from: f  reason: collision with root package name */
    private static final String f12863f = "skin-strategy";

    /* renamed from: g  reason: collision with root package name */
    private static final String f12864g = "skin-user-theme-json";

    /* renamed from: h  reason: collision with root package name */
    private static e f12865h;

    /* renamed from: a  reason: collision with root package name */
    private final Context f12866a;

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences f12867b;

    /* renamed from: c  reason: collision with root package name */
    private final SharedPreferences.Editor f12868c;

    private e(Context context) {
        this.f12866a = context;
        this.f12867b = this.f12866a.getSharedPreferences(f12861d, 0);
        this.f12868c = this.f12867b.edit();
    }

    public static void a(Context context) {
        if (f12865h == null) {
            synchronized (e.class) {
                if (f12865h == null) {
                    f12865h = new e(StubApp.getOrigApplicationContext(context.getApplicationContext()));
                }
            }
        }
    }

    public static e e() {
        return f12865h;
    }

    public String b() {
        return this.f12867b.getString(f12862e, "");
    }

    public int c() {
        return this.f12867b.getInt(f12863f, -1);
    }

    public String d() {
        return this.f12867b.getString(f12864g, "");
    }

    public e b(String str) {
        this.f12868c.putString(f12864g, str);
        return this;
    }

    public e a(String str) {
        this.f12868c.putString(f12862e, str);
        return this;
    }

    public e a(int i2) {
        this.f12868c.putInt(f12863f, i2);
        return this;
    }

    public void a() {
        this.f12868c.apply();
    }
}
