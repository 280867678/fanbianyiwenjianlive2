package p067e.p068a.p069j;

/* renamed from: e.a.j.k */
/* loaded from: classes.dex */
public class ChunkContentIterator {

    /* renamed from: a */
    public final byte[] f11794a;

    /* renamed from: b */
    public int f11795b;

    public ChunkContentIterator(byte[] bArr) {
        this.f11794a = bArr;
    }

    /* renamed from: a */
    public boolean m10914a() {
        return this.f11795b < this.f11794a.length;
    }

    /* renamed from: a */
    public int m10913a(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (!m10914a()) {
            return -1;
        }
        int min = Math.min(this.f11794a.length - this.f11795b, i2);
        System.arraycopy(this.f11794a, this.f11795b, bArr, i, min);
        this.f11795b += min;
        return min;
    }
}
