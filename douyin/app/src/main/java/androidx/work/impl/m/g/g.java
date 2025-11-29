package androidx.work.impl.m.g;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.impl.utils.t.a;

/* compiled from: Trackers.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class g {
    private static g e;

    /* renamed from: a  reason: collision with root package name */
    private a f2268a;

    /* renamed from: b  reason: collision with root package name */
    private b f2269b;

    /* renamed from: c  reason: collision with root package name */
    private e f2270c;

    /* renamed from: d  reason: collision with root package name */
    private f f2271d;

    private g(@NonNull Context context, @NonNull a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f2268a = new a(applicationContext, aVar);
        this.f2269b = new b(applicationContext, aVar);
        this.f2270c = new e(applicationContext, aVar);
        this.f2271d = new f(applicationContext, aVar);
    }

    @NonNull
    public static synchronized g a(Context context, a aVar) {
        g gVar;
        synchronized (g.class) {
            if (e == null) {
                e = new g(context, aVar);
            }
            gVar = e;
        }
        return gVar;
    }

    @NonNull
    public b b() {
        return this.f2269b;
    }

    @NonNull
    public e c() {
        return this.f2270c;
    }

    @NonNull
    public f d() {
        return this.f2271d;
    }

    @VisibleForTesting
    public static synchronized void a(@NonNull g gVar) {
        synchronized (g.class) {
            e = gVar;
        }
    }

    @NonNull
    public a a() {
        return this.f2268a;
    }
}
