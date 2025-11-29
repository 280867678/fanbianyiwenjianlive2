package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;

/* renamed from: com.xiaomi.push.fw */
/* loaded from: classes2.dex */
public class C6497fw extends Exception {

    /* renamed from: a */
    private C6511gf f24672a;

    /* renamed from: a */
    private C6512gg f24673a;

    /* renamed from: a */
    private Throwable f24674a;

    public C6497fw() {
        this.f24672a = null;
        this.f24673a = null;
        this.f24674a = null;
    }

    public C6497fw(C6511gf gfVar) {
        this.f24672a = null;
        this.f24673a = null;
        this.f24674a = null;
        this.f24672a = gfVar;
    }

    public C6497fw(String str) {
        super(str);
        this.f24672a = null;
        this.f24673a = null;
        this.f24674a = null;
    }

    public C6497fw(String str, Throwable th) {
        super(str);
        this.f24672a = null;
        this.f24673a = null;
        this.f24674a = null;
        this.f24674a = th;
    }

    public C6497fw(Throwable th) {
        this.f24672a = null;
        this.f24673a = null;
        this.f24674a = null;
        this.f24674a = th;
    }

    /* renamed from: a */
    public Throwable m1824a() {
        return this.f24674a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        C6511gf gfVar;
        C6512gg ggVar;
        String message = super.getMessage();
        return (message != null || (ggVar = this.f24673a) == null) ? (message != null || (gfVar = this.f24672a) == null) ? message : gfVar.toString() : ggVar.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f24674a != null) {
            printStream.println("Nested Exception: ");
            this.f24674a.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f24674a != null) {
            printWriter.println("Nested Exception: ");
            this.f24674a.printStackTrace(printWriter);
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
        C6512gg ggVar = this.f24673a;
        if (ggVar != null) {
            sb.append(ggVar);
        }
        C6511gf gfVar = this.f24672a;
        if (gfVar != null) {
            sb.append(gfVar);
        }
        if (this.f24674a != null) {
            sb.append("\n  -- caused by: ");
            sb.append(this.f24674a);
        }
        return sb.toString();
    }
}
