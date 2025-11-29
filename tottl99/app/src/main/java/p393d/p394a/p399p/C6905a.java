package p393d.p394a.p399p;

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
public final class C6905a extends RuntimeException {

    /* renamed from: a */
    private final List<Throwable> f25928a;

    /* renamed from: b */
    private final String f25929b;

    /* renamed from: c */
    private Throwable f25930c;

    /* renamed from: d.a.p.a$a */
    /* loaded from: classes2.dex */
    static final class C6906a extends RuntimeException {
        C6906a() {
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return "Chain of Causes for CompositeException In Order Received =>";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.p.a$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6907b {
        AbstractC6907b() {
        }

        /* renamed from: a */
        abstract void mo24644a(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.p.a$c */
    /* loaded from: classes2.dex */
    public static final class C6908c extends AbstractC6907b {

        /* renamed from: a */
        private final PrintStream f25931a;

        C6908c(PrintStream printStream) {
            this.f25931a = printStream;
        }

        @Override // p393d.p394a.p399p.C6905a.AbstractC6907b
        /* renamed from: a */
        void mo24644a(Object obj) {
            this.f25931a.println(obj);
        }
    }

    /* renamed from: d.a.p.a$d */
    /* loaded from: classes2.dex */
    static final class C6909d extends AbstractC6907b {

        /* renamed from: a */
        private final PrintWriter f25932a;

        C6909d(PrintWriter printWriter) {
            this.f25932a = printWriter;
        }

        @Override // p393d.p394a.p399p.C6905a.AbstractC6907b
        /* renamed from: a */
        void mo24644a(Object obj) {
            this.f25932a.println(obj);
        }
    }

    public C6905a(Iterable<? extends Throwable> iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (iterable != null) {
            for (Object obj : iterable) {
                if (obj instanceof C6905a) {
                    linkedHashSet.addAll(((C6905a) obj).mo24636b());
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
            this.f25928a = unmodifiableList;
            this.f25929b = unmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }

    public C6905a(Throwable... thArr) {
        this(thArr == null ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList(thArr));
    }

    /* renamed from: a */
    private void m29946a(StringBuilder sb, Throwable th, String str) {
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
            m29946a(sb, th.getCause(), "");
        }
    }

    /* renamed from: c */
    private List<Throwable> m29947c(Throwable th) {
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
    private void m29948e(AbstractC6907b abstractC6907b) {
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
        for (Throwable th : this.f25928a) {
            sb.append("  ComposedException ");
            sb.append(i);
            sb.append(" :\n");
            m29946a(sb, th, "\t");
            i++;
        }
        abstractC6907b.mo24644a(sb.toString());
    }

    /* renamed from: b */
    public List<Throwable> mo24636b() {
        return this.f25928a;
    }

    /* renamed from: d */
    Throwable mo24637d(Throwable th) {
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
        if (this.f25930c == null) {
            C6906a c6906a = new C6906a();
            HashSet hashSet = new HashSet();
            Iterator<Throwable> it = this.f25928a.iterator();
            C6906a c6906a2 = c6906a;
            while (it.hasNext()) {
                Throwable next = it.next();
                if (!hashSet.contains(next)) {
                    hashSet.add(next);
                    for (Throwable th : m29947c(next)) {
                        if (hashSet.contains(th)) {
                            next = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                        } else {
                            hashSet.add(th);
                        }
                    }
                    try {
                        c6906a2.initCause(next);
                    } catch (Throwable unused) {
                    }
                    c6906a2 = mo24637d(c6906a2);
                }
            }
            this.f25930c = c6906a;
        }
        return this.f25930c;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f25929b;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m29948e(new C6908c(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m29948e(new C6909d(printWriter));
    }
}
