package com.bumptech.glide.load.p274o;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.EnumC3495a;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.o.q */
/* loaded from: classes.dex */
public final class C3651q extends Exception {

    /* renamed from: a */
    private static final StackTraceElement[] f14366a = new StackTraceElement[0];

    /* renamed from: b */
    private final List<Throwable> f14367b;

    /* renamed from: c */
    private AbstractC3537g f14368c;

    /* renamed from: d */
    private EnumC3495a f14369d;

    /* renamed from: e */
    private Class<?> f14370e;

    /* renamed from: f */
    private String f14371f;

    /* renamed from: g */
    private Exception f14372g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.q$a */
    /* loaded from: classes.dex */
    public static final class C3652a implements Appendable {

        /* renamed from: a */
        private final Appendable f14373a;

        /* renamed from: b */
        private boolean f14374b = true;

        C3652a(Appendable appendable) {
            this.f14373a = appendable;
        }

        /* renamed from: a */
        private CharSequence m13667a(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c) {
            boolean z = false;
            if (this.f14374b) {
                this.f14374b = false;
                this.f14373a.append("  ");
            }
            if (c == '\n') {
                z = true;
            }
            this.f14374b = z;
            this.f14373a.append(c);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            CharSequence m13667a = m13667a(charSequence);
            return append(m13667a, 0, m13667a.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i, int i2) {
            CharSequence m13667a = m13667a(charSequence);
            boolean z = false;
            if (this.f14374b) {
                this.f14374b = false;
                this.f14373a.append("  ");
            }
            if (m13667a.length() > 0 && m13667a.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.f14374b = z;
            this.f14373a.append(m13667a, i, i2);
            return this;
        }
    }

    public C3651q(String str) {
        this(str, Collections.emptyList());
    }

    public C3651q(String str, Throwable th) {
        this(str, Collections.singletonList(th));
    }

    public C3651q(String str, List<Throwable> list) {
        this.f14371f = str;
        setStackTrace(f14366a);
        this.f14367b = list;
    }

    /* renamed from: a */
    private void m13678a(Throwable th, List<Throwable> list) {
        if (!(th instanceof C3651q)) {
            list.add(th);
            return;
        }
        for (Throwable th2 : ((C3651q) th).m13674e()) {
            m13678a(th2, list);
        }
    }

    /* renamed from: b */
    private static void m13677b(List<Throwable> list, Appendable appendable) {
        try {
            m13676c(list, appendable);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    private static void m13676c(List<Throwable> list, Appendable appendable) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i);
            if (th instanceof C3651q) {
                ((C3651q) th).m13671h(appendable);
            } else {
                m13675d(th, appendable);
            }
            i = i2;
        }
    }

    /* renamed from: d */
    private static void m13675d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: h */
    private void m13671h(Appendable appendable) {
        m13675d(this, appendable);
        m13677b(m13674e(), new C3652a(appendable));
    }

    /* renamed from: e */
    public List<Throwable> m13674e() {
        return this.f14367b;
    }

    /* renamed from: f */
    public List<Throwable> m13673f() {
        ArrayList arrayList = new ArrayList();
        m13678a(this, arrayList);
        return arrayList;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    /* renamed from: g */
    public void m13672g(String str) {
        List<Throwable> m13673f = m13673f();
        int size = m13673f.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), m13673f.get(i));
            i = i2;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f14371f);
        String str2 = "";
        sb.append(this.f14370e != null ? ", " + this.f14370e : str2);
        sb.append(this.f14369d != null ? ", " + this.f14369d : str2);
        if (this.f14368c != null) {
            str2 = ", " + this.f14368c;
        }
        sb.append(str2);
        List<Throwable> m13673f = m13673f();
        if (m13673f.isEmpty()) {
            return sb.toString();
        }
        if (m13673f.size() == 1) {
            str = "\nThere was 1 root cause:";
        } else {
            sb.append("\nThere were ");
            sb.append(m13673f.size());
            str = " root causes:";
        }
        sb.append(str);
        for (Throwable th : m13673f) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m13670i(AbstractC3537g abstractC3537g, EnumC3495a enumC3495a) {
        m13669j(abstractC3537g, enumC3495a, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m13669j(AbstractC3537g abstractC3537g, EnumC3495a enumC3495a, Class<?> cls) {
        this.f14368c = abstractC3537g;
        this.f14369d = enumC3495a;
        this.f14370e = cls;
    }

    /* renamed from: k */
    public void m13668k(Exception exc) {
        this.f14372g = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m13671h(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m13671h(printWriter);
    }
}
