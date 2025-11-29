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
        public void mo43901a(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43901a(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        public void mo43899a(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43899a(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        public void mo43900a(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43900a(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: b */
        public void mo43897b(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43897b(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: b */
        public void mo43895b(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43895b(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: b */
        public void mo43896b(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43896b(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: c */
        public void mo43894c(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43894c(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: c */
        public void mo43892c(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43892c(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: c */
        public void mo43893c(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43893c(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: d */
        public void mo43891d(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43891d(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: d */
        public void mo43889d(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43889d(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: d */
        public void mo43890d(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43890d(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: e */
        public void mo43888e(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43888e(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: e */
        public void mo43886e(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43886e(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: e */
        public void mo43887e(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43887e(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: f */
        public void mo43885f(String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43885f(str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: f */
        public void mo43883f(Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43883f(th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: f */
        public void mo43884f(Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43884f(th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        public void mo43905a(int i, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43905a(i, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        public void mo43903a(int i, Throwable th, String str, Object... objArr) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43903a(i, th, str, objArr);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        public void mo43904a(int i, Throwable th) {
            for (AbstractC0002b bVar : Timber.f0a) {
                bVar.mo43904a(i, th);
            }
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        protected void mo43906a(int i, String str, @NotNull String str2, Throwable th) {
            throw new AssertionError("Missing override for log method.");
        }
    };

    /* renamed from: a */
    public static void m43932a(@NonNls String str, Object... objArr) {
        f3d.mo43901a(str, objArr);
    }

    /* renamed from: a */
    public static void m43930a(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo43899a(th, str, objArr);
    }

    /* renamed from: a */
    public static void m43931a(Throwable th) {
        f3d.mo43900a(th);
    }

    /* renamed from: b */
    public static void m43926b(@NonNls String str, Object... objArr) {
        f3d.mo43897b(str, objArr);
    }

    /* renamed from: b */
    public static void m43924b(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo43895b(th, str, objArr);
    }

    /* renamed from: b */
    public static void m43925b(Throwable th) {
        f3d.mo43896b(th);
    }

    /* renamed from: c */
    public static void m43922c(@NonNls String str, Object... objArr) {
        f3d.mo43894c(str, objArr);
    }

    /* renamed from: c */
    public static void m43920c(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo43892c(th, str, objArr);
    }

    /* renamed from: c */
    public static void m43921c(Throwable th) {
        f3d.mo43893c(th);
    }

    /* renamed from: d */
    public static void m43918d(@NonNls String str, Object... objArr) {
        f3d.mo43891d(str, objArr);
    }

    /* renamed from: d */
    public static void m43916d(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo43889d(th, str, objArr);
    }

    /* renamed from: d */
    public static void m43917d(Throwable th) {
        f3d.mo43890d(th);
    }

    /* renamed from: e */
    public static void m43915e(@NonNls String str, Object... objArr) {
        f3d.mo43888e(str, objArr);
    }

    /* renamed from: e */
    public static void m43913e(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo43886e(th, str, objArr);
    }

    /* renamed from: e */
    public static void m43914e(Throwable th) {
        f3d.mo43887e(th);
    }

    /* renamed from: f */
    public static void m43912f(@NonNls String str, Object... objArr) {
        f3d.mo43885f(str, objArr);
    }

    /* renamed from: f */
    public static void m43910f(Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo43883f(th, str, objArr);
    }

    /* renamed from: f */
    public static void m43911f(Throwable th) {
        f3d.mo43884f(th);
    }

    /* renamed from: a */
    public static void m43937a(int i, @NonNls String str, Object... objArr) {
        f3d.mo43905a(i, str, objArr);
    }

    /* renamed from: a */
    public static void m43935a(int i, Throwable th, @NonNls String str, Object... objArr) {
        f3d.mo43903a(i, th, str, objArr);
    }

    /* renamed from: a */
    public static void m43936a(int i, Throwable th) {
        f3d.mo43904a(i, th);
    }

    @NotNull
    /* renamed from: a */
    public static AbstractC0002b m43938a() {
        return f3d;
    }

    @NotNull
    /* renamed from: a */
    public static AbstractC0002b m43933a(String str) {
        for (AbstractC0002b bVar : f0a) {
            bVar.f8a.set(str);
        }
        return f3d;
    }

    /* renamed from: a */
    public static void m43934a(@NotNull AbstractC0002b bVar) {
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
    public static void m43929a(@NotNull AbstractC0002b... bVarArr) {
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
    public static void m43927b(@NotNull AbstractC0002b bVar) {
        synchronized (f2c) {
            if (f2c.remove(bVar)) {
                f0a = (AbstractC0002b[]) f2c.toArray(new AbstractC0002b[f2c.size()]);
            } else {
                throw new IllegalArgumentException("Cannot uproot tree which is not planted: " + bVar);
            }
        }
    }

    /* renamed from: b */
    public static void m43928b() {
        synchronized (f2c) {
            f2c.clear();
            f0a = f1b;
        }
    }

    @NotNull
    /* renamed from: c */
    public static List<AbstractC0002b> m43923c() {
        List<AbstractC0002b> unmodifiableList;
        synchronized (f2c) {
            unmodifiableList = Collections.unmodifiableList(new ArrayList(f2c));
        }
        return unmodifiableList;
    }

    /* renamed from: d */
    public static int m43919d() {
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
        protected abstract void mo43906a(int i, @Nullable String str, @NotNull String str2, @Nullable Throwable th);

        @Deprecated
        /* renamed from: a */
        protected boolean m43907a(int i) {
            return true;
        }

        @Nullable
        /* renamed from: a */
        String mo43908a() {
            String str = this.f8a.get();
            if (str != null) {
                this.f8a.remove();
            }
            return str;
        }

        /* renamed from: a */
        public void mo43901a(String str, Object... objArr) {
            m43898b(2, null, str, objArr);
        }

        /* renamed from: a */
        public void mo43899a(Throwable th, String str, Object... objArr) {
            m43898b(2, th, str, objArr);
        }

        /* renamed from: a */
        public void mo43900a(Throwable th) {
            m43898b(2, th, null, new Object[0]);
        }

        /* renamed from: b */
        public void mo43897b(String str, Object... objArr) {
            m43898b(3, null, str, objArr);
        }

        /* renamed from: b */
        public void mo43895b(Throwable th, String str, Object... objArr) {
            m43898b(3, th, str, objArr);
        }

        /* renamed from: b */
        public void mo43896b(Throwable th) {
            m43898b(3, th, null, new Object[0]);
        }

        /* renamed from: c */
        public void mo43894c(String str, Object... objArr) {
            m43898b(4, null, str, objArr);
        }

        /* renamed from: c */
        public void mo43892c(Throwable th, String str, Object... objArr) {
            m43898b(4, th, str, objArr);
        }

        /* renamed from: c */
        public void mo43893c(Throwable th) {
            m43898b(4, th, null, new Object[0]);
        }

        /* renamed from: d */
        public void mo43891d(String str, Object... objArr) {
            m43898b(5, null, str, objArr);
        }

        /* renamed from: d */
        public void mo43889d(Throwable th, String str, Object... objArr) {
            m43898b(5, th, str, objArr);
        }

        /* renamed from: d */
        public void mo43890d(Throwable th) {
            m43898b(5, th, null, new Object[0]);
        }

        /* renamed from: e */
        public void mo43888e(String str, Object... objArr) {
            m43898b(6, null, str, objArr);
        }

        /* renamed from: e */
        public void mo43886e(Throwable th, String str, Object... objArr) {
            m43898b(6, th, str, objArr);
        }

        /* renamed from: e */
        public void mo43887e(Throwable th) {
            m43898b(6, th, null, new Object[0]);
        }

        /* renamed from: f */
        public void mo43885f(String str, Object... objArr) {
            m43898b(7, null, str, objArr);
        }

        /* renamed from: f */
        public void mo43883f(Throwable th, String str, Object... objArr) {
            m43898b(7, th, str, objArr);
        }

        /* renamed from: f */
        public void mo43884f(Throwable th) {
            m43898b(7, th, null, new Object[0]);
        }

        /* renamed from: a */
        public void mo43905a(int i, String str, Object... objArr) {
            m43898b(i, null, str, objArr);
        }

        /* renamed from: a */
        public void mo43903a(int i, Throwable th, String str, Object... objArr) {
            m43898b(i, th, str, objArr);
        }

        /* renamed from: a */
        public void mo43904a(int i, Throwable th) {
            m43898b(i, th, null, new Object[0]);
        }

        /* renamed from: a */
        protected boolean m43902a(@Nullable String str, int i) {
            return m43907a(i);
        }

        /* renamed from: b */
        private void m43898b(int i, Throwable th, String str, Object... objArr) {
            String a = mo43908a();
            if (m43902a(a, i)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    if (objArr != null && objArr.length > 0) {
                        str = m43882g(str, objArr);
                    }
                    if (th != null) {
                        str = str + "\n" + m43881g(th);
                    }
                } else if (th != null) {
                    str = m43881g(th);
                } else {
                    return;
                }
                mo43906a(i, a, str, th);
            }
        }

        /* renamed from: g */
        protected String m43882g(@NotNull String str, @NotNull Object[] objArr) {
            return String.format(str, objArr);
        }

        /* renamed from: g */
        private String m43881g(Throwable th) {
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
        protected String m43909a(@NotNull StackTraceElement stackTraceElement) {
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
        final String mo43908a() {
            String a = super.mo43908a();
            if (a != null) {
                return a;
            }
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length > 5) {
                return m43909a(stackTrace[5]);
            }
            throw new IllegalStateException("Synthetic stacktrace didn't have enough elements: are you using proguard?");
        }

        @Override // p000a.p001a.Timber.AbstractC0002b
        /* renamed from: a */
        protected void mo43906a(int i, String str, @NotNull String str2, Throwable th) {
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
