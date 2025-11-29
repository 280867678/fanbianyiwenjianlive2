package defpackage;

/* renamed from: m7  reason: default package */
/* loaded from: classes.dex */
public class m7 implements Cloneable {
    private static final byte[] i = new byte[0];
    public int a;
    public int b;
    public int c;
    public int d;
    public long e;
    public long f;
    public byte[] g = i;
    public long h;

    /* renamed from: a */
    public m7 clone() {
        try {
            return (m7) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new Error(e);
        }
    }
}
