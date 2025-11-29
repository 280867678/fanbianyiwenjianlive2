package tencent.p671ur;

import androidx.recyclerview.widget.RecyclerView;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: tencent.ur.a */
/* loaded from: classes.dex */
public final class CompositeException extends RuntimeException {
    private static final long serialVersionUID = 3026362227162912146L;
    private Throwable cause;
    private final List<Throwable> exceptions;
    private final String message;

    /* compiled from: CompositeException.java */
    /* renamed from: tencent.ur.a$a */
    /* loaded from: classes.dex */
    public static final class C5661a extends RuntimeException {
        private static final long serialVersionUID = 3875212506787802066L;

        @Override // java.lang.Throwable
        public String getMessage() {
            return "Chain of Causes for CompositeException In Order Received =>";
        }
    }

    /* compiled from: CompositeException.java */
    /* renamed from: tencent.ur.a$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC5662b {
        /* renamed from: a */
        public abstract void mo2990a(Object obj);
    }

    /* compiled from: CompositeException.java */
    /* renamed from: tencent.ur.a$c */
    /* loaded from: classes.dex */
    public static final class C5663c extends AbstractC5662b {

        /* renamed from: a */
        public final PrintStream f21574a;

        public C5663c(PrintStream printStream) {
            this.f21574a = printStream;
        }

        @Override // tencent.p671ur.CompositeException.AbstractC5662b
        /* renamed from: a */
        public void mo2990a(Object obj) {
            this.f21574a.println(obj);
        }
    }

    /* compiled from: CompositeException.java */
    /* renamed from: tencent.ur.a$d */
    /* loaded from: classes.dex */
    public static final class C5664d extends AbstractC5662b {

        /* renamed from: a */
        public final PrintWriter f21575a;

        public C5664d(PrintWriter printWriter) {
            this.f21575a = printWriter;
        }

        @Override // tencent.p671ur.CompositeException.AbstractC5662b
        /* renamed from: a */
        public void mo2990a(Object obj) {
            this.f21575a.println(obj);
        }
    }

    public CompositeException(Throwable... thArr) {
        this(Arrays.asList(thArr));
    }

    /* renamed from: a */
    public final void m2992a(StringBuilder sb, Throwable th, String str) {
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
            m2992a(sb, th.getCause(), "");
        }
    }

    /* renamed from: b */
    public final void m2991b(AbstractC5662b bVar) {
        StackTraceElement[] stackTrace;
        StringBuilder sb = new StringBuilder((int) RecyclerView.AbstractC0155d0.FLAG_IGNORE);
        sb.append(this);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb.append("\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        int i = 1;
        for (Throwable th : this.exceptions) {
            sb.append("  ComposedException ");
            sb.append(i);
            sb.append(" :\n");
            m2992a(sb, th, "\t");
            i++;
        }
        bVar.mo2990a(sb.toString());
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        if (this.cause == null) {
            C5661a aVar = new C5661a();
            HashSet hashSet = new HashSet();
            Iterator<Throwable> it = this.exceptions.iterator();
            Throwable th = aVar;
            while (it.hasNext()) {
                Throwable next = it.next();
                if (!hashSet.contains(next)) {
                    hashSet.add(next);
                    ArrayList arrayList = new ArrayList();
                    Throwable cause = next.getCause();
                    if (cause != null && cause != next) {
                        while (true) {
                            arrayList.add(cause);
                            Throwable cause2 = cause.getCause();
                            if (cause2 == null || cause2 == cause) {
                                break;
                            }
                            cause = cause2;
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Throwable th2 = (Throwable) it2.next();
                        if (hashSet.contains(th2)) {
                            next = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                        } else {
                            hashSet.add(th2);
                        }
                    }
                    try {
                        th.initCause(next);
                    } catch (Throwable unused) {
                    }
                    Throwable cause3 = th.getCause();
                    if (!(cause3 == null || th == cause3)) {
                        while (true) {
                            Throwable cause4 = cause3.getCause();
                            if (cause4 == null || cause4 == cause3) {
                                break;
                            }
                            cause3 = cause4;
                        }
                        th = cause3;
                    }
                }
            }
            this.cause = aVar;
        }
        return this.cause;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m2991b(new C5663c(printStream));
    }

    public CompositeException(Iterable<? extends Throwable> iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (iterable != null) {
            for (Throwable th : iterable) {
                if (th instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th).exceptions);
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (!linkedHashSet.isEmpty()) {
            arrayList.addAll(linkedHashSet);
            List<Throwable> unmodifiableList = Collections.unmodifiableList(arrayList);
            this.exceptions = unmodifiableList;
            this.message = unmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m2991b(new C5664d(printWriter));
    }
}
