package com.bumptech.glide.load.p245b;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.b.q */
/* loaded from: classes.dex */
public final class GlideException extends Exception {

    /* renamed from: a */
    private static final StackTraceElement[] f14037a = new StackTraceElement[0];

    /* renamed from: b */
    private final List<Throwable> f14038b;

    /* renamed from: c */
    private Key f14039c;

    /* renamed from: d */
    private DataSource f14040d;

    /* renamed from: e */
    private Class<?> f14041e;

    /* renamed from: f */
    private String f14042f;

    /* renamed from: g */
    private Exception f14043g;

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    public GlideException(String str) {
        this(str, Collections.emptyList());
    }

    public GlideException(String str, Throwable th) {
        this(str, Collections.singletonList(th));
    }

    public GlideException(String str, List<Throwable> list) {
        this.f14042f = str;
        setStackTrace(f14037a);
        this.f14038b = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10828a(Key gVar, DataSource aVar) {
        m10827a(gVar, aVar, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10827a(Key gVar, DataSource aVar, Class<?> cls) {
        this.f14039c = gVar;
        this.f14040d = aVar;
        this.f14041e = cls;
    }

    /* renamed from: a */
    public void m10825a(Exception exc) {
        this.f14043g = exc;
    }

    /* renamed from: a */
    public List<Throwable> m10829a() {
        return this.f14038b;
    }

    /* renamed from: b */
    public List<Throwable> m10820b() {
        ArrayList arrayList = new ArrayList();
        m10822a(this, arrayList);
        return arrayList;
    }

    /* renamed from: a */
    public void m10824a(String str) {
        List<Throwable> b = m10820b();
        int size = b.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), b.get(i));
            i = i2;
        }
    }

    /* renamed from: a */
    private void m10822a(Throwable th, List<Throwable> list) {
        if (th instanceof GlideException) {
            for (Throwable th2 : ((GlideException) th).m10829a()) {
                m10822a(th2, list);
            }
            return;
        }
        list.add(th);
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m10826a(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m10826a(printWriter);
    }

    /* renamed from: a */
    private void m10826a(Appendable appendable) {
        m10823a(this, appendable);
        m10821a(m10829a(), new C2807a(appendable));
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f14042f);
        sb.append(this.f14041e != null ? ", " + this.f14041e : "");
        sb.append(this.f14040d != null ? ", " + this.f14040d : "");
        sb.append(this.f14039c != null ? ", " + this.f14039c : "");
        List<Throwable> b = m10820b();
        if (b.isEmpty()) {
            return sb.toString();
        }
        if (b.size() == 1) {
            sb.append("\nThere was 1 cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(b.size());
            sb.append(" causes:");
        }
        for (Throwable th : b) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    /* renamed from: a */
    private static void m10823a(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: a */
    private static void m10821a(List<Throwable> list, Appendable appendable) {
        try {
            m10819b(list, appendable);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    private static void m10819b(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i);
            if (th instanceof GlideException) {
                ((GlideException) th).m10826a(appendable);
            } else {
                m10823a(th, appendable);
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GlideException.java */
    /* renamed from: com.bumptech.glide.load.b.q$a */
    /* loaded from: classes.dex */
    public static final class C2807a implements Appendable {

        /* renamed from: a */
        private final Appendable f14044a;

        /* renamed from: b */
        private boolean f14045b = true;

        /* renamed from: a */
        private CharSequence m10818a(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        C2807a(Appendable appendable) {
            this.f14044a = appendable;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c) throws IOException {
            boolean z = false;
            if (this.f14045b) {
                this.f14045b = false;
                this.f14044a.append("  ");
            }
            if (c == '\n') {
                z = true;
            }
            this.f14045b = z;
            this.f14044a.append(c);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) throws IOException {
            CharSequence a = m10818a(charSequence);
            return append(a, 0, a.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
            CharSequence a = m10818a(charSequence);
            boolean z = false;
            if (this.f14045b) {
                this.f14045b = false;
                this.f14044a.append("  ");
            }
            if (a.length() > 0 && a.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.f14045b = z;
            this.f14044a.append(a, i, i2);
            return this;
        }
    }
}
