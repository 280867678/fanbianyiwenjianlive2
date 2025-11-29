package defpackage;

/* compiled from: DanmakuTimer.java */
/* renamed from: iv  reason: default package */
/* loaded from: classes2.dex */
public class iv {
    public long a;
    private long b;

    public long a(long j) {
        return b(this.a + j);
    }

    public long b(long j) {
        this.b = j - this.a;
        this.a = j;
        return this.b;
    }

    public long a() {
        return this.b;
    }
}
