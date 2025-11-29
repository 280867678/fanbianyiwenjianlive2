package e.a.j;

/* compiled from: ChunkContentIterator.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f7574a;

    /* renamed from: b  reason: collision with root package name */
    public int f7575b;

    public k(byte[] bArr) {
        this.f7574a = bArr;
    }

    public boolean a() {
        return this.f7575b < this.f7574a.length;
    }

    public int a(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        if (!a()) {
            return -1;
        }
        int min = Math.min(this.f7574a.length - this.f7575b, i3);
        System.arraycopy(this.f7574a, this.f7575b, bArr, i2, min);
        this.f7575b += min;
        return min;
    }
}
