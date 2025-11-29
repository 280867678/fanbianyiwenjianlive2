package tencent.p332jt;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* renamed from: tencent.jt.h */
/* loaded from: classes.dex */
public final class CacheControl {

    /* renamed from: a */
    public final boolean f12158a;

    /* renamed from: b */
    public final boolean f12159b;

    /* renamed from: c */
    public final int f12160c;

    /* renamed from: d */
    public final int f12161d;

    /* renamed from: e */
    public final boolean f12162e;

    /* renamed from: f */
    public final boolean f12163f;

    /* renamed from: g */
    public final boolean f12164g;

    /* renamed from: h */
    public final int f12165h;

    /* renamed from: i */
    public final int f12166i;

    /* renamed from: j */
    public final boolean f12167j;

    /* renamed from: k */
    public final boolean f12168k;

    /* renamed from: l */
    public final boolean f12169l;
    @Nullable

    /* renamed from: m */
    public String f12170m;

    static {
        TimeUnit.SECONDS.toSeconds(Integer.MAX_VALUE);
    }

    public CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.f12158a = z;
        this.f12159b = z2;
        this.f12160c = i;
        this.f12161d = i2;
        this.f12162e = z3;
        this.f12163f = z4;
        this.f12164g = z5;
        this.f12165h = i3;
        this.f12166i = i4;
        this.f12167j = z6;
        this.f12168k = z7;
        this.f12169l = z8;
        this.f12170m = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p332jt.CacheControl m7647a(tencent.p332jt.C2805v r22) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p332jt.CacheControl.m7647a(tencent.jt.v):tencent.jt.h");
    }

    public String toString() {
        String str = this.f12170m;
        if (str == null) {
            StringBuilder sb = new StringBuilder();
            if (this.f12158a) {
                sb.append("no-cache, ");
            }
            if (this.f12159b) {
                sb.append("no-store, ");
            }
            if (this.f12160c != -1) {
                sb.append("max-age=");
                sb.append(this.f12160c);
                sb.append(", ");
            }
            if (this.f12161d != -1) {
                sb.append("s-maxage=");
                sb.append(this.f12161d);
                sb.append(", ");
            }
            if (this.f12162e) {
                sb.append("private, ");
            }
            if (this.f12163f) {
                sb.append("public, ");
            }
            if (this.f12164g) {
                sb.append("must-revalidate, ");
            }
            if (this.f12165h != -1) {
                sb.append("max-stale=");
                sb.append(this.f12165h);
                sb.append(", ");
            }
            if (this.f12166i != -1) {
                sb.append("min-fresh=");
                sb.append(this.f12166i);
                sb.append(", ");
            }
            if (this.f12167j) {
                sb.append("only-if-cached, ");
            }
            if (this.f12168k) {
                sb.append("no-transform, ");
            }
            if (this.f12169l) {
                sb.append("immutable, ");
            }
            if (sb.length() == 0) {
                str = "";
            } else {
                sb.delete(sb.length() - 2, sb.length());
                str = sb.toString();
            }
            this.f12170m = str;
        }
        return str;
    }
}
