package p063c.p120j.p121a.p122a;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import p063c.p120j.p121a.p122a.p153m2.C2236c0;

/* renamed from: c.j.a.a.p0 */
/* loaded from: classes.dex */
public final class C2456p0 extends Exception {

    /* renamed from: a */
    public final int f10413a;

    /* renamed from: b */
    public final String f10414b;

    /* renamed from: c */
    public final int f10415c;

    /* renamed from: d */
    public final C2545v0 f10416d;

    /* renamed from: e */
    public final int f10417e;

    /* renamed from: f */
    public final long f10418f;

    /* renamed from: g */
    public final C2236c0 f10419g;

    /* renamed from: h */
    final boolean f10420h;

    /* renamed from: i */
    private final Throwable f10421i;

    private C2456p0(int i, Throwable th) {
        this(i, th, null, null, -1, null, 4, false);
    }

    private C2456p0(int i, Throwable th, String str, String str2, int i2, C2545v0 c2545v0, int i3, boolean z) {
        this(m18652f(i, str, str2, i2, c2545v0, i3), th, i, str2, i2, c2545v0, i3, null, SystemClock.elapsedRealtime(), z);
    }

    private C2456p0(String str, Throwable th, int i, String str2, int i2, C2545v0 c2545v0, int i3, C2236c0 c2236c0, long j, boolean z) {
        super(str, th);
        this.f10413a = i;
        this.f10421i = th;
        this.f10414b = str2;
        this.f10415c = i2;
        this.f10416d = c2545v0;
        this.f10417e = i3;
        this.f10419g = c2236c0;
        this.f10418f = j;
        this.f10420h = z;
    }

    /* renamed from: b */
    public static C2456p0 m18656b(Exception exc) {
        return new C2456p0(1, exc, null, null, -1, null, 4, false);
    }

    /* renamed from: c */
    public static C2456p0 m18655c(Throwable th, String str, int i, C2545v0 c2545v0, int i2, boolean z) {
        return new C2456p0(1, th, null, str, i, c2545v0, c2545v0 == null ? 4 : i2, z);
    }

    /* renamed from: d */
    public static C2456p0 m18654d(IOException iOException) {
        return new C2456p0(0, iOException);
    }

    /* renamed from: e */
    public static C2456p0 m18653e(RuntimeException runtimeException) {
        return new C2456p0(2, runtimeException);
    }

    /* renamed from: f */
    private static String m18652f(int i, String str, String str2, int i2, C2545v0 c2545v0, int i3) {
        String str3;
        if (i == 0) {
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            String valueOf = String.valueOf(c2545v0);
            String m20607b = C1880i0.m20607b(i3);
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 53 + valueOf.length() + String.valueOf(m20607b).length());
            sb.append(str2);
            sb.append(" error, index=");
            sb.append(i2);
            sb.append(", format=");
            sb.append(valueOf);
            sb.append(", format_supported=");
            sb.append(m20607b);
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
    public C2456p0 m18657a(C2236c0 c2236c0) {
        return new C2456p0(getMessage(), this.f10421i, this.f10413a, this.f10414b, this.f10415c, this.f10416d, this.f10417e, c2236c0, this.f10418f, this.f10420h);
    }
}
