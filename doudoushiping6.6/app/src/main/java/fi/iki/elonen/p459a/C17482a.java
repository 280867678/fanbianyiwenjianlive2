package fi.iki.elonen.p459a;

import fi.iki.elonen.NanoHTTPD;
import java.io.IOException;
import java.io.PrintStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: fi.iki.elonen.a.a */
/* loaded from: classes5.dex */
public class C17482a {

    /* renamed from: a */
    private static final Logger f55695a = Logger.getLogger(C17482a.class.getName());

    /* renamed from: a */
    public static void m18108a(NanoHTTPD nanoHTTPD) {
        try {
            nanoHTTPD.m18211a(5000, false);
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
        nanoHTTPD.m18176i();
        System.out.println("Server stopped.\n");
    }

    /* renamed from: a */
    public static <T extends NanoHTTPD> void m18107a(Class<T> cls) {
        try {
            m18108a(cls.newInstance());
        } catch (Exception e) {
            f55695a.log(Level.SEVERE, "Cound nor create server", (Throwable) e);
        }
    }
}
