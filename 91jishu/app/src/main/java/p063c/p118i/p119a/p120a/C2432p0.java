package p063c.p118i.p119a.p120a;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import p063c.p118i.p119a.p120a.p151m2.C2212c0;

/* renamed from: c.i.a.a.p0 */
/* loaded from: classes.dex */
public final class C2432p0 extends Exception {

    /* renamed from: a */
    public final int f10385a;

    /* renamed from: b */
    public final String f10386b;

    /* renamed from: c */
    public final int f10387c;

    /* renamed from: d */
    public final C2521v0 f10388d;

    /* renamed from: e */
    public final int f10389e;

    /* renamed from: f */
    public final long f10390f;

    /* renamed from: g */
    public final C2212c0 f10391g;

    /* renamed from: h */
    final boolean f10392h;

    /* renamed from: i */
    private final Throwable f10393i;

    private C2432p0(int i, Throwable th) {
        this(i, th, null, null, -1, null, 4, false);
    }

    private C2432p0(int i, Throwable th, String str, String str2, int i2, C2521v0 c2521v0, int i3, boolean z) {
        this(m17645f(i, str, str2, i2, c2521v0, i3), th, i, str2, i2, c2521v0, i3, null, SystemClock.elapsedRealtime(), z);
    }

    private C2432p0(String str, Throwable th, int i, String str2, int i2, C2521v0 c2521v0, int i3, C2212c0 c2212c0, long j, boolean z) {
        super(str, th);
        this.f10385a = i;
        this.f10393i = th;
        this.f10386b = str2;
        this.f10387c = i2;
        this.f10388d = c2521v0;
        this.f10389e = i3;
        this.f10391g = c2212c0;
        this.f10390f = j;
        this.f10392h = z;
    }

    /* renamed from: b */
    public static C2432p0 m17649b(Exception exc) {
        return new C2432p0(1, exc, null, null, -1, null, 4, false);
    }

    /* renamed from: c */
    public static C2432p0 m17648c(Throwable th, String str, int i, C2521v0 c2521v0, int i2, boolean z) {
        return new C2432p0(1, th, null, str, i, c2521v0, c2521v0 == null ? 4 : i2, z);
    }

    /* renamed from: d */
    public static C2432p0 m17647d(IOException iOException) {
        return new C2432p0(0, iOException);
    }

    /* renamed from: e */
    public static C2432p0 m17646e(RuntimeException runtimeException) {
        return new C2432p0(2, runtimeException);
    }

    /* renamed from: f */
    private static String m17645f(int i, String str, String str2, int i2, C2521v0 c2521v0, int i3) {
        String str3;
        if (i == 0) {
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            String valueOf = String.valueOf(c2521v0);
            String m19600b = C1856i0.m19600b(i3);
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 53 + valueOf.length() + String.valueOf(m19600b).length());
            sb.append(str2);
            sb.append(" error, index=");
            sb.append(i2);
            sb.append(", format=");
            sb.append(valueOf);
            sb.append(", format_supported=");
            sb.append(m19600b);
            str3 = sb.toString();
        }
        if (!TextUtils.isEmpty(str)) {
            String valueOf2 = String.valueOf(str3);
            StringBuilder sb2 = new StringBuilder(valueOf2.length() + 2 + String.valueOf(str).length());
            sb2.append(valueOf2);
            sb2.append(": ");
            sb2.append(str);
            return sb2.toString();
        }
        return str3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C2432p0 m17650a(C2212c0 c2212c0) {
        return new C2432p0(getMessage(), this.f10393i, this.f10385a, this.f10386b, this.f10387c, this.f10388d, this.f10389e, c2212c0, this.f10390f, this.f10392h);
    }
}
