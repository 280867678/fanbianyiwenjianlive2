package tencent.p305j2;

import android.util.Log;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import tencent.p212g2.DataSource;
import tencent.p212g2.Key;
import tencent.p583s1.outline;

/* renamed from: tencent.j2.r */
/* loaded from: classes.dex */
public final class GlideException extends Exception {

    /* renamed from: a */
    public static final StackTraceElement[] f11329a = new StackTraceElement[0];
    private static final long serialVersionUID = 1;
    private final List<Throwable> causes;
    private Class<?> dataClass;
    private DataSource dataSource;
    private String detailMessage;
    private Exception exception;
    private Key key;

    public GlideException(String str) {
        List<Throwable> emptyList = Collections.emptyList();
        this.detailMessage = str;
        setStackTrace(f11329a);
        this.causes = emptyList;
    }

    /* renamed from: b */
    public static void m7902b(List<Throwable> list, Appendable appendable) {
        try {
            m7901c(list, appendable);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    public static void m7901c(List<Throwable> list, Appendable appendable) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i);
            if (th instanceof GlideException) {
                ((GlideException) th).m7898f(appendable);
            } else {
                m7900d(th, appendable);
            }
            i = i2;
        }
    }

    /* renamed from: d */
    public static void m7900d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: a */
    public final void m7903a(Throwable th, List<Throwable> list) {
        if (th instanceof GlideException) {
            for (Throwable th2 : ((GlideException) th).causes) {
                m7903a(th2, list);
            }
            return;
        }
        list.add(th);
    }

    /* renamed from: e */
    public void m7899e(String str) {
        ArrayList arrayList = new ArrayList();
        m7903a(this, arrayList);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            StringBuilder T = outline.m3646T("Root cause (");
            int i2 = i + 1;
            T.append(i2);
            T.append(" of ");
            T.append(size);
            T.append(")");
            Log.i(str, T.toString(), (Throwable) arrayList.get(i));
            i = i2;
        }
    }

    /* renamed from: f */
    public final void m7898f(Appendable appendable) {
        m7900d(this, appendable);
        m7902b(this.causes, new C2563a(appendable));
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    /* renamed from: g */
    public void m7897g(Key mVar, DataSource aVar) {
        this.key = mVar;
        this.dataSource = aVar;
        this.dataClass = null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.detailMessage);
        String str3 = "";
        if (this.dataClass != null) {
            StringBuilder T = outline.m3646T(", ");
            T.append(this.dataClass);
            str = T.toString();
        } else {
            str = str3;
        }
        sb.append(str);
        if (this.dataSource != null) {
            StringBuilder T2 = outline.m3646T(", ");
            T2.append(this.dataSource);
            str2 = T2.toString();
        } else {
            str2 = str3;
        }
        sb.append(str2);
        if (this.key != null) {
            StringBuilder T3 = outline.m3646T(", ");
            T3.append(this.key);
            str3 = T3.toString();
        }
        sb.append(str3);
        ArrayList arrayList = new ArrayList();
        m7903a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            sb.append(" root causes:");
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Throwable th = (Throwable) it.next();
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    /* renamed from: h */
    public void m7896h(Key mVar, DataSource aVar, Class<?> cls) {
        this.key = mVar;
        this.dataSource = aVar;
        this.dataClass = cls;
    }

    /* renamed from: i */
    public void m7895i(Exception exc) {
        this.exception = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        m7898f(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m7898f(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m7898f(printWriter);
    }

    /* compiled from: GlideException.java */
    /* renamed from: tencent.j2.r$a */
    /* loaded from: classes.dex */
    public static final class C2563a implements Appendable {

        /* renamed from: a */
        public final Appendable f11330a;

        /* renamed from: b */
        public boolean f11331b = true;

        public C2563a(Appendable appendable) {
            this.f11330a = appendable;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c) {
            boolean z = false;
            if (this.f11331b) {
                this.f11331b = false;
                this.f11330a.append("  ");
            }
            if (c == '\n') {
                z = true;
            }
            this.f11331b = z;
            this.f11330a.append(c);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            if (charSequence == null) {
                charSequence = "";
            }
            append(charSequence, 0, charSequence.length());
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i, int i2) {
            if (charSequence == null) {
                charSequence = "";
            }
            boolean z = false;
            if (this.f11331b) {
                this.f11331b = false;
                this.f11330a.append("  ");
            }
            if (charSequence.length() > 0 && charSequence.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.f11331b = z;
            this.f11330a.append(charSequence, i, i2);
            return this;
        }
    }

    public GlideException(String str, Throwable th) {
        List<Throwable> singletonList = Collections.singletonList(th);
        this.detailMessage = str;
        setStackTrace(f11329a);
        this.causes = singletonList;
    }

    public GlideException(String str, List<Throwable> list) {
        this.detailMessage = str;
        setStackTrace(f11329a);
        this.causes = list;
    }
}
