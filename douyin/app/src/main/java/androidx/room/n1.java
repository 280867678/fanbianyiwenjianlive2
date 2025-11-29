package androidx.room;

import b.k.a.e;
import java.util.ArrayList;
import java.util.List;

/* compiled from: QueryInterceptorProgram.java */
/* loaded from: classes.dex */
final class n1 implements e {
    private List<Object> o0 = new ArrayList();

    @Override // b.k.a.e
    public void a(int i, long j) {
        a(i, Long.valueOf(j));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // b.k.a.e
    public void d(int i) {
        a(i, (Object) null);
    }

    @Override // b.k.a.e
    public void x() {
        this.o0.clear();
    }

    @Override // b.k.a.e
    public void a(int i, double d2) {
        a(i, Double.valueOf(d2));
    }

    @Override // b.k.a.e
    public void a(int i, String str) {
        a(i, (Object) str);
    }

    @Override // b.k.a.e
    public void a(int i, byte[] bArr) {
        a(i, (Object) bArr);
    }

    private void a(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= this.o0.size()) {
            for (int size = this.o0.size(); size <= i2; size++) {
                this.o0.add(null);
            }
        }
        this.o0.set(i2, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Object> a() {
        return this.o0;
    }
}
