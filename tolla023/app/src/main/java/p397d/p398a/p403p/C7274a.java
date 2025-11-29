package p397d.p398a.p403p;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: d.a.p.a */
/* loaded from: classes2.dex */
public final class C7274a extends RuntimeException {

    /* renamed from: a */
    private final List<Throwable> f29535a;

    /* renamed from: b */
    private final String f29536b;

    /* renamed from: c */
    private Throwable f29537c;

    /* renamed from: d.a.p.a$a */
    /* loaded from: classes2.dex */
    static final class C7275a extends RuntimeException {
        C7275a() {
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return "Chain of Causes for CompositeException In Order Received =>";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.p.a$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7276b {
        AbstractC7276b() {
        }

        /* renamed from: a */
        abstract void mo2545a(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.p.a$c */
    /* loaded from: classes2.dex */
    public static final class C7277c extends AbstractC7276b {

        /* renamed from: a */
        private final PrintStream f29538a;

        C7277c(PrintStream printStream) {
            this.f29538a = printStream;
        }

        @Override // p397d.p398a.p403p.C7274a.AbstractC7276b
        /* renamed from: a */
        void mo2545a(Object obj) {
            this.f29538a.println(obj);
        }
    }

    /* renamed from: d.a.p.a$d */
    /* loaded from: classes2.dex */
    static final class C7278d extends AbstractC7276b {

        /* renamed from: a */
        private final PrintWriter f29539a;

        C7278d(PrintWriter printWriter) {
            this.f29539a = printWriter;
        }

        @Override // p397d.p398a.p403p.C7274a.AbstractC7276b
        /* renamed from: a */
        void mo2545a(Object obj) {
            this.f29539a.println(obj);
        }
    }

    public C7274a(Iterable<? extends Throwable> iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (iterable != null) {
            for (Object obj : iterable) {
                if (obj instanceof C7274a) {
                    linkedHashSet.addAll(((C7274a) obj).m2549b());
                } else {
                    linkedHashSet.add(obj == null ? new NullPointerException("Throwable was null!") : obj);
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (!linkedHashSet.isEmpty()) {
            arrayList.addAll(linkedHashSet);
            List<Throwable> unmodifiableList = Collections.unmodifiableList(arrayList);
            this.f29535a = unmodifiableList;
            this.f29536b = unmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }

    public C7274a(Throwable... thArr) {
        this(thArr == null ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList(thArr));
    }

    /* renamed from: a */
    private void m2550a(StringBuilder sb, Throwable th, String str) {
        StackTraceElement[] stackTrace;
        sb.append(str);
        sb.append(th);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append("\t\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        if (th.getCause() != null) {
            sb.append("\tCaused by: ");
            m2550a(sb, th.getCause(), "");
        }
    }

    /* renamed from: c */
    private List<Throwable> m2548c(Throwable th) {
        ArrayList arrayList = new ArrayList();
        Throwable cause = th.getCause();
        if (cause != null && cause != th) {
            while (true) {
                arrayList.add(cause);
                Throwable cause2 = cause.getCause();
                if (cause2 == null || cause2 == cause) {
                    break;
                }
                cause = cause2;
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    private void m2546e(AbstractC7276b abstractC7276b) {
        StackTraceElement[] stackTrace;
        StringBuilder sb = new StringBuilder(128);
        sb.append(this);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb.append("\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        int i = 1;
        for (Throwable th : this.f29535a) {
            sb.append("  ComposedException ");
            sb.append(i);
            sb.append(" :\n");
            m2550a(sb, th, "\t");
            i++;
        }
        abstractC7276b.mo2545a(sb.toString());
    }

    /* renamed from: b */
    public List<Throwable> m2549b() {
        return this.f29535a;
    }

    /* renamed from: d */
    Throwable m2547d(Throwable th) {
        Throwable cause = th.getCause();
        if (cause == null || th == cause) {
            return th;
        }
        while (true) {
            Throwable cause2 = cause.getCause();
            if (cause2 == null || cause2 == cause) {
                break;
            }
            cause = cause2;
        }
        return cause;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        if (this.f29537c == null) {
            C7275a c7275a = new C7275a();
            HashSet hashSet = new HashSet();
            Iterator<Throwable> it = this.f29535a.iterator();
            C7275a c7275a2 = c7275a;
            while (it.hasNext()) {
                Throwable next = it.next();
                if (!hashSet.contains(next)) {
                    hashSet.add(next);
                    for (Throwable th : m2548c(next)) {
                        if (hashSet.contains(th)) {
                            next = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                        } else {
                            hashSet.add(th);
                        }
                    }
                    try {
                        c7275a2.initCause(next);
                    } catch (Throwable unused) {
                    }
                    c7275a2 = m2547d(c7275a2);
                }
            }
            this.f29537c = c7275a;
        }
        return this.f29537c;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f29536b;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m2546e(new C7277c(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m2546e(new C7278d(printWriter));
    }
}
