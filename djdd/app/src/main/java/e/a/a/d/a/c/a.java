package e.a.a.d.a.c;

import android.net.Uri;
import e.a.a.d.c.c.b;
import java.io.InputStream;

/* compiled from: AcFunDanmakuLoader.java */
/* loaded from: classes.dex */
public class a implements e.a.a.d.a.a {

    /* renamed from: b  reason: collision with root package name */
    private static volatile a f11205b;

    /* renamed from: a  reason: collision with root package name */
    private b f11206a;

    private a() {
    }

    public static e.a.a.d.a.a a() {
        if (f11205b == null) {
            synchronized (a.class) {
                if (f11205b == null) {
                    f11205b = new a();
                }
            }
        }
        return f11205b;
    }

    @Override // e.a.a.d.a.a
    public b c() {
        return this.f11206a;
    }

    @Override // e.a.a.d.a.a
    public void a(String str) throws e.a.a.d.a.b {
        try {
            this.f11206a = new b(Uri.parse(str));
        } catch (Exception e2) {
            throw new e.a.a.d.a.b(e2);
        }
    }

    @Override // e.a.a.d.a.a
    public void a(InputStream inputStream) throws e.a.a.d.a.b {
        try {
            this.f11206a = new b(inputStream);
        } catch (Exception e2) {
            throw new e.a.a.d.a.b(e2);
        }
    }
}
