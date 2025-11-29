package d.l.c;

import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class d5 extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private n5 f10146a;

    /* renamed from: b  reason: collision with root package name */
    private o5 f10147b;

    /* renamed from: c  reason: collision with root package name */
    private Throwable f10148c;

    public d5() {
        this.f10146a = null;
        this.f10147b = null;
        this.f10148c = null;
    }

    public d5(n5 n5Var) {
        this.f10146a = null;
        this.f10147b = null;
        this.f10148c = null;
        this.f10146a = n5Var;
    }

    public d5(String str) {
        super(str);
        this.f10146a = null;
        this.f10147b = null;
        this.f10148c = null;
    }

    public d5(String str, Throwable th) {
        super(str);
        this.f10146a = null;
        this.f10147b = null;
        this.f10148c = null;
        this.f10148c = th;
    }

    public d5(Throwable th) {
        this.f10146a = null;
        this.f10147b = null;
        this.f10148c = null;
        this.f10148c = th;
    }

    public Throwable a() {
        return this.f10148c;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        n5 n5Var;
        o5 o5Var;
        String message = super.getMessage();
        return (message != null || (o5Var = this.f10147b) == null) ? (message != null || (n5Var = this.f10146a) == null) ? message : n5Var.toString() : o5Var.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f10148c != null) {
            printStream.println("Nested Exception: ");
            this.f10148c.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f10148c != null) {
            printWriter.println("Nested Exception: ");
            this.f10148c.printStackTrace(printWriter);
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String message = super.getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(": ");
        }
        o5 o5Var = this.f10147b;
        if (o5Var != null) {
            sb.append(o5Var);
        }
        n5 n5Var = this.f10146a;
        if (n5Var != null) {
            sb.append(n5Var);
        }
        if (this.f10148c != null) {
            sb.append("\n  -- caused by: ");
            sb.append(this.f10148c);
        }
        return sb.toString();
    }
}
