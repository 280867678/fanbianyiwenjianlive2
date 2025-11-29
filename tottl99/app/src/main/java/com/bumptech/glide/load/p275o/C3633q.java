package com.bumptech.glide.load.p275o;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.EnumC3477a;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.o.q */
/* loaded from: classes.dex */
public final class C3633q extends Exception {

    /* renamed from: a */
    private static final StackTraceElement[] f14360a = new StackTraceElement[0];

    /* renamed from: b */
    private final List<Throwable> f14361b;

    /* renamed from: c */
    private AbstractC3519g f14362c;

    /* renamed from: d */
    private EnumC3477a f14363d;

    /* renamed from: e */
    private Class<?> f14364e;

    /* renamed from: f */
    private String f14365f;

    /* renamed from: g */
    private Exception f14366g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.q$a */
    /* loaded from: classes.dex */
    public static final class C3634a implements Appendable {

        /* renamed from: a */
        private final Appendable f14367a;

        /* renamed from: b */
        private boolean f14368b = true;

        C3634a(Appendable appendable) {
            this.f14367a = appendable;
        }

        /* renamed from: a */
        private CharSequence m16394a(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c) {
            boolean z = false;
            if (this.f14368b) {
                this.f14368b = false;
                this.f14367a.append("  ");
            }
            if (c == '\n') {
                z = true;
            }
            this.f14368b = z;
            this.f14367a.append(c);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            CharSequence m16394a = m16394a(charSequence);
            return append(m16394a, 0, m16394a.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i, int i2) {
            CharSequence m16394a = m16394a(charSequence);
            boolean z = false;
            if (this.f14368b) {
                this.f14368b = false;
                this.f14367a.append("  ");
            }
            if (m16394a.length() > 0 && m16394a.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.f14368b = z;
            this.f14367a.append(m16394a, i, i2);
            return this;
        }
    }

    public C3633q(String str) {
        this(str, Collections.emptyList());
    }

    public C3633q(String str, Throwable th) {
        this(str, Collections.singletonList(th));
    }

    public C3633q(String str, List<Throwable> list) {
        this.f14365f = str;
        setStackTrace(f14360a);
        this.f14361b = list;
    }

    /* renamed from: a */
    private void m16383a(Throwable th, List<Throwable> list) {
        if (!(th instanceof C3633q)) {
            list.add(th);
            return;
        }
        for (Throwable th2 : ((C3633q) th).mo13228e()) {
            m16383a(th2, list);
        }
    }

    /* renamed from: b */
    private static void m16384b(List<Throwable> list, Appendable appendable) {
        try {
            m16385c(list, appendable);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    private static void m16385c(List<Throwable> list, Appendable appendable) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i);
            if (th instanceof C3633q) {
                ((C3633q) th).m16387h(appendable);
            } else {
                m16386d(th, appendable);
            }
            i = i2;
        }
    }

    /* renamed from: d */
    private static void m16386d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: h */
    private void m16387h(Appendable appendable) {
        m16386d(this, appendable);
        m16384b(mo13228e(), new C3634a(appendable));
    }

    /* renamed from: e */
    public List<Throwable> mo13228e() {
        return this.f14361b;
    }

    /* renamed from: f */
    public List<Throwable> mo13229f() {
        ArrayList arrayList = new ArrayList();
        m16383a(this, arrayList);
        return arrayList;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    /* renamed from: g */
    public void mo13231g(String str) {
        List<Throwable> mo13229f = mo13229f();
        int size = mo13229f.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), mo13229f.get(i));
            i = i2;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f14365f);
        String str2 = "";
        sb.append(this.f14364e != null ? ", " + this.f14364e : str2);
        sb.append(this.f14363d != null ? ", " + this.f14363d : str2);
        if (this.f14362c != null) {
            str2 = ", " + this.f14362c;
        }
        sb.append(str2);
        List<Throwable> mo13229f = mo13229f();
        if (mo13229f.isEmpty()) {
            return sb.toString();
        }
        if (mo13229f.size() == 1) {
            str = "\nThere was 1 root cause:";
        } else {
            sb.append("\nThere were ");
            sb.append(mo13229f.size());
            str = " root causes:";
        }
        sb.append(str);
        for (Throwable th : mo13229f) {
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
    public void mo13233i(AbstractC3519g abstractC3519g, EnumC3477a enumC3477a) {
        mo13234j(abstractC3519g, enumC3477a, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void mo13234j(AbstractC3519g abstractC3519g, EnumC3477a enumC3477a, Class<?> cls) {
        this.f14362c = abstractC3519g;
        this.f14363d = enumC3477a;
        this.f14364e = cls;
    }

    /* renamed from: k */
    public void mo13235k(Exception exc) {
        this.f14366g = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m16387h(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m16387h(printWriter);
    }
}
