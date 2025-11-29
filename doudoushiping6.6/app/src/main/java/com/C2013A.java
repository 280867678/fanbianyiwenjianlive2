package com;

import arm.e7;
import arm.j7;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: ۢۢۢۢۖۖۖۖۢۢۢۖۖۢۖۖۢۖۢۖۖۢۢۖۢۖۖۖۢۢ */
/* renamed from: com.A */
/* loaded from: classes6.dex */
public final class C2013A extends Exception {

    /* renamed from: a */
    public static final StackTraceElement[] f3999a = new StackTraceElement[0];
    public static final long serialVersionUID = 1;
    public final List<Throwable> causes;
    public Class<?> dataClass;
    public EnumC4534do dataSource;
    public String detailMessage;
    public Exception exception;
    public AbstractC4545dz key;

    public C2013A(String str) {
        this(str, Collections.emptyList());
    }

    public C2013A(String str, Throwable th) {
        this(str, Collections.singletonList(th));
    }

    public C2013A(String str, List<Throwable> list) {
        this.detailMessage = str;
        setStackTrace(f3999a);
        this.causes = list;
    }

    /* renamed from: a */
    public static void m68475a(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: a */
    public static void m68473a(List<Throwable> list, Appendable appendable) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i);
            if (th instanceof C2013A) {
                ((C2013A) th).m68476a(appendable);
            } else {
                m68475a(th, appendable);
            }
            i = i2;
        }
    }

    /* renamed from: a */
    public final void m68476a(Appendable appendable) {
        m68475a(this, appendable);
        try {
            m68473a(getCauses(), new C17368z(appendable));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public final void m68474a(Throwable th, List<Throwable> list) {
        if (th instanceof C2013A) {
            for (Throwable th2 : ((C2013A) th).getCauses()) {
                m68474a(th2, list);
            }
            return;
        }
        list.add(th);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    public List<Throwable> getCauses() {
        return this.causes;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.detailMessage);
        String str4 = "";
        if (this.dataClass != null) {
            StringBuilder a = C7565hQ.m44562a(", ");
            a.append(this.dataClass);
            str = a.toString();
        } else {
            str = str4;
        }
        sb.append(str);
        if (this.dataSource != null) {
            StringBuilder a2 = C7565hQ.m44562a(", ");
            a2.append(this.dataSource);
            str2 = a2.toString();
        } else {
            str2 = str4;
        }
        sb.append(str2);
        if (this.key != null) {
            StringBuilder a3 = C7565hQ.m44562a(", ");
            a3.append(this.key);
            str4 = a3.toString();
        }
        sb.append(str4);
        List<Throwable> rootCauses = getRootCauses();
        if (rootCauses.isEmpty()) {
            return sb.toString();
        }
        if (rootCauses.size() == 1) {
            str3 = "\nThere was 1 cause:";
        } else {
            sb.append("\nThere were ");
            sb.append(rootCauses.size());
            str3 = " causes:";
        }
        sb.append(str3);
        for (Throwable th : rootCauses) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    public Exception getOrigin() {
        return this.exception;
    }

    public List<Throwable> getRootCauses() {
        ArrayList arrayList = new ArrayList();
        m68474a(this, arrayList);
        return arrayList;
    }

    public void logRootCauses(String str) {
        List<Throwable> rootCauses = getRootCauses();
        int size = rootCauses.size();
        int i = 0;
        while (i < size) {
            i++;
            rootCauses.get(i);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m68476a(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m68476a(printWriter);
    }

    public void setLoggingDetails(AbstractC4545dz dzVar, EnumC4534do doVar) {
        setLoggingDetails(dzVar, doVar, null);
    }

    public void setLoggingDetails(j7 j7Var, e7 e7Var, Class<?> cls) {
        this.key = j7Var;
        this.dataSource = e7Var;
        this.dataClass = cls;
    }

    public void setOrigin(Exception exc) {
        this.exception = exc;
    }
}
