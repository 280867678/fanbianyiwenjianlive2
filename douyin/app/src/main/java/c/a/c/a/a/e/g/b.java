package c.a.c.a.a.e.g;

import android.content.Context;
import c.a.c.a.a.e.a;
import c.a.c.a.a.e.e;
import c.a.c.a.a.e.f.c;
import c.a.c.a.a.e.f.d;

/* loaded from: classes.dex */
public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private static a f2678a;

    /* renamed from: b  reason: collision with root package name */
    private static a f2679b;

    public static a a(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (f2678a == null) {
            f2679b = e.a(context, str);
            f2678a = new b();
        }
        return f2678a;
    }

    @Override // c.a.c.a.a.e.g.a
    public c a(d dVar) {
        return c.a.c.a.a.e.f.b.a(f2679b.a(c.a.c.a.a.e.f.b.a(dVar)));
    }

    @Override // c.a.c.a.a.e.g.a
    public boolean a(String str) {
        return f2679b.a(str);
    }
}
