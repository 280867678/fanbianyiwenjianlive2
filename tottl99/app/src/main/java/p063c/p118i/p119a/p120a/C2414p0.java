package p063c.p118i.p119a.p120a;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import p063c.p118i.p119a.p120a.p151m2.C2194c0;

/* renamed from: c.i.a.a.p0 */
/* loaded from: classes.dex */
public final class C2414p0 extends Exception {

    /* renamed from: a */
    public final int f10379a;

    /* renamed from: b */
    public final String f10380b;

    /* renamed from: c */
    public final int f10381c;

    /* renamed from: d */
    public final C2503v0 f10382d;

    /* renamed from: e */
    public final int f10383e;

    /* renamed from: f */
    public final long f10384f;

    /* renamed from: g */
    public final C2194c0 f10385g;

    /* renamed from: h */
    final boolean f10386h;

    /* renamed from: i */
    private final Throwable f10387i;

    private C2414p0(int i, Throwable th) {
        this(i, th, null, null, -1, null, 4, false);
    }

    private C2414p0(int i, Throwable th, String str, String str2, int i2, C2503v0 c2503v0, int i3, boolean z) {
        this(m11680f(i, str, str2, i2, c2503v0, i3), th, i, str2, i2, c2503v0, i3, null, SystemClock.elapsedRealtime(), z);
    }

    private C2414p0(String str, Throwable th, int i, String str2, int i2, C2503v0 c2503v0, int i3, C2194c0 c2194c0, long j, boolean z) {
        super(str, th);
        this.f10379a = i;
        this.f10387i = th;
        this.f10380b = str2;
        this.f10381c = i2;
        this.f10382d = c2503v0;
        this.f10383e = i3;
        this.f10385g = c2194c0;
        this.f10384f = j;
        this.f10386h = z;
    }

    /* renamed from: b */
    public static C2414p0 m11676b(Exception exc) {
        return new C2414p0(1, exc, null, null, -1, null, 4, false);
    }

    /* renamed from: c */
    public static C2414p0 m11677c(Throwable th, String str, int i, C2503v0 c2503v0, int i2, boolean z) {
        return new C2414p0(1, th, null, str, i, c2503v0, c2503v0 == null ? 4 : i2, z);
    }

    /* renamed from: d */
    public static C2414p0 m11678d(IOException iOException) {
        return new C2414p0(0, iOException);
    }

    /* renamed from: e */
    public static C2414p0 m11679e(RuntimeException runtimeException) {
        return new C2414p0(2, runtimeException);
    }

    /* renamed from: f */
    private static String m11680f(int i, String str, String str2, int i2, C2503v0 c2503v0, int i3) {
        String str3;
        if (i == 0) {
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            String valueOf = String.valueOf(c2503v0);
            String m8816b = C1838i0.m8816b(i3);
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 53 + valueOf.length() + String.valueOf(m8816b).length());
            sb.append(str2);
            sb.append(" error, index=");
            sb.append(i2);
            sb.append(", format=");
            sb.append(valueOf);
            sb.append(", format_supported=");
            sb.append(m8816b);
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
    public C2414p0 mo8829a(C2194c0 c2194c0) {
        return new C2414p0(getMessage(), this.f10387i, this.f10379a, this.f10380b, this.f10381c, this.f10382d, this.f10383e, c2194c0, this.f10384f, this.f10386h);
    }
}
