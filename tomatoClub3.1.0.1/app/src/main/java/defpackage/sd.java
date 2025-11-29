package defpackage;

/* compiled from: BaseMediaChunk.java */
/* renamed from: sd  reason: default package */
/* loaded from: classes.dex */
public abstract class sd extends ce {
    public final long j;
    private td k;
    private int[] l;

    public void a(td tdVar) {
        this.k = tdVar;
        this.l = tdVar.a();
    }

    public final int a(int i) {
        return this.l[i];
    }
}
