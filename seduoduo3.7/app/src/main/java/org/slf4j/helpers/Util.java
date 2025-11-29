package org.slf4j.helpers;

import java.io.PrintStream;

/* loaded from: classes3.dex */
public class Util {
    /* renamed from: a */
    public static final void m264a(String str, Throwable th) {
        System.err.println(str);
        System.err.println("Reported exception:");
        th.printStackTrace();
    }

    /* renamed from: a */
    public static final void m265a(String str) {
        PrintStream printStream = System.err;
        printStream.println("SLF4J: " + str);
    }
}
