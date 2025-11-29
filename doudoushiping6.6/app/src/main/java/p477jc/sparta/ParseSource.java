package p477jc.sparta;

/* renamed from: jc.sparta.ParseSource */
/* loaded from: classes.dex */
public interface ParseSource {
    public static final ParseLog DEFAULT_LOG = new DefaultLog();
    public static final int MAXLOOKAHEAD = 71;

    int getLineNumber();

    String getSystemId();

    String toString();
}
