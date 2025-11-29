package d.c.b.a.e;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: ByteArrayPool.java */
/* loaded from: classes.dex */
class e {

    /* renamed from: e  reason: collision with root package name */
    protected static final Comparator<byte[]> f7395e = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<byte[]> f7396a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<byte[]> f7397b = new ArrayList(64);

    /* renamed from: c  reason: collision with root package name */
    private int f7398c = 0;

    /* renamed from: d  reason: collision with root package name */
    private final int f7399d;

    /* compiled from: ByteArrayPool.java */
    /* loaded from: classes.dex */
    static class a implements Comparator<byte[]> {
        a() {
        }

        /* renamed from: a */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    public e(int i2) {
        this.f7399d = i2;
    }

    public synchronized byte[] a(int i2) {
        for (int i3 = 0; i3 < this.f7397b.size(); i3++) {
            byte[] bArr = this.f7397b.get(i3);
            if (bArr.length >= i2) {
                this.f7398c -= bArr.length;
                this.f7397b.remove(i3);
                this.f7396a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i2];
    }

    public synchronized void a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f7399d) {
                this.f7396a.add(bArr);
                int binarySearch = Collections.binarySearch(this.f7397b, bArr, f7395e);
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 1;
                }
                this.f7397b.add(binarySearch, bArr);
                this.f7398c += bArr.length;
                a();
            }
        }
    }

    private synchronized void a() {
        while (this.f7398c > this.f7399d) {
            byte[] remove = this.f7396a.remove(0);
            this.f7397b.remove(remove);
            this.f7398c -= remove.length;
        }
    }
}
