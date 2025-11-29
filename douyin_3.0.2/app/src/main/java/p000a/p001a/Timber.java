package p000a.p001a;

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

/* renamed from: a.a.b */
/* loaded from: classes.dex */
public final class Timber {

    /* renamed from: b */
    private static final AbstractC0002b[] f1b = new AbstractC0002b[0];

    /* renamed from: c */
    private static final List<AbstractC0002b> f2c = new ArrayList();

    /* renamed from: a */
    static volatile AbstractC0002b[] f0a = f1b;

    /* renamed from: d */
    private static final AbstractC0002b f3d = new AbstractC0002b() { // from class: a.a.b.1
        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        public void mo38967a(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38967a(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        public void mo38965a(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38965a(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        public void mo38966a(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38966a(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: b */
        public void mo38963b(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38963b(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: b */
        public void mo38961b(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38961b(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: b */
        public void mo38962b(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38962b(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: c */
        public void mo38960c(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38960c(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: c */
        public void mo38958c(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38958c(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: c */
        public void mo38959c(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38959c(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: d */
        public void mo38957d(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38957d(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: d */
        public void mo38955d(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38955d(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: d */
        public void mo38956d(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38956d(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: e */
        public void mo38954e(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38954e(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: e */
        public void mo38952e(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38952e(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: e */
        public void mo38953e(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38953e(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: f */
        public void mo38951f(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38951f(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: f */
        public void mo38949f(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38949f(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: f */
        public void mo38950f(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38950f(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        public void mo38971a(int i, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38971a(i, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        public void mo38969a(int i, Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38969a(i, th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        public void mo38970a(int i, Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo38970a(i, th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        protected void mo38972a(int i, String str, @NotNull String str2, Throwable th) {
            throw new AssertionError("Missing override for log method.");
        }
    };

    /* renamed from: a */
    public static void m38998a(@NonNls String str, Object... objArr) {
        f3d.mo38967a(str, objArr);
    }

    /* renamed from: a */
    public static void m38996a(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo38965a(th, str, objArr);
    }

    /* renamed from: a */
    public static void m38997a(Throwable th) {
        f3d.mo38966a(th);
    }

    /* renamed from: b */
    public static void m38992b(@NonNls String str, Object... objArr) {
        f3d.mo38963b(str, objArr);
    }

    /* renamed from: b */
    public static void m38990b(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo38961b(th, str, objArr);
    }

    /* renamed from: b */
    public static void m38991b(Throwable th) {
        f3d.mo38962b(th);
    }

    /* renamed from: c */
    public static void m38988c(@NonNls String str, Object... objArr) {
        f3d.mo38960c(str, objArr);
    }

    /* renamed from: c */
    public static void m38986c(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo38958c(th, str, objArr);
    }

    /* renamed from: c */
    public static void m38987c(Throwable th) {
        f3d.mo38959c(th);
    }

    /* renamed from: d */
    public static void m38984d(@NonNls String str, Object... objArr) {
        f3d.mo38957d(str, objArr);
    }

    /* renamed from: d */
    public static void m38982d(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo38955d(th, str, objArr);
    }

    /* renamed from: d */
    public static void m38983d(Throwable th) {
        f3d.mo38956d(th);
    }

    /* renamed from: e */
    public static void m38981e(@NonNls String str, Object... objArr) {
        f3d.mo38954e(str, objArr);
    }

    /* renamed from: e */
    public static void m38979e(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo38952e(th, str, objArr);
    }

    /* renamed from: e */
    public static void m38980e(Throwable th) {
        f3d.mo38953e(th);
    }

    /* renamed from: f */
    public static void m38978f(@NonNls String str, Object... objArr) {
        f3d.mo38951f(str, objArr);
    }

    /* renamed from: f */
    public static void m38976f(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo38949f(th, str, objArr);
    }

    /* renamed from: f */
    public static void m38977f(Throwable th) {
        f3d.mo38950f(th);
    }

    /* renamed from: a */
    public static void m39003a(int i, @NonNls String str, Object... objArr) {
        f3d.mo38971a(i, str, objArr);
    }

    /* renamed from: a */
    public static void m39001a(int i, Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo38969a(i, th, str, objArr);
    }

    /* renamed from: a */
    public static void m39002a(int i, Throwable th) {
        f3d.mo38970a(i, th);
    }

    @NotNull
    /* renamed from: a */
    public static AbstractC0002b m39004a() {
        return f3d;
    }

    @NotNull
    /* renamed from: a */
    public static AbstractC0002b m38999a(String str) {
        for (AbstractC0002b bVar : f0a) {
            bVar.f8a.set(str);
        }
        return f3d;
    }

    /* renamed from: a */
    public static void m39000a(@NotNull AbstractC0002b bVar) {
        if (bVar == null) {
            throw new NullPointerException("tree == null");
        } else if (bVar != f3d) {
            synchronized (f2c) {
                f2c.add(bVar);
                f0a = (AbstractC0002b[]) f2c.toArray(new AbstractC0002b[f2c.size()]);
            }
        } else {
            throw new IllegalArgumentException("Cannot plant Timber into itself.");
        }
    }

    /* renamed from: a */
    public static void m38995a(@NotNull AbstractC0002b... bVarArr) {
        if (bVarArr != null) {
            for (AbstractC0002b bVar : bVarArr) {
                if (bVar == null) {
                    throw new NullPointerException("trees contains null");
                } else if (bVar == f3d) {
                    throw new IllegalArgumentException("Cannot plant Timber into itself.");
                }
            }
            synchronized (f2c) {
                Collections.addAll(f2c, bVarArr);
                f0a = (AbstractC0002b[]) f2c.toArray(new AbstractC0002b[f2c.size()]);
            }
            return;
        }
        throw new NullPointerException("trees == null");
    }

    /* renamed from: b */
    public static void m38993b(@NotNull AbstractC0002b bVar) {
        synchronized (f2c) {
            if (f2c.remove(bVar)) {
                f0a = (AbstractC0002b[]) f2c.toArray(new AbstractC0002b[f2c.size()]);
            } else {
                throw new IllegalArgumentException("Cannot uproot tree which is not planted: " + bVar);
            }
        }
    }

    /* renamed from: b */
    public static void m38994b() {
        synchronized (f2c) {
            f2c.clear();
            f0a = f1b;
        }
    }

    @NotNull
    /* renamed from: c */
    public static List<AbstractC0002b> m38989c() {
        List<AbstractC0002b> unmodifiableList;
        synchronized (f2c) {
            unmodifiableList = Collections.unmodifiableList(new ArrayList(f2c));
        }
        return unmodifiableList;
    }

    /* renamed from: d */
    public static int m38985d() {
        int size;
        synchronized (f2c) {
            size = f2c.size();
        }
        return size;
    }

    private Timber() {
        throw new AssertionError("No instances.");
    }

    /* compiled from: Timber.java */
    /* renamed from: a.a.b$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0002b {

        /* renamed from: a */
        final ThreadLocal<String> f8a = new ThreadLocal<>();

        /* renamed from: a */
        protected abstract void mo38972a(int i, @Nullable String str, @NotNull String str2, @Nullable Throwable th);

        @Deprecated
        /* renamed from: a */
        protected boolean m38973a(int i) {
            return true;
        }

        @Nullable
        /* renamed from: a */
        String mo38974a() {
            String str = this.f8a.get();
            if (str != null) {
                this.f8a.remove();
            }
            return str;
        }

        /* renamed from: a */
        public void mo38967a(String str, Object... objArr) {
            m38964b(2, null, str, objArr);
        }

        /* renamed from: a */
        public void mo38965a(Throwable th, String str, Object... objArr) {
            m38964b(2, th, str, objArr);
        }

        /* renamed from: a */
        public void mo38966a(Throwable th) {
            m38964b(2, th, null, new Object[0]);
        }

        /* renamed from: b */
        public void mo38963b(String str, Object... objArr) {
            m38964b(3, null, str, objArr);
        }

        /* renamed from: b */
        public void mo38961b(Throwable th, String str, Object... objArr) {
            m38964b(3, th, str, objArr);
        }

        /* renamed from: b */
        public void mo38962b(Throwable th) {
            m38964b(3, th, null, new Object[0]);
        }

        /* renamed from: c */
        public void mo38960c(String str, Object... objArr) {
            m38964b(4, null, str, objArr);
        }

        /* renamed from: c */
        public void mo38958c(Throwable th, String str, Object... objArr) {
            m38964b(4, th, str, objArr);
        }

        /* renamed from: c */
        public void mo38959c(Throwable th) {
            m38964b(4, th, null, new Object[0]);
        }

        /* renamed from: d */
        public void mo38957d(String str, Object... objArr) {
            m38964b(5, null, str, objArr);
        }

        /* renamed from: d */
        public void mo38955d(Throwable th, String str, Object... objArr) {
            m38964b(5, th, str, objArr);
        }

        /* renamed from: d */
        public void mo38956d(Throwable th) {
            m38964b(5, th, null, new Object[0]);
        }

        /* renamed from: e */
        public void mo38954e(String str, Object... objArr) {
            m38964b(6, null, str, objArr);
        }

        /* renamed from: e */
        public void mo38952e(Throwable th, String str, Object... objArr) {
            m38964b(6, th, str, objArr);
        }

        /* renamed from: e */
        public void mo38953e(Throwable th) {
            m38964b(6, th, null, new Object[0]);
        }

        /* renamed from: f */
        public void mo38951f(String str, Object... objArr) {
            m38964b(7, null, str, objArr);
        }

        /* renamed from: f */
        public void mo38949f(Throwable th, String str, Object... objArr) {
            m38964b(7, th, str, objArr);
        }

        /* renamed from: f */
        public void mo38950f(Throwable th) {
            m38964b(7, th, null, new Object[0]);
        }

        /* renamed from: a */
        public void mo38971a(int i, String str, Object... objArr) {
            m38964b(i, null, str, objArr);
        }

        /* renamed from: a */
        public void mo38969a(int i, Throwable th, String str, Object... objArr) {
            m38964b(i, th, str, objArr);
        }

        /* renamed from: a */
        public void mo38970a(int i, Throwable th) {
            m38964b(i, th, null, new Object[0]);
        }

        /* renamed from: a */
        protected boolean m38968a(@Nullable String str, int i) {
            return m38973a(i);
        }

        /* renamed from: b */
        private void m38964b(int i, Throwable th, String str, Object... objArr) {
            String a = mo38974a();
            if (m38968a(a, i)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    if (objArr != null && objArr.length > 0) {
                        str = m38948g(str, objArr);
                    }
                    if (th != null) {
                        str = str + "\n" + m38947g(th);
                    }
                } else if (th != null) {
                    str = m38947g(th);
                } else {
                    return;
                }
                mo38972a(i, a, str, th);
            }
        }

        /* renamed from: g */
        protected String m38948g(@NotNull String str, @NotNull Object[] objArr) {
            return String.format(str, objArr);
        }

        /* renamed from: g */
        private String m38947g(Throwable th) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }
    }

    /* compiled from: Timber.java */
    /* renamed from: a.a.b$a */
    /* loaded from: classes.dex */
    public static class C0001a extends AbstractC0002b {

        /* renamed from: b */
        private static final int f4b = 4000;

        /* renamed from: c */
        private static final int f5c = 23;

        /* renamed from: d */
        private static final int f6d = 5;

        /* renamed from: e */
        private static final Pattern f7e = Pattern.compile("(\\$\\d+)+$");

        @Nullable
        /* renamed from: a */
        protected String m38975a(@NotNull StackTraceElement stackTraceElement) {
            String className = stackTraceElement.getClassName();
            Matcher matcher = f7e.matcher(className);
            if (matcher.find()) {
                className = matcher.replaceAll("");
            }
            String substring = className.substring(className.lastIndexOf(46) + 1);
            return (substring.length() <= 23 || Build.VERSION.SDK_INT >= 24) ? substring : substring.substring(0, 23);
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        final String mo38974a() {
            String a = super.mo38974a();
            if (a != null) {
                return a;
            }
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length > 5) {
                return m38975a(stackTrace[5]);
            }
            throw new IllegalStateException("Synthetic stacktrace didn't have enough elements: are you using proguard?");
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        protected void mo38972a(int i, String str, @NotNull String str2, Throwable th) {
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
}
