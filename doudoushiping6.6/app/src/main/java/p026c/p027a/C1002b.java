package p026c.p027a;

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
import org.jetbrains.annotations.AbstractC21185c;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* renamed from: c.a.b */
/* loaded from: classes3.dex */
public final class C1002b {

    /* renamed from: b */
    private static final AbstractC1005b[] f2994b = new AbstractC1005b[0];

    /* renamed from: c */
    private static final List<AbstractC1005b> f2995c = new ArrayList();

    /* renamed from: a */
    static volatile AbstractC1005b[] f2993a = f2994b;

    /* renamed from: d */
    private static final AbstractC1005b f2996d = new AbstractC1005b() { // from class: c.a.b.1
        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: a */
        public void mo70359a(String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70359a(str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: a */
        public void mo70357a(Throwable th, String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70357a(th, str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: a */
        public void mo70358a(Throwable th) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70358a(th);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: b */
        public void mo70355b(String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70355b(str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: b */
        public void mo70353b(Throwable th, String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70353b(th, str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: b */
        public void mo70354b(Throwable th) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70354b(th);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: c */
        public void mo70352c(String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70352c(str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: c */
        public void mo70350c(Throwable th, String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70350c(th, str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: c */
        public void mo70351c(Throwable th) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70351c(th);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: d */
        public void mo70349d(String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70349d(str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: d */
        public void mo70347d(Throwable th, String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70347d(th, str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: d */
        public void mo70348d(Throwable th) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70348d(th);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: e */
        public void mo70346e(String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70346e(str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: e */
        public void mo70344e(Throwable th, String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70344e(th, str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: e */
        public void mo70345e(Throwable th) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70345e(th);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: f */
        public void mo70343f(String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70343f(str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: f */
        public void mo70341f(Throwable th, String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70341f(th, str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: f */
        public void mo70342f(Throwable th) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70342f(th);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: a */
        public void mo70363a(int i, String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70363a(i, str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: a */
        public void mo70361a(int i, Throwable th, String str, Object... objArr) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70361a(i, th, str, objArr);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: a */
        public void mo70362a(int i, Throwable th) {
            for (AbstractC1005b bVar : C1002b.f2993a) {
                bVar.mo70362a(i, th);
            }
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: a */
        protected void mo70364a(int i, String str, @AbstractC21186d String str2, Throwable th) {
            throw new AssertionError("Missing override for log method.");
        }
    };

    /* renamed from: a */
    public static void m70390a(@AbstractC21185c String str, Object... objArr) {
        f2996d.mo70359a(str, objArr);
    }

    /* renamed from: a */
    public static void m70388a(Throwable th, @AbstractC21185c String str, Object... objArr) {
        f2996d.mo70357a(th, str, objArr);
    }

    /* renamed from: a */
    public static void m70389a(Throwable th) {
        f2996d.mo70358a(th);
    }

    /* renamed from: b */
    public static void m70384b(@AbstractC21185c String str, Object... objArr) {
        f2996d.mo70355b(str, objArr);
    }

    /* renamed from: b */
    public static void m70382b(Throwable th, @AbstractC21185c String str, Object... objArr) {
        f2996d.mo70353b(th, str, objArr);
    }

    /* renamed from: b */
    public static void m70383b(Throwable th) {
        f2996d.mo70354b(th);
    }

    /* renamed from: c */
    public static void m70380c(@AbstractC21185c String str, Object... objArr) {
        f2996d.mo70352c(str, objArr);
    }

    /* renamed from: c */
    public static void m70378c(Throwable th, @AbstractC21185c String str, Object... objArr) {
        f2996d.mo70350c(th, str, objArr);
    }

    /* renamed from: c */
    public static void m70379c(Throwable th) {
        f2996d.mo70351c(th);
    }

    /* renamed from: d */
    public static void m70376d(@AbstractC21185c String str, Object... objArr) {
        f2996d.mo70349d(str, objArr);
    }

    /* renamed from: d */
    public static void m70374d(Throwable th, @AbstractC21185c String str, Object... objArr) {
        f2996d.mo70347d(th, str, objArr);
    }

    /* renamed from: d */
    public static void m70375d(Throwable th) {
        f2996d.mo70348d(th);
    }

    /* renamed from: e */
    public static void m70373e(@AbstractC21185c String str, Object... objArr) {
        f2996d.mo70346e(str, objArr);
    }

    /* renamed from: e */
    public static void m70371e(Throwable th, @AbstractC21185c String str, Object... objArr) {
        f2996d.mo70344e(th, str, objArr);
    }

    /* renamed from: e */
    public static void m70372e(Throwable th) {
        f2996d.mo70345e(th);
    }

    /* renamed from: f */
    public static void m70370f(@AbstractC21185c String str, Object... objArr) {
        f2996d.mo70343f(str, objArr);
    }

    /* renamed from: f */
    public static void m70368f(Throwable th, @AbstractC21185c String str, Object... objArr) {
        f2996d.mo70341f(th, str, objArr);
    }

    /* renamed from: f */
    public static void m70369f(Throwable th) {
        f2996d.mo70342f(th);
    }

    /* renamed from: a */
    public static void m70395a(int i, @AbstractC21185c String str, Object... objArr) {
        f2996d.mo70363a(i, str, objArr);
    }

    /* renamed from: a */
    public static void m70393a(int i, Throwable th, @AbstractC21185c String str, Object... objArr) {
        f2996d.mo70361a(i, th, str, objArr);
    }

    /* renamed from: a */
    public static void m70394a(int i, Throwable th) {
        f2996d.mo70362a(i, th);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static AbstractC1005b m70396a() {
        return f2996d;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static AbstractC1005b m70391a(String str) {
        for (AbstractC1005b bVar : f2993a) {
            bVar.f3001a.set(str);
        }
        return f2996d;
    }

    /* renamed from: a */
    public static void m70392a(@AbstractC21186d AbstractC1005b bVar) {
        if (bVar == null) {
            throw new NullPointerException("tree == null");
        } else if (bVar != f2996d) {
            synchronized (f2995c) {
                f2995c.add(bVar);
                f2993a = (AbstractC1005b[]) f2995c.toArray(new AbstractC1005b[f2995c.size()]);
            }
        } else {
            throw new IllegalArgumentException("Cannot plant Timber into itself.");
        }
    }

    /* renamed from: a */
    public static void m70387a(@AbstractC21186d AbstractC1005b... bVarArr) {
        if (bVarArr != null) {
            for (AbstractC1005b bVar : bVarArr) {
                if (bVar == null) {
                    throw new NullPointerException("trees contains null");
                } else if (bVar == f2996d) {
                    throw new IllegalArgumentException("Cannot plant Timber into itself.");
                }
            }
            synchronized (f2995c) {
                Collections.addAll(f2995c, bVarArr);
                f2993a = (AbstractC1005b[]) f2995c.toArray(new AbstractC1005b[f2995c.size()]);
            }
            return;
        }
        throw new NullPointerException("trees == null");
    }

    /* renamed from: b */
    public static void m70385b(@AbstractC21186d AbstractC1005b bVar) {
        synchronized (f2995c) {
            if (f2995c.remove(bVar)) {
                f2993a = (AbstractC1005b[]) f2995c.toArray(new AbstractC1005b[f2995c.size()]);
            } else {
                throw new IllegalArgumentException("Cannot uproot tree which is not planted: " + bVar);
            }
        }
    }

    /* renamed from: b */
    public static void m70386b() {
        synchronized (f2995c) {
            f2995c.clear();
            f2993a = f2994b;
        }
    }

    @AbstractC21186d
    /* renamed from: c */
    public static List<AbstractC1005b> m70381c() {
        List<AbstractC1005b> unmodifiableList;
        synchronized (f2995c) {
            unmodifiableList = Collections.unmodifiableList(new ArrayList(f2995c));
        }
        return unmodifiableList;
    }

    /* renamed from: d */
    public static int m70377d() {
        int size;
        synchronized (f2995c) {
            size = f2995c.size();
        }
        return size;
    }

    private C1002b() {
        throw new AssertionError("No instances.");
    }

    /* renamed from: c.a.b$b */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC1005b {

        /* renamed from: a */
        final ThreadLocal<String> f3001a = new ThreadLocal<>();

        /* renamed from: a */
        protected abstract void mo70364a(int i, @AbstractC21187e String str, @AbstractC21186d String str2, @AbstractC21187e Throwable th);

        @Deprecated
        /* renamed from: a */
        protected boolean m70365a(int i) {
            return true;
        }

        @AbstractC21187e
        /* renamed from: a */
        String mo70366a() {
            String str = this.f3001a.get();
            if (str != null) {
                this.f3001a.remove();
            }
            return str;
        }

        /* renamed from: a */
        public void mo70359a(String str, Object... objArr) {
            m70356b(2, null, str, objArr);
        }

        /* renamed from: a */
        public void mo70357a(Throwable th, String str, Object... objArr) {
            m70356b(2, th, str, objArr);
        }

        /* renamed from: a */
        public void mo70358a(Throwable th) {
            m70356b(2, th, null, new Object[0]);
        }

        /* renamed from: b */
        public void mo70355b(String str, Object... objArr) {
            m70356b(3, null, str, objArr);
        }

        /* renamed from: b */
        public void mo70353b(Throwable th, String str, Object... objArr) {
            m70356b(3, th, str, objArr);
        }

        /* renamed from: b */
        public void mo70354b(Throwable th) {
            m70356b(3, th, null, new Object[0]);
        }

        /* renamed from: c */
        public void mo70352c(String str, Object... objArr) {
            m70356b(4, null, str, objArr);
        }

        /* renamed from: c */
        public void mo70350c(Throwable th, String str, Object... objArr) {
            m70356b(4, th, str, objArr);
        }

        /* renamed from: c */
        public void mo70351c(Throwable th) {
            m70356b(4, th, null, new Object[0]);
        }

        /* renamed from: d */
        public void mo70349d(String str, Object... objArr) {
            m70356b(5, null, str, objArr);
        }

        /* renamed from: d */
        public void mo70347d(Throwable th, String str, Object... objArr) {
            m70356b(5, th, str, objArr);
        }

        /* renamed from: d */
        public void mo70348d(Throwable th) {
            m70356b(5, th, null, new Object[0]);
        }

        /* renamed from: e */
        public void mo70346e(String str, Object... objArr) {
            m70356b(6, null, str, objArr);
        }

        /* renamed from: e */
        public void mo70344e(Throwable th, String str, Object... objArr) {
            m70356b(6, th, str, objArr);
        }

        /* renamed from: e */
        public void mo70345e(Throwable th) {
            m70356b(6, th, null, new Object[0]);
        }

        /* renamed from: f */
        public void mo70343f(String str, Object... objArr) {
            m70356b(7, null, str, objArr);
        }

        /* renamed from: f */
        public void mo70341f(Throwable th, String str, Object... objArr) {
            m70356b(7, th, str, objArr);
        }

        /* renamed from: f */
        public void mo70342f(Throwable th) {
            m70356b(7, th, null, new Object[0]);
        }

        /* renamed from: a */
        public void mo70363a(int i, String str, Object... objArr) {
            m70356b(i, null, str, objArr);
        }

        /* renamed from: a */
        public void mo70361a(int i, Throwable th, String str, Object... objArr) {
            m70356b(i, th, str, objArr);
        }

        /* renamed from: a */
        public void mo70362a(int i, Throwable th) {
            m70356b(i, th, null, new Object[0]);
        }

        /* renamed from: a */
        protected boolean m70360a(@AbstractC21187e String str, int i) {
            return m70365a(i);
        }

        /* renamed from: b */
        private void m70356b(int i, Throwable th, String str, Object... objArr) {
            String a = mo70366a();
            if (m70360a(a, i)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    if (objArr != null && objArr.length > 0) {
                        str = m70340g(str, objArr);
                    }
                    if (th != null) {
                        str = str + "\n" + m70339g(th);
                    }
                } else if (th != null) {
                    str = m70339g(th);
                } else {
                    return;
                }
                mo70364a(i, a, str, th);
            }
        }

        /* renamed from: g */
        protected String m70340g(@AbstractC21186d String str, @AbstractC21186d Object[] objArr) {
            return String.format(str, objArr);
        }

        /* renamed from: g */
        private String m70339g(Throwable th) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }
    }

    /* renamed from: c.a.b$a */
    /* loaded from: classes2.dex */
    public static class C1004a extends AbstractC1005b {

        /* renamed from: b */
        private static final int f2997b = 4000;

        /* renamed from: c */
        private static final int f2998c = 23;

        /* renamed from: d */
        private static final int f2999d = 5;

        /* renamed from: e */
        private static final Pattern f3000e = Pattern.compile("(\\$\\d+)+$");

        @AbstractC21187e
        /* renamed from: a */
        protected String m70367a(@AbstractC21186d StackTraceElement stackTraceElement) {
            String className = stackTraceElement.getClassName();
            Matcher matcher = f3000e.matcher(className);
            if (matcher.find()) {
                className = matcher.replaceAll("");
            }
            String substring = className.substring(className.lastIndexOf(46) + 1);
            return (substring.length() <= 23 || Build.VERSION.SDK_INT >= 24) ? substring : substring.substring(0, 23);
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: a */
        final String mo70366a() {
            String a = super.mo70366a();
            if (a != null) {
                return a;
            }
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length > 5) {
                return m70367a(stackTrace[5]);
            }
            throw new IllegalStateException("Synthetic stacktrace didn't have enough elements: are you using proguard?");
        }

        @Override // p026c.p027a.C1002b.AbstractC1005b
        /* renamed from: a */
        protected void mo70364a(int i, String str, @AbstractC21186d String str2, Throwable th) {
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
