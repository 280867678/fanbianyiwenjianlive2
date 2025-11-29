package e.t.a.d.v;

import android.net.Uri;

/* compiled from: DbParams.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: g  reason: collision with root package name */
    public static b f11788g;

    /* renamed from: a  reason: collision with root package name */
    public final Uri f11789a;

    /* renamed from: b  reason: collision with root package name */
    public final Uri f11790b;

    /* renamed from: c  reason: collision with root package name */
    public final Uri f11791c;

    /* renamed from: d  reason: collision with root package name */
    public final Uri f11792d;

    /* renamed from: e  reason: collision with root package name */
    public final Uri f11793e;

    /* renamed from: f  reason: collision with root package name */
    public final Uri f11794f;

    public b(String str) {
        this.f11789a = Uri.parse("content://" + str + ".SensorsDataContentProvider/events");
        this.f11790b = Uri.parse("content://" + str + ".SensorsDataContentProvider/activity_started_count");
        this.f11791c = Uri.parse("content://" + str + ".SensorsDataContentProvider/app_start_time");
        this.f11793e = Uri.parse("content://" + str + ".SensorsDataContentProvider/app_end_data");
        this.f11792d = Uri.parse("content://" + str + ".SensorsDataContentProvider/app_end_time");
        this.f11794f = Uri.parse("content://" + str + ".SensorsDataContentProvider/session_interval_time");
        Uri.parse("content://" + str + ".SensorsDataContentProvider/events_login_id");
    }

    public static b a(String str) {
        if (f11788g == null) {
            f11788g = new b(str);
        }
        return f11788g;
    }

    public static b g() {
        b bVar = f11788g;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("The static method getInstance(String packageName) should be called before calling getInstance()");
    }

    public Uri b() {
        return this.f11793e;
    }

    public Uri c() {
        return this.f11792d;
    }

    public Uri d() {
        return this.f11791c;
    }

    public Uri e() {
        return this.f11789a;
    }

    public Uri f() {
        return this.f11794f;
    }

    public Uri a() {
        return this.f11790b;
    }
}
