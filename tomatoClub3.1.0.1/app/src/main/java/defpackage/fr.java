package defpackage;

/* compiled from: ExponentialBackoff.java */
/* renamed from: fr  reason: default package */
/* loaded from: classes2.dex */
public class fr implements dr {
    private final long a;
    private final int b;

    public fr(long j, int i) {
        this.a = j;
        this.b = i;
    }

    @Override // defpackage.dr
    public long a(int i) {
        return (long) (this.a * Math.pow(this.b, i));
    }
}
