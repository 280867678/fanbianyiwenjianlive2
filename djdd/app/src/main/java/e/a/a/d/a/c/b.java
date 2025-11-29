package e.a.a.d.a.c;

import e.a.a.d.a.a;
import java.io.InputStream;

/* compiled from: BiliDanmakuLoader.java */
/* loaded from: classes.dex */
public class b implements a {

    /* renamed from: b  reason: collision with root package name */
    private static b f11207b;

    /* renamed from: a  reason: collision with root package name */
    private e.a.a.d.c.c.a f11208a;

    private b() {
    }

    public static b a() {
        if (f11207b == null) {
            f11207b = new b();
        }
        return f11207b;
    }

    @Override // e.a.a.d.a.a
    public e.a.a.d.c.c.a c() {
        return this.f11208a;
    }

    @Override // e.a.a.d.a.a
    public void a(String str) throws e.a.a.d.a.b {
        try {
            this.f11208a = new e.a.a.d.c.c.a(str);
        } catch (Exception e2) {
            throw new e.a.a.d.a.b(e2);
        }
    }

    @Override // e.a.a.d.a.a
    public void a(InputStream inputStream) {
        this.f11208a = new e.a.a.d.c.c.a(inputStream);
    }
}
