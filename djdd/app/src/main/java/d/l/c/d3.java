package d.l.c;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* loaded from: classes.dex */
public class d3 extends b3 {

    /* renamed from: e  reason: collision with root package name */
    private boolean f10138e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f10139f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10140g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f10141h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f10142i;

    public d3(Context context, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(context, i2);
        this.f10138e = z;
        this.f10139f = z2;
        this.f10140g = z3;
        this.f10141h = z4;
        this.f10142i = z5;
    }

    private String b() {
        if (!this.f10138e) {
            return "off";
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) this.f10079d.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.heightPixels + "," + displayMetrics.widthPixels;
        } catch (Throwable unused) {
            return "";
        }
    }

    private String c() {
        if (!this.f10139f) {
            return "off";
        }
        try {
            return Build.VERSION.RELEASE;
        } catch (Throwable unused) {
            return "";
        }
    }

    private String d() {
        if (!this.f10140g) {
            return "off";
        }
        try {
            return String.valueOf(Build.VERSION.SDK_INT);
        } catch (Throwable unused) {
            return "";
        }
    }

    private String e() {
        if (!this.f10141h) {
            return "off";
        }
        try {
            return Settings.Secure.getString(this.f10079d.getContentResolver(), "android_id");
        } catch (Throwable unused) {
            return "";
        }
    }

    private String f() {
        if (!this.f10142i) {
            return "off";
        }
        try {
            return ((TelephonyManager) this.f10079d.getSystemService("phone")).getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 3;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a  reason: collision with other method in class */
    public q6 mo6002a() {
        return q6.DeviceInfoV2;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public String mo6002a() {
        return b() + "|" + c() + "|" + d() + "|" + e() + "|" + f();
    }
}
