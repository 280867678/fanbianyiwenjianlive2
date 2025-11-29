package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import com.blankj.utilcode.util.i1;
import java.io.File;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/* compiled from: CrashUtils.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    private static final String f3633a = System.getProperty("file.separator");

    /* renamed from: b  reason: collision with root package name */
    private static final Thread.UncaughtExceptionHandler f3634b = Thread.getDefaultUncaughtExceptionHandler();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CrashUtils.java */
    /* loaded from: classes.dex */
    public static class a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f3635a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f3636b;

        a(c cVar, String str) {
            this.f3635a = cVar;
            this.f3636b = str;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
            if (thread == null) {
                throw new NullPointerException("Argument 't' of type Thread (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            } else if (th != null) {
                String format = new SimpleDateFormat("yyyy_MM_dd-HH_mm_ss").format(new Date());
                b bVar = new b(format, th, null);
                c cVar = this.f3635a;
                if (cVar != null) {
                    cVar.a(bVar);
                }
                i1.a(this.f3636b + format + ".txt", bVar.toString(), true);
                if (u.f3634b != null) {
                    u.f3634b.uncaughtException(thread, th);
                }
            } else {
                throw new NullPointerException("Argument 'e' of type Throwable (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }
    }

    /* compiled from: CrashUtils.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private i1.a f3637a;

        /* renamed from: b  reason: collision with root package name */
        private Throwable f3638b;

        /* synthetic */ b(String str, Throwable th, a aVar) {
            this(str, th);
        }

        public final void a(Map<String, String> map) {
            this.f3637a.a(map);
        }

        public String toString() {
            return this.f3637a.toString() + i1.a(this.f3638b);
        }

        private b(String str, Throwable th) {
            this.f3638b = th;
            this.f3637a = new i1.a("Crash");
            this.f3637a.a("Time Of Crash", str);
        }

        public final void a(String str, String str2) {
            this.f3637a.b(str, str2);
        }

        public final Throwable a() {
            return this.f3638b;
        }
    }

    /* compiled from: CrashUtils.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(b bVar);
    }

    private u() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void b() {
        a("");
    }

    public static void a(@NonNull File file) {
        if (file != null) {
            b(file.getAbsolutePath(), null);
            return;
        }
        throw new NullPointerException("Argument 'crashDir' of type File (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void b(String str, c cVar) {
        if (i1.n(str)) {
            if (!i1.q() || g1.a().getExternalFilesDir(null) == null) {
                str = g1.a().getFilesDir() + f3633a + "crash" + f3633a;
            } else {
                str = g1.a().getExternalFilesDir(null) + f3633a + "crash" + f3633a;
            }
        } else if (!str.endsWith(f3633a)) {
            str = str + f3633a;
        }
        Thread.setDefaultUncaughtExceptionHandler(a(str, cVar));
    }

    public static void a(String str) {
        b(str, null);
    }

    public static void a(c cVar) {
        b("", cVar);
    }

    public static void a(@NonNull File file, c cVar) {
        if (file != null) {
            b(file.getAbsolutePath(), cVar);
            return;
        }
        throw new NullPointerException("Argument 'crashDir' of type File (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private static Thread.UncaughtExceptionHandler a(String str, c cVar) {
        return new a(cVar, str);
    }
}
