package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;

/* renamed from: com.xiaomi.push.fw */
/* loaded from: classes5.dex */
public class C16973fw extends Exception {

    /* renamed from: a */
    private C16961fl f53428a;

    /* renamed from: a */
    private C16962fm f53429a;

    /* renamed from: a */
    private Throwable f53430a;

    public C16973fw() {
        this.f53428a = null;
        this.f53429a = null;
        this.f53430a = null;
    }

    public C16973fw(C16961fl flVar) {
        this.f53428a = null;
        this.f53429a = null;
        this.f53430a = null;
        this.f53428a = flVar;
    }

    public C16973fw(String str) {
        super(str);
        this.f53428a = null;
        this.f53429a = null;
        this.f53430a = null;
    }

    public C16973fw(String str, Throwable th) {
        super(str);
        this.f53428a = null;
        this.f53429a = null;
        this.f53430a = null;
        this.f53430a = th;
    }

    public C16973fw(Throwable th) {
        this.f53428a = null;
        this.f53429a = null;
        this.f53430a = null;
        this.f53430a = th;
    }

    /* renamed from: a */
    public Throwable m20480a() {
        return this.f53430a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        C16961fl flVar;
        C16962fm fmVar;
        String message = super.getMessage();
        return (message != null || (fmVar = this.f53429a) == null) ? (message != null || (flVar = this.f53428a) == null) ? message : flVar.toString() : fmVar.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f53430a != null) {
            printStream.println("Nested Exception: ");
            this.f53430a.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f53430a != null) {
            printWriter.println("Nested Exception: ");
            this.f53430a.printStackTrace(printWriter);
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
        C16962fm fmVar = this.f53429a;
        if (fmVar != null) {
            sb.append(fmVar);
        }
        C16961fl flVar = this.f53428a;
        if (flVar != null) {
            sb.append(flVar);
        }
        if (this.f53430a != null) {
            sb.append("\n  -- caused by: ");
            sb.append(this.f53430a);
        }
        return sb.toString();
    }
}
