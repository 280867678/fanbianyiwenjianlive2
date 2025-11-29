package d.c.c.c.i.a;

import a.b.a.g0;
import a.b.a.h0;
import android.annotation.SuppressLint;
import android.content.Context;
import d.c.c.c.f;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CrashContextAssembly.java */
/* loaded from: classes.dex */
public class e {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: e  reason: collision with root package name */
    private static volatile e f7587e;

    /* renamed from: a  reason: collision with root package name */
    private Context f7588a;

    /* renamed from: b  reason: collision with root package name */
    private Map<f, c> f7589b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private b f7590c;

    /* renamed from: d  reason: collision with root package name */
    private d f7591d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CrashContextAssembly.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7592a = new int[f.values().length];

        static {
            try {
                f7592a[f.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7592a[f.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7592a[f.CUSTOM_JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private e(@g0 Context context) {
        this.f7588a = context;
        this.f7590c = new b(this.f7588a);
        this.f7591d = new d(this.f7588a);
    }

    public static e a() {
        if (f7587e != null) {
            return f7587e;
        }
        throw new IllegalArgumentException("CrashContextAssembly not init");
    }

    public static void a(Context context) {
        if (f7587e == null) {
            f7587e = new e(context);
        }
    }

    @h0
    private c a(f fVar) {
        c cVar = this.f7589b.get(fVar);
        if (cVar != null) {
            return cVar;
        }
        int i2 = a.f7592a[fVar.ordinal()];
        if (i2 == 1) {
            cVar = new g(this.f7588a, this.f7590c, this.f7591d);
        } else if (i2 == 2) {
            cVar = new d.c.c.c.i.a.a(this.f7588a, this.f7590c, this.f7591d);
        } else if (i2 == 3) {
            cVar = new f(this.f7588a, this.f7590c, this.f7591d);
        }
        if (cVar != null) {
            this.f7589b.put(fVar, cVar);
        }
        return cVar;
    }

    public d.c.c.c.e.a a(f fVar, d.c.c.c.e.a aVar) {
        c a2;
        return (fVar == null || (a2 = a(fVar)) == null) ? aVar : a2.a(aVar);
    }
}
