package pl.droidsonroids.gif;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.content.Context;
import com.stub.StubApp;

/* compiled from: LibraryLoader.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    static final String f13217a = "pl_droidsonroids_gif_surface";

    /* renamed from: b  reason: collision with root package name */
    static final String f13218b = "pl_droidsonroids_gif";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c  reason: collision with root package name */
    private static Context f13219c;

    private n() {
    }

    public static void a(@g0 Context context) {
        f13219c = StubApp.getOrigApplicationContext(context.getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Context context) {
        try {
            System.loadLibrary(f13218b);
        } catch (UnsatisfiedLinkError unused) {
            if (context == null) {
                context = a();
            }
            r.a(context);
        }
    }

    private static Context a() {
        if (f13219c == null) {
            try {
                f13219c = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception e2) {
                throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e2);
            }
        }
        return f13219c;
    }
}
