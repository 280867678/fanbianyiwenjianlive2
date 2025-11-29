package e;

import d.j.b.c;
import d.j.b.d;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class e {
    public static final a n = new a(null);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2986a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2987b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2988c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2989d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2990e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f2991f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f2992g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public String m;

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }

        public final int a(String str, String str2, int i) {
            int length = str.length();
            while (i < length) {
                if (d.m.e.a(str2, str.charAt(i), false, 2)) {
                    return i;
                }
                i++;
            }
            return str.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00ee  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00f2  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final e.e b(e.w r27) {
            /*
                Method dump skipped, instructions count: 424
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: e.e.a.b(e.w):e.e");
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        d.d(timeUnit, "timeUnit");
        timeUnit.toSeconds(Integer.MAX_VALUE);
    }

    public e(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str, c cVar) {
        this.f2986a = z;
        this.f2987b = z2;
        this.f2988c = i;
        this.f2989d = i2;
        this.f2990e = z3;
        this.f2991f = z4;
        this.f2992g = z5;
        this.h = i3;
        this.i = i4;
        this.j = z6;
        this.k = z7;
        this.l = z8;
        this.m = str;
    }

    public String toString() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f2986a) {
            sb.append("no-cache, ");
        }
        if (this.f2987b) {
            sb.append("no-store, ");
        }
        if (this.f2988c != -1) {
            sb.append("max-age=");
            sb.append(this.f2988c);
            sb.append(", ");
        }
        if (this.f2989d != -1) {
            sb.append("s-maxage=");
            sb.append(this.f2989d);
            sb.append(", ");
        }
        if (this.f2990e) {
            sb.append("private, ");
        }
        if (this.f2991f) {
            sb.append("public, ");
        }
        if (this.f2992g) {
            sb.append("must-revalidate, ");
        }
        if (this.h != -1) {
            sb.append("max-stale=");
            sb.append(this.h);
            sb.append(", ");
        }
        if (this.i != -1) {
            sb.append("min-fresh=");
            sb.append(this.i);
            sb.append(", ");
        }
        if (this.j) {
            sb.append("only-if-cached, ");
        }
        if (this.k) {
            sb.append("no-transform, ");
        }
        if (this.l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String sb2 = sb.toString();
        d.c(sb2, "StringBuilder().apply(builderAction).toString()");
        this.m = sb2;
        return sb2;
    }
}
