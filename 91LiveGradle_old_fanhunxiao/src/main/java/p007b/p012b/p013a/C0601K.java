package p007b.p012b.p013a;

import java.io.PrintStream;
import java.nio.ByteBuffer;
import p007b.p012b.p013a.p014a.AbstractC0603a;
import p007b.p012b.p013a.p014a.AbstractC0606c;

/* renamed from: b.b.a.K */
public class C0601K {

    /* renamed from: a */
    public static boolean f170a = false;

    /* renamed from: b */
    public static final /* synthetic */ boolean f171b = (!C0601K.class.desiredAssertionStatus());

    /* renamed from: a */
    public static void m93a(AbstractC0710p pVar, C0707n nVar) {
        int m;
        AbstractC0606c cVar = null;
        while (!pVar.mo11376f() && (cVar = pVar.mo11377g()) != null && (m = nVar.mo11463m()) > 0) {
            cVar.mo11251a(pVar, nVar);
            if (m == nVar.mo11463m() && cVar == pVar.mo11377g() && !pVar.mo11376f()) {
                PrintStream printStream = System.out;
                printStream.println("handler: " + cVar);
                nVar.mo11462l();
                if (!f170a) {
                    if (!f171b) {
                        throw new AssertionError();
                    }
                    throw new RuntimeException("mDataHandler failed to consume data, yet remains the mDataHandler.");
                }
                return;
            }
        }
        if (nVar.mo11463m() != 0 && !pVar.mo11376f()) {
            PrintStream printStream2 = System.out;
            printStream2.println("handler: " + cVar);
            PrintStream printStream3 = System.out;
            printStream3.println("emitter: " + pVar);
            nVar.mo11462l();
            if (f170a) {
            }
        }
    }

    /* renamed from: a */
    public static void m94a(AbstractC0712r rVar, C0707n nVar, AbstractC0603a aVar) {
        C0600J j = new C0600J(rVar, nVar, aVar);
        rVar.mo11387a(j);
        j.mo11243a();
    }

    /* renamed from: a */
    public static void m95a(AbstractC0712r rVar, byte[] bArr, AbstractC0603a aVar) {
        ByteBuffer b = C0707n.m343b(bArr.length);
        b.put(bArr);
        b.flip();
        C0707n nVar = new C0707n();
        nVar.mo11441a(b);
        m94a(rVar, nVar, aVar);
    }
}
