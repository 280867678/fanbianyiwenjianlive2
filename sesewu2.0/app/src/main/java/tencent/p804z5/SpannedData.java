package tencent.p804z5;

import android.util.SparseArray;
import tencent.p681v6.C5817h0;
import tencent.p774y6.AbstractC6957l;

/* renamed from: tencent.z5.p0 */
/* loaded from: classes.dex */
public final class SpannedData<V> {

    /* renamed from: c */
    public final AbstractC6957l<V> f27195c;

    /* renamed from: b */
    public final SparseArray<V> f27194b = new SparseArray<>();

    /* renamed from: a */
    public int f27193a = -1;

    public SpannedData(AbstractC6957l<V> lVar) {
        this.f27195c = lVar;
    }

    /* renamed from: a */
    public void m252a(int i, V v) {
        boolean z = false;
        if (this.f27193a == -1) {
            C5817h0.m2426r(this.f27194b.size() == 0);
            this.f27193a = 0;
        }
        if (this.f27194b.size() > 0) {
            SparseArray<V> sparseArray = this.f27194b;
            int keyAt = sparseArray.keyAt(sparseArray.size() - 1);
            if (i >= keyAt) {
                z = true;
            }
            C5817h0.m2460f(z);
            if (keyAt == i) {
                SparseArray<V> sparseArray2 = this.f27194b;
                this.f27195c.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f27194b.append(i, v);
    }

    /* renamed from: b */
    public V m251b(int i) {
        if (this.f27193a == -1) {
            this.f27193a = 0;
        }
        while (true) {
            int i2 = this.f27193a;
            if (i2 <= 0 || i >= this.f27194b.keyAt(i2)) {
                break;
            }
            this.f27193a--;
        }
        while (this.f27193a < this.f27194b.size() - 1 && i >= this.f27194b.keyAt(this.f27193a + 1)) {
            this.f27193a++;
        }
        return this.f27194b.valueAt(this.f27193a);
    }

    /* renamed from: c */
    public V m250c() {
        SparseArray<V> sparseArray = this.f27194b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }
}
