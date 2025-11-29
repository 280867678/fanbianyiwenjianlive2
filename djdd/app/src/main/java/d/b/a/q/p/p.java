package d.b.a.q.p;

import a.b.a.g0;
import a.b.a.h0;
import android.util.Log;
import d.b.a.q.h;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: GlideException.java */
/* loaded from: classes.dex */
public final class p extends Exception {

    /* renamed from: f  reason: collision with root package name */
    private static final long f6701f = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final StackTraceElement[] f6702g = new StackTraceElement[0];

    /* renamed from: a  reason: collision with root package name */
    private final List<Throwable> f6703a;

    /* renamed from: b  reason: collision with root package name */
    private h f6704b;

    /* renamed from: c  reason: collision with root package name */
    private d.b.a.q.a f6705c;

    /* renamed from: d  reason: collision with root package name */
    private Class<?> f6706d;

    /* renamed from: e  reason: collision with root package name */
    private String f6707e;

    public p(String str) {
        this(str, Collections.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(h hVar, d.b.a.q.a aVar) {
        a(hVar, aVar, null);
    }

    public List<Throwable> b() {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        return arrayList;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f6707e);
        String str = "";
        sb.append(this.f6706d != null ? ", " + this.f6706d : str);
        sb.append(this.f6705c != null ? ", " + this.f6705c : str);
        if (this.f6704b != null) {
            str = ", " + this.f6704b;
        }
        sb.append(str);
        List<Throwable> b2 = b();
        if (b2.isEmpty()) {
            return sb.toString();
        }
        if (b2.size() == 1) {
            sb.append("\nThere was 1 cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(b2.size());
            sb.append(" causes:");
        }
        for (Throwable th : b2) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public p(String str, Throwable th) {
        this(str, Collections.singletonList(th));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(h hVar, d.b.a.q.a aVar, Class<?> cls) {
        this.f6704b = hVar;
        this.f6705c = aVar;
        this.f6706d = cls;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        a(printStream);
    }

    public p(String str, List<Throwable> list) {
        this.f6707e = str;
        setStackTrace(f6702g);
        this.f6703a = list;
    }

    private static void b(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            appendable.append("Cause (").append(String.valueOf(i3)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i2);
            if (th instanceof p) {
                ((p) th).a(appendable);
            } else {
                a(th, appendable);
            }
            i2 = i3;
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        a(printWriter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GlideException.java */
    /* loaded from: classes.dex */
    public static final class a implements Appendable {

        /* renamed from: c  reason: collision with root package name */
        private static final String f6708c = "";

        /* renamed from: d  reason: collision with root package name */
        private static final String f6709d = "  ";

        /* renamed from: a  reason: collision with root package name */
        private final Appendable f6710a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f6711b = true;

        a(Appendable appendable) {
            this.f6710a = appendable;
        }

        @g0
        private CharSequence a(@h0 CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c2) throws IOException {
            boolean z = false;
            if (this.f6711b) {
                this.f6711b = false;
                this.f6710a.append(f6709d);
            }
            if (c2 == '\n') {
                z = true;
            }
            this.f6711b = z;
            this.f6710a.append(c2);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(@h0 CharSequence charSequence) throws IOException {
            CharSequence a2 = a(charSequence);
            return append(a2, 0, a2.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(@h0 CharSequence charSequence, int i2, int i3) throws IOException {
            CharSequence a2 = a(charSequence);
            boolean z = false;
            if (this.f6711b) {
                this.f6711b = false;
                this.f6710a.append(f6709d);
            }
            if (a2.length() > 0 && a2.charAt(i3 - 1) == '\n') {
                z = true;
            }
            this.f6711b = z;
            this.f6710a.append(a2, i2, i3);
            return this;
        }
    }

    public List<Throwable> a() {
        return this.f6703a;
    }

    public void a(String str) {
        List<Throwable> b2 = b();
        int size = b2.size();
        int i2 = 0;
        while (i2 < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i3 = i2 + 1;
            sb.append(i3);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), b2.get(i2));
            i2 = i3;
        }
    }

    private void a(Throwable th, List<Throwable> list) {
        if (th instanceof p) {
            for (Throwable th2 : ((p) th).a()) {
                a(th2, list);
            }
            return;
        }
        list.add(th);
    }

    private void a(Appendable appendable) {
        a(this, appendable);
        a(a(), new a(appendable));
    }

    private static void a(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    private static void a(List<Throwable> list, Appendable appendable) {
        try {
            b(list, appendable);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }
}
