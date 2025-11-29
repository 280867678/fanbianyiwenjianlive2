package p392d.p393a.p398p;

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
public final class C6932a extends RuntimeException {

    /* renamed from: a */
    private final List<Throwable> f28777a;

    /* renamed from: b */
    private final String f28778b;

    /* renamed from: c */
    private Throwable f28779c;

    /* renamed from: d.a.p.a$a */
    /* loaded from: classes2.dex */
    static final class C6933a extends RuntimeException {
        C6933a() {
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return "Chain of Causes for CompositeException In Order Received =>";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.p.a$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6934b {
        AbstractC6934b() {
        }

        /* renamed from: a */
        abstract void mo2416a(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.p.a$c */
    /* loaded from: classes2.dex */
    public static final class C6935c extends AbstractC6934b {

        /* renamed from: a */
        private final PrintStream f28780a;

        C6935c(PrintStream printStream) {
            this.f28780a = printStream;
        }

        @Override // p392d.p393a.p398p.C6932a.AbstractC6934b
        /* renamed from: a */
        void mo2416a(Object obj) {
            this.f28780a.println(obj);
        }
    }

    /* renamed from: d.a.p.a$d */
    /* loaded from: classes2.dex */
    static final class C6936d extends AbstractC6934b {

        /* renamed from: a */
        private final PrintWriter f28781a;

        C6936d(PrintWriter printWriter) {
            this.f28781a = printWriter;
        }

        @Override // p392d.p393a.p398p.C6932a.AbstractC6934b
        /* renamed from: a */
        void mo2416a(Object obj) {
            this.f28781a.println(obj);
        }
    }

    public C6932a(Iterable<? extends Throwable> iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (iterable != null) {
            for (Object obj : iterable) {
                if (obj instanceof C6932a) {
                    linkedHashSet.addAll(((C6932a) obj).m2420b());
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
            this.f28777a = unmodifiableList;
            this.f28778b = unmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }

    public C6932a(Throwable... thArr) {
        this(thArr == null ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList(thArr));
    }

    /* renamed from: a */
    private void m2421a(StringBuilder sb, Throwable th, String str) {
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
            m2421a(sb, th.getCause(), "");
        }
    }

    /* renamed from: c */
    private List<Throwable> m2419c(Throwable th) {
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
    private void m2417e(AbstractC6934b abstractC6934b) {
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
        for (Throwable th : this.f28777a) {
            sb.append("  ComposedException ");
            sb.append(i);
            sb.append(" :\n");
            m2421a(sb, th, "\t");
            i++;
        }
        abstractC6934b.mo2416a(sb.toString());
    }

    /* renamed from: b */
    public List<Throwable> m2420b() {
        return this.f28777a;
    }

    /* renamed from: d */
    Throwable m2418d(Throwable th) {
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
        if (this.f28779c == null) {
            C6933a c6933a = new C6933a();
            HashSet hashSet = new HashSet();
            Iterator<Throwable> it = this.f28777a.iterator();
            C6933a c6933a2 = c6933a;
            while (it.hasNext()) {
                Throwable next = it.next();
                if (!hashSet.contains(next)) {
                    hashSet.add(next);
                    for (Throwable th : m2419c(next)) {
                        if (hashSet.contains(th)) {
                            next = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                        } else {
                            hashSet.add(th);
                        }
                    }
                    try {
                        c6933a2.initCause(next);
                    } catch (Throwable unused) {
                    }
                    c6933a2 = m2418d(c6933a2);
                }
            }
            this.f28779c = c6933a;
        }
        return this.f28779c;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f28778b;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m2417e(new C6935c(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m2417e(new C6936d(printWriter));
    }
}
