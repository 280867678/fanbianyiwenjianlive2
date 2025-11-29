package com.bumptech.glide.load.p279o;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.EnumC3568a;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.o.q */
/* loaded from: classes.dex */
public final class C3724q extends Exception {

    /* renamed from: a */
    private static final StackTraceElement[] f14539a = new StackTraceElement[0];

    /* renamed from: b */
    private final List<Throwable> f14540b;

    /* renamed from: c */
    private AbstractC3610g f14541c;

    /* renamed from: d */
    private EnumC3568a f14542d;

    /* renamed from: e */
    private Class<?> f14543e;

    /* renamed from: f */
    private String f14544f;

    /* renamed from: g */
    private Exception f14545g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.q$a */
    /* loaded from: classes.dex */
    public static final class C3725a implements Appendable {

        /* renamed from: a */
        private final Appendable f14546a;

        /* renamed from: b */
        private boolean f14547b = true;

        C3725a(Appendable appendable) {
            this.f14546a = appendable;
        }

        /* renamed from: a */
        private CharSequence m14578a(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c) {
            boolean z = false;
            if (this.f14547b) {
                this.f14547b = false;
                this.f14546a.append("  ");
            }
            if (c == '\n') {
                z = true;
            }
            this.f14547b = z;
            this.f14546a.append(c);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            CharSequence m14578a = m14578a(charSequence);
            return append(m14578a, 0, m14578a.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i, int i2) {
            CharSequence m14578a = m14578a(charSequence);
            boolean z = false;
            if (this.f14547b) {
                this.f14547b = false;
                this.f14546a.append("  ");
            }
            if (m14578a.length() > 0 && m14578a.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.f14547b = z;
            this.f14546a.append(m14578a, i, i2);
            return this;
        }
    }

    public C3724q(String str) {
        this(str, Collections.emptyList());
    }

    public C3724q(String str, Throwable th) {
        this(str, Collections.singletonList(th));
    }

    public C3724q(String str, List<Throwable> list) {
        this.f14544f = str;
        setStackTrace(f14539a);
        this.f14540b = list;
    }

    /* renamed from: a */
    private void m14589a(Throwable th, List<Throwable> list) {
        if (!(th instanceof C3724q)) {
            list.add(th);
            return;
        }
        for (Throwable th2 : ((C3724q) th).m14585e()) {
            m14589a(th2, list);
        }
    }

    /* renamed from: b */
    private static void m14588b(List<Throwable> list, Appendable appendable) {
        try {
            m14587c(list, appendable);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    private static void m14587c(List<Throwable> list, Appendable appendable) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i);
            if (th instanceof C3724q) {
                ((C3724q) th).m14582h(appendable);
            } else {
                m14586d(th, appendable);
            }
            i = i2;
        }
    }

    /* renamed from: d */
    private static void m14586d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: h */
    private void m14582h(Appendable appendable) {
        m14586d(this, appendable);
        m14588b(m14585e(), new C3725a(appendable));
    }

    /* renamed from: e */
    public List<Throwable> m14585e() {
        return this.f14540b;
    }

    /* renamed from: f */
    public List<Throwable> m14584f() {
        ArrayList arrayList = new ArrayList();
        m14589a(this, arrayList);
        return arrayList;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    /* renamed from: g */
    public void m14583g(String str) {
        List<Throwable> m14584f = m14584f();
        int size = m14584f.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), m14584f.get(i));
            i = i2;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f14544f);
        String str2 = "";
        sb.append(this.f14543e != null ? ", " + this.f14543e : str2);
        sb.append(this.f14542d != null ? ", " + this.f14542d : str2);
        if (this.f14541c != null) {
            str2 = ", " + this.f14541c;
        }
        sb.append(str2);
        List<Throwable> m14584f = m14584f();
        if (m14584f.isEmpty()) {
            return sb.toString();
        }
        if (m14584f.size() == 1) {
            str = "\nThere was 1 root cause:";
        } else {
            sb.append("\nThere were ");
            sb.append(m14584f.size());
            str = " root causes:";
        }
        sb.append(str);
        for (Throwable th : m14584f) {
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
    public void m14581i(AbstractC3610g abstractC3610g, EnumC3568a enumC3568a) {
        m14580j(abstractC3610g, enumC3568a, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m14580j(AbstractC3610g abstractC3610g, EnumC3568a enumC3568a, Class<?> cls) {
        this.f14541c = abstractC3610g;
        this.f14542d = enumC3568a;
        this.f14543e = cls;
    }

    /* renamed from: k */
    public void m14579k(Exception exc) {
        this.f14545g = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m14582h(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m14582h(printWriter);
    }
}
