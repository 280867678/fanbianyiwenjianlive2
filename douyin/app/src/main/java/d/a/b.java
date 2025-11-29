package d.a;

import android.os.Build;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Timber.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final c[] f9789a = new c[0];

    /* renamed from: b  reason: collision with root package name */
    private static final List<c> f9790b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    static volatile c[] f9791c = f9789a;

    /* renamed from: d  reason: collision with root package name */
    private static final c f9792d = new a();

    /* compiled from: Timber.java */
    /* loaded from: classes2.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final ThreadLocal<String> f9796a = new ThreadLocal<>();

        @Nullable
        String a() {
            String str = this.f9796a.get();
            if (str != null) {
                this.f9796a.remove();
            }
            return str;
        }

        protected abstract void a(int i, @Nullable String str, @NotNull String str2, @Nullable Throwable th);

        @Deprecated
        protected boolean a(int i) {
            return true;
        }

        public void b(String str, Object... objArr) {
            b(6, null, str, objArr);
        }

        public void c(Throwable th, String str, Object... objArr) {
            b(4, th, str, objArr);
        }

        public void d(Throwable th, String str, Object... objArr) {
            b(2, th, str, objArr);
        }

        public void e(String str, Object... objArr) {
            b(2, null, str, objArr);
        }

        public void f(String str, Object... objArr) {
            b(5, null, str, objArr);
        }

        public void g(String str, Object... objArr) {
            b(7, null, str, objArr);
        }

        private String g(Throwable th) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }

        public void b(Throwable th, String str, Object... objArr) {
            b(6, th, str, objArr);
        }

        public void c(Throwable th) {
            b(4, th, null, new Object[0]);
        }

        public void d(Throwable th) {
            b(2, th, null, new Object[0]);
        }

        public void e(Throwable th, String str, Object... objArr) {
            b(5, th, str, objArr);
        }

        public void f(Throwable th, String str, Object... objArr) {
            b(7, th, str, objArr);
        }

        public void a(String str, Object... objArr) {
            b(3, null, str, objArr);
        }

        public void b(Throwable th) {
            b(6, th, null, new Object[0]);
        }

        protected String c(@NotNull String str, @NotNull Object[] objArr) {
            return String.format(str, objArr);
        }

        public void d(String str, Object... objArr) {
            b(4, null, str, objArr);
        }

        public void e(Throwable th) {
            b(5, th, null, new Object[0]);
        }

        public void f(Throwable th) {
            b(7, th, null, new Object[0]);
        }

        private void b(int i, Throwable th, String str, Object... objArr) {
            String a2 = a();
            if (a(a2, i)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    if (objArr != null && objArr.length > 0) {
                        str = c(str, objArr);
                    }
                    if (th != null) {
                        str = str + "\n" + g(th);
                    }
                } else if (th != null) {
                    str = g(th);
                } else {
                    return;
                }
                a(i, a2, str, th);
            }
        }

        public void a(Throwable th, String str, Object... objArr) {
            b(3, th, str, objArr);
        }

        public void a(Throwable th) {
            b(3, th, null, new Object[0]);
        }

        public void a(int i, String str, Object... objArr) {
            b(i, null, str, objArr);
        }

        public void a(int i, Throwable th, String str, Object... objArr) {
            b(i, th, str, objArr);
        }

        public void a(int i, Throwable th) {
            b(i, th, null, new Object[0]);
        }

        protected boolean a(@Nullable String str, int i) {
            return a(i);
        }
    }

    private b() {
        throw new AssertionError("No instances.");
    }

    public static void a(@NonNls String str, Object... objArr) {
        f9792d.a(str, objArr);
    }

    public static void b(@NonNls String str, Object... objArr) {
        f9792d.b(str, objArr);
    }

    public static void c(@NonNls String str, Object... objArr) {
        f9792d.d(str, objArr);
    }

    public static void d(@NonNls String str, Object... objArr) {
        f9792d.e(str, objArr);
    }

    public static void e(@NonNls String str, Object... objArr) {
        f9792d.f(str, objArr);
    }

    public static void f(@NonNls String str, Object... objArr) {
        f9792d.g(str, objArr);
    }

    public static void a(Throwable th, @NonNls String str, Object... objArr) {
        f9792d.a(th, str, objArr);
    }

    public static void b(Throwable th, @NonNls String str, Object... objArr) {
        f9792d.b(th, str, objArr);
    }

    public static void c(Throwable th, @NonNls String str, Object... objArr) {
        f9792d.c(th, str, objArr);
    }

    public static void d(Throwable th, @NonNls String str, Object... objArr) {
        f9792d.d(th, str, objArr);
    }

    public static void e(Throwable th, @NonNls String str, Object... objArr) {
        f9792d.e(th, str, objArr);
    }

    public static void f(Throwable th, @NonNls String str, Object... objArr) {
        f9792d.f(th, str, objArr);
    }

    /* compiled from: Timber.java */
    /* loaded from: classes2.dex */
    static class a extends c {
        a() {
        }

        @Override // d.a.b.c
        public void a(String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.a(str, objArr);
            }
        }

        @Override // d.a.b.c
        public void b(String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.b(str, objArr);
            }
        }

        @Override // d.a.b.c
        public void c(Throwable th, String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.c(th, str, objArr);
            }
        }

        @Override // d.a.b.c
        public void d(Throwable th, String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.d(th, str, objArr);
            }
        }

        @Override // d.a.b.c
        public void e(String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.e(str, objArr);
            }
        }

        @Override // d.a.b.c
        public void f(String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.f(str, objArr);
            }
        }

        @Override // d.a.b.c
        public void g(String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.g(str, objArr);
            }
        }

        @Override // d.a.b.c
        public void a(Throwable th, String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.a(th, str, objArr);
            }
        }

        @Override // d.a.b.c
        public void b(Throwable th, String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.b(th, str, objArr);
            }
        }

        @Override // d.a.b.c
        public void c(Throwable th) {
            for (c cVar : b.f9791c) {
                cVar.c(th);
            }
        }

        @Override // d.a.b.c
        public void d(Throwable th) {
            for (c cVar : b.f9791c) {
                cVar.d(th);
            }
        }

        @Override // d.a.b.c
        public void e(Throwable th, String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.e(th, str, objArr);
            }
        }

        @Override // d.a.b.c
        public void f(Throwable th, String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.f(th, str, objArr);
            }
        }

        @Override // d.a.b.c
        public void a(Throwable th) {
            for (c cVar : b.f9791c) {
                cVar.a(th);
            }
        }

        @Override // d.a.b.c
        public void b(Throwable th) {
            for (c cVar : b.f9791c) {
                cVar.b(th);
            }
        }

        @Override // d.a.b.c
        public void d(String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.d(str, objArr);
            }
        }

        @Override // d.a.b.c
        public void e(Throwable th) {
            for (c cVar : b.f9791c) {
                cVar.e(th);
            }
        }

        @Override // d.a.b.c
        public void f(Throwable th) {
            for (c cVar : b.f9791c) {
                cVar.f(th);
            }
        }

        @Override // d.a.b.c
        public void a(int i, String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.a(i, str, objArr);
            }
        }

        @Override // d.a.b.c
        public void a(int i, Throwable th, String str, Object... objArr) {
            for (c cVar : b.f9791c) {
                cVar.a(i, th, str, objArr);
            }
        }

        @Override // d.a.b.c
        public void a(int i, Throwable th) {
            for (c cVar : b.f9791c) {
                cVar.a(i, th);
            }
        }

        @Override // d.a.b.c
        protected void a(int i, String str, @NotNull String str2, Throwable th) {
            throw new AssertionError("Missing override for log method.");
        }
    }

    public static void a(Throwable th) {
        f9792d.a(th);
    }

    public static void b(Throwable th) {
        f9792d.b(th);
    }

    public static void c(Throwable th) {
        f9792d.c(th);
    }

    public static void d(Throwable th) {
        f9792d.d(th);
    }

    public static void e(Throwable th) {
        f9792d.e(th);
    }

    public static void f(Throwable th) {
        f9792d.f(th);
    }

    public static void a(int i, @NonNls String str, Object... objArr) {
        f9792d.a(i, str, objArr);
    }

    public static void b(@NotNull c cVar) {
        synchronized (f9790b) {
            if (f9790b.remove(cVar)) {
                f9791c = (c[]) f9790b.toArray(new c[f9790b.size()]);
            } else {
                throw new IllegalArgumentException("Cannot uproot tree which is not planted: " + cVar);
            }
        }
    }

    public static int c() {
        int size;
        synchronized (f9790b) {
            size = f9790b.size();
        }
        return size;
    }

    public static void d() {
        synchronized (f9790b) {
            f9790b.clear();
            f9791c = f9789a;
        }
    }

    public static void a(int i, Throwable th, @NonNls String str, Object... objArr) {
        f9792d.a(i, th, str, objArr);
    }

    public static void a(int i, Throwable th) {
        f9792d.a(i, th);
    }

    /* compiled from: Timber.java */
    /* renamed from: d.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0365b extends c {

        /* renamed from: b  reason: collision with root package name */
        private static final int f9793b = 4000;

        /* renamed from: c  reason: collision with root package name */
        private static final int f9794c = 23;

        /* renamed from: d  reason: collision with root package name */
        private static final int f9795d = 5;
        private static final Pattern e = Pattern.compile("(\\$\\d+)+$");

        @Nullable
        protected String a(@NotNull StackTraceElement stackTraceElement) {
            String className = stackTraceElement.getClassName();
            Matcher matcher = e.matcher(className);
            if (matcher.find()) {
                className = matcher.replaceAll("");
            }
            String substring = className.substring(className.lastIndexOf(46) + 1);
            return (substring.length() <= 23 || Build.VERSION.SDK_INT >= 24) ? substring : substring.substring(0, 23);
        }

        @Override // d.a.b.c
        final String a() {
            String a2 = super.a();
            if (a2 != null) {
                return a2;
            }
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length > 5) {
                return a(stackTrace[5]);
            }
            throw new IllegalStateException("Synthetic stacktrace didn't have enough elements: are you using proguard?");
        }

        @Override // d.a.b.c
        protected void a(int i, String str, @NotNull String str2, Throwable th) {
            int min;
            if (str2.length() >= 4000) {
                int i2 = 0;
                int length = str2.length();
                while (i2 < length) {
                    int indexOf = str2.indexOf(10, i2);
                    if (indexOf == -1) {
                        indexOf = length;
                    }
                    while (true) {
                        min = Math.min(indexOf, i2 + 4000);
                        String substring = str2.substring(i2, min);
                        if (i == 7) {
                            Log.wtf(str, substring);
                        } else {
                            Log.println(i, str, substring);
                        }
                        if (min >= indexOf) {
                            break;
                        }
                        i2 = min;
                    }
                    i2 = min + 1;
                }
            } else if (i == 7) {
                Log.wtf(str, str2);
            } else {
                Log.println(i, str, str2);
            }
        }
    }

    @NotNull
    public static c a() {
        return f9792d;
    }

    @NotNull
    public static c a(String str) {
        for (c cVar : f9791c) {
            cVar.f9796a.set(str);
        }
        return f9792d;
    }

    @NotNull
    public static List<c> b() {
        List<c> unmodifiableList;
        synchronized (f9790b) {
            unmodifiableList = Collections.unmodifiableList(new ArrayList(f9790b));
        }
        return unmodifiableList;
    }

    public static void a(@NotNull c cVar) {
        if (cVar == null) {
            throw new NullPointerException("tree == null");
        } else if (cVar != f9792d) {
            synchronized (f9790b) {
                f9790b.add(cVar);
                f9791c = (c[]) f9790b.toArray(new c[f9790b.size()]);
            }
        } else {
            throw new IllegalArgumentException("Cannot plant Timber into itself.");
        }
    }

    public static void a(@NotNull c... cVarArr) {
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                if (cVar == null) {
                    throw new NullPointerException("trees contains null");
                } else if (cVar == f9792d) {
                    throw new IllegalArgumentException("Cannot plant Timber into itself.");
                }
            }
            synchronized (f9790b) {
                Collections.addAll(f9790b, cVarArr);
                f9791c = (c[]) f9790b.toArray(new c[f9790b.size()]);
            }
            return;
        }
        throw new NullPointerException("trees == null");
    }
}
