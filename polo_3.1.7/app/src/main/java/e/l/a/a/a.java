package e.l.a.a;

import java.io.PrintStream;

/* compiled from: ParseSource.java */
/* loaded from: classes.dex */
public class a implements c {
    @Override // e.l.a.a.c
    public void a(String str, String str2, int i2) {
        PrintStream printStream = System.err;
        printStream.println(str2 + "(" + i2 + "): " + str + " (ERROR)");
    }
}
