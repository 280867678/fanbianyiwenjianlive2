package p007b.p012b.p013a.p021e;

import java.io.Closeable;

/* renamed from: b.b.a.e.e */
public class C0697e {
    /* renamed from: a */
    public static void m330a(Closeable... closeableArr) {
        if (closeableArr != null) {
            for (Closeable closeable : closeableArr) {
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }
}
