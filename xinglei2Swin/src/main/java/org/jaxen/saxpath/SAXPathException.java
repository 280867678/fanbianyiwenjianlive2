package org.jaxen.saxpath;

import java.io.PrintStream;
import java.io.PrintWriter;

public class SAXPathException extends Exception {
    private static double javaVersion = 1.4d;
    private static final long serialVersionUID = 4826444568928720706L;
    private Throwable cause;
    private boolean causeSet = null;

    static {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "java.version";	 Catch:{ Exception -> 0x0016 }
        r0 = java.lang.System.getProperty(r0);	 Catch:{ Exception -> 0x0016 }
        r1 = 0;	 Catch:{ Exception -> 0x0016 }
        r2 = 3;	 Catch:{ Exception -> 0x0016 }
        r0 = r0.substring(r1, r2);	 Catch:{ Exception -> 0x0016 }
        r0 = java.lang.Double.valueOf(r0);	 Catch:{ Exception -> 0x0016 }
        r0 = r0.doubleValue();	 Catch:{ Exception -> 0x0016 }
        javaVersion = r0;	 Catch:{ Exception -> 0x0016 }
    L_0x0016:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.saxpath.SAXPathException.<clinit>():void");
    }

    public SAXPathException(String str) {
        super(str);
    }

    public SAXPathException(Throwable th) {
        super(th.getMessage());
        initCause(th);
    }

    public SAXPathException(String str, Throwable th) {
        super(str);
        initCause(th);
    }

    public Throwable getCause() {
        return this.cause;
    }

    public Throwable initCause(Throwable th) {
        if (this.causeSet) {
            throw new IllegalStateException("Cause cannot be reset");
        } else if (th != this) {
            this.causeSet = true;
            this.cause = th;
            return this;
        } else {
            throw new IllegalArgumentException("Exception cannot be its own cause");
        }
    }

    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (javaVersion < 1.4d && getCause() != null) {
            printStream.print("Caused by: ");
            getCause().printStackTrace(printStream);
        }
    }

    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (javaVersion < 1.4d && getCause() != null) {
            printWriter.print("Caused by: ");
            getCause().printStackTrace(printWriter);
        }
    }
}
