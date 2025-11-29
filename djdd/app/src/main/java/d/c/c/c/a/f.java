package d.c.c.c.a;

import a.b.a.g0;
import android.content.Context;

/* compiled from: CrashANRHandler.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: b  reason: collision with root package name */
    private static volatile f f7508b;

    /* renamed from: a  reason: collision with root package name */
    private final c f7509a;

    private f(@g0 Context context) {
        this.f7509a = new c(context);
    }

    public static f a(Context context) {
        if (f7508b == null) {
            synchronized (f.class) {
                if (f7508b == null) {
                    f7508b = new f(context);
                }
            }
        }
        return f7508b;
    }

    public void a() {
        this.f7509a.a();
    }
}
