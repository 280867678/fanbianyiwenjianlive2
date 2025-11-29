package b.b.a;

import b.b.a.a.a;
import b.b.a.a.c;
import java.io.PrintStream;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class K {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ boolean f53b = !K.class.desiredAssertionStatus();

    /* renamed from: a  reason: collision with root package name */
    public static boolean f52a = false;

    public static void a(p pVar, n nVar) {
        int m;
        c cVar = null;
        while (!pVar.f() && (cVar = pVar.g()) != null && (m = nVar.m()) > 0) {
            cVar.a(pVar, nVar);
            if (m == nVar.m() && cVar == pVar.g() && !pVar.f()) {
                PrintStream printStream = System.out;
                printStream.println("handler: " + cVar);
                nVar.l();
                if (!f52a) {
                    if (!f53b) {
                        throw new AssertionError();
                    }
                    throw new RuntimeException("mDataHandler failed to consume data, yet remains the mDataHandler.");
                }
                return;
            }
        }
        if (nVar.m() != 0 && !pVar.f()) {
            PrintStream printStream2 = System.out;
            printStream2.println("handler: " + cVar);
            PrintStream printStream3 = System.out;
            printStream3.println("emitter: " + pVar);
            nVar.l();
            if (f52a) {
            }
        }
    }

    public static void a(r rVar, n nVar, a aVar) {
        J j = new J(rVar, nVar, aVar);
        rVar.a(j);
        j.a();
    }

    public static void a(r rVar, byte[] bArr, a aVar) {
        ByteBuffer b2 = n.b(bArr.length);
        b2.put(bArr);
        b2.flip();
        n nVar = new n();
        nVar.a(b2);
        a(rVar, nVar, aVar);
    }
}
