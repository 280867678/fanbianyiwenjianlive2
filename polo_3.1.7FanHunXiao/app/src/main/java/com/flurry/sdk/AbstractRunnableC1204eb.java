package com.flurry.sdk;

import java.io.PrintStream;
import java.io.PrintWriter;

/* renamed from: com.flurry.sdk.eb */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC1204eb implements Runnable {

    /* renamed from: a */
    public PrintStream f2758a;

    /* renamed from: b */
    public PrintWriter f2759b;

    /* renamed from: a */
    public abstract void mo19295a() throws Exception;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo19295a();
        } catch (Throwable th) {
            PrintStream printStream = this.f2758a;
            if (printStream != null) {
                th.printStackTrace(printStream);
            } else {
                PrintWriter printWriter = this.f2759b;
                if (printWriter != null) {
                    th.printStackTrace(printWriter);
                } else {
                    th.printStackTrace();
                }
            }
            C1150cy.m19608a(6, "SafeRunnable", "", th);
            C1050be.m19806a();
            C1050be.m19805a("SafeRunnableException", "Exception caught by SafeRunnable", th);
        }
    }
}
