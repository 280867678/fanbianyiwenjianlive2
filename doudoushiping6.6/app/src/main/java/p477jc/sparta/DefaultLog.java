package p477jc.sparta;

import java.io.PrintStream;

/* renamed from: jc.sparta.DefaultLog */
/* loaded from: classes.dex */
class DefaultLog implements ParseLog {
    @Override // p477jc.sparta.ParseLog
    public void error(String str, String str2, int i) {
        PrintStream printStream = System.err;
        printStream.println(str2 + "(" + i + "): " + str + " (ERROR)");
    }

    @Override // p477jc.sparta.ParseLog
    public void warning(String str, String str2, int i) {
        PrintStream printStream = System.out;
        printStream.println(str2 + "(" + i + "): " + str + " (WARNING)");
    }

    @Override // p477jc.sparta.ParseLog
    public void note(String str, String str2, int i) {
        PrintStream printStream = System.out;
        printStream.println(str2 + "(" + i + "): " + str + " (NOTE)");
    }
}
