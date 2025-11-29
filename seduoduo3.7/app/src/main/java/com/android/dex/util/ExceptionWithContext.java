package com.android.dex.util;

import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class ExceptionWithContext extends RuntimeException {

    /* renamed from: a */
    public StringBuffer f9176a;

    public ExceptionWithContext(String str) {
        this(str, null);
    }

    /* renamed from: a */
    public static ExceptionWithContext m35147a(Throwable th, String str) {
        ExceptionWithContext exceptionWithContext;
        if (th instanceof ExceptionWithContext) {
            exceptionWithContext = (ExceptionWithContext) th;
        } else {
            exceptionWithContext = new ExceptionWithContext(th);
        }
        exceptionWithContext.m35148a(str);
        return exceptionWithContext;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        printStream.println(this.f9176a);
    }

    public ExceptionWithContext(Throwable th) {
        this(null, th);
    }

    public ExceptionWithContext(String str, Throwable th) {
        super(str == null ? th != null ? th.getMessage() : null : str, th);
        if (th instanceof ExceptionWithContext) {
            String stringBuffer = ((ExceptionWithContext) th).f9176a.toString();
            this.f9176a = new StringBuffer(stringBuffer.length() + 200);
            this.f9176a.append(stringBuffer);
            return;
        }
        this.f9176a = new StringBuffer(200);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        printWriter.println(this.f9176a);
    }

    /* renamed from: a */
    public void m35148a(String str) {
        if (str != null) {
            this.f9176a.append(str);
            if (!str.endsWith("\n")) {
                this.f9176a.append('\n');
                return;
            }
            return;
        }
        throw new NullPointerException("str == null");
    }

    /* renamed from: a */
    public void m35149a(PrintStream printStream) {
        printStream.println(getMessage());
        printStream.print(this.f9176a);
    }
}
