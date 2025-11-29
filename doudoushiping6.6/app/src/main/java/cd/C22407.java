package cd;

import java.io.Closeable;
import java.io.IOException;

/* renamed from: cd.̖̖̙̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22407 {
    /* renamed from: ̗ */
    public static void m69548(Closeable... closeableArr) {
        if (!C22415.m69527(closeableArr)) {
            for (Closeable closeable : closeableArr) {
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }
}
