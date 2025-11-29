package org.nanohttpd.p590a;

import java.io.IOException;
import java.io.PrintStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.nanohttpd.protocols.http.NanoHTTPD;

/* renamed from: org.nanohttpd.a.d */
/* loaded from: classes.dex */
public class C21415d {

    /* renamed from: a */
    private static final Logger f66154a = Logger.getLogger(C21415d.class.getName());

    /* renamed from: a */
    public static void m1649a(NanoHTTPD nanoHTTPD) {
        try {
            nanoHTTPD.m1647a(5000, false);
        } catch (IOException e) {
            PrintStream printStream = System.err;
            printStream.println("Couldn't start server:\n" + e);
            System.exit(-1);
        }
        System.out.println("Server started, Hit Enter to stop.\n");
        try {
            System.in.read();
        } catch (Throwable unused) {
        }
        nanoHTTPD.m1618n();
        System.out.println("Server stopped.\n");
    }

    /* renamed from: a */
    public static <T extends NanoHTTPD> void m1650a(Class<T> cls) {
        try {
            m1649a(cls.newInstance());
        } catch (Exception e) {
            f66154a.log(Level.SEVERE, "Could not create server", (Throwable) e);
        }
    }
}
