package d.l.c;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes.dex */
public class c3 extends b3 {

    /* renamed from: e  reason: collision with root package name */
    private boolean f10116e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f10117f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10118g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f10119h;

    public c3(Context context, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        super(context, i2);
        this.f10116e = z;
        this.f10117f = z2;
        if (z8.d()) {
            this.f10117f = false;
        }
        this.f10118g = z3;
        this.f10119h = z4;
    }

    private String a(Context context) {
        return !this.f10119h ? "off" : "";
    }

    private String b() {
        if (!this.f10116e) {
            return "off";
        }
        try {
            String c2 = c();
            if (TextUtils.isEmpty(c2)) {
                return "";
            }
            return z.a(c2) + "," + z.b(c2);
        } catch (Throwable unused) {
            return "";
        }
    }

    private String c() {
        return "";
    }

    private String d() {
        return !this.f10117f ? "off" : "";
    }

    private String e() {
        return !this.f10118g ? "off" : "";
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 13;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a  reason: collision with other method in class */
    public q6 mo6002a() {
        return q6.DeviceBaseInfo;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public String mo6002a() {
        return b() + "|" + d() + "|" + e() + "|" + a(this.f10079d);
    }
}
