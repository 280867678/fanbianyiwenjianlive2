package com.google.android.exoplayer2.util;

import java.io.PrintStream;
import java.io.PrintWriter;

/* renamed from: com.google.android.exoplayer2.util.tb */
/* loaded from: classes6.dex */
public abstract class AbstractRunnableC1888tb implements Runnable {
    public PrintStream OooO0Oo;
    public PrintWriter OooO0o0;

    public abstract void OooO00o() throws Exception;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            OooO00o();
        } catch (Throwable th) {
            PrintStream printStream = this.OooO0Oo;
            if (printStream != null) {
                th.printStackTrace(printStream);
            } else {
                PrintWriter printWriter = this.OooO0o0;
                if (printWriter != null) {
                    th.printStackTrace(printWriter);
                } else {
                    th.printStackTrace();
                }
            }
            C1779qa.OooO0Oo(6, "SafeRunnable", "", th);
            C1921u9.OooO00o();
            C1921u9.OooO0OO("SafeRunnableException", "Exception caught by SafeRunnable", th);
        }
    }
}
