package c.a.b.j;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f2641a;

    /* renamed from: b  reason: collision with root package name */
    private final String f2642b;

    /* renamed from: c  reason: collision with root package name */
    private final long f2643c;

    public a(String str, String str2, long j) {
        this.f2641a = str;
        this.f2642b = str2;
        this.f2643c = j;
    }

    public String a() {
        return this.f2641a;
    }

    public String b() {
        return this.f2642b;
    }

    public long c() {
        return this.f2643c;
    }

    public static boolean a(a aVar) {
        return aVar == null || TextUtils.isEmpty(aVar.f2641a);
    }
}
