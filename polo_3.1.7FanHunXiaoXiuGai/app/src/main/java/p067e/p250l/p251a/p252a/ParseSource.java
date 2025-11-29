package p067e.p250l.p251a.p252a;

import java.io.PrintStream;

/* renamed from: e.l.a.a.a */
/* loaded from: classes.dex */
public class ParseSource implements ParseLog {
    @Override // p067e.p250l.p251a.p252a.ParseLog
    /* renamed from: a */
    public void mo4982a(String str, String str2, int i) {
        PrintStream printStream = System.err;
        printStream.println(str2 + "(" + i + "): " + str + " (ERROR)");
    }
}
