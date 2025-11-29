package e.q.a;

import android.support.v4.util.SparseArrayCompat;
import com.lxj.easyadapter.ViewHolder;
import g.i.b.d;

/* compiled from: ItemDelegateManager.kt */
/* loaded from: classes.dex */
public final class b<T> {

    /* renamed from: a  reason: collision with root package name */
    public SparseArrayCompat<a<T>> f11509a = new SparseArrayCompat<>();

    public final int a() {
        return this.f11509a.size();
    }

    public final b<T> a(a<T> aVar) {
        d.b(aVar, "delegate");
        this.f11509a.put(this.f11509a.size(), aVar);
        return this;
    }

    public final int a(T t, int i2) {
        for (int size = this.f11509a.size() - 1; size >= 0; size--) {
            if (this.f11509a.valueAt(size).a(t, i2)) {
                return this.f11509a.keyAt(size);
            }
        }
        throw new IllegalArgumentException("No ItemDelegate added that matches position=" + i2 + " in data source");
    }

    public final void a(ViewHolder viewHolder, T t, int i2) {
        d.b(viewHolder, "holder");
        int size = this.f11509a.size();
        for (int i3 = 0; i3 < size; i3++) {
            a<T> valueAt = this.f11509a.valueAt(i3);
            if (valueAt.a(t, i2)) {
                valueAt.a(viewHolder, t, i2);
                return;
            }
        }
        throw new IllegalArgumentException("No ItemDelegateManager added that matches position=" + i2 + " in data source");
    }

    public final a<T> a(int i2) {
        a<T> aVar = this.f11509a.get(i2);
        if (aVar != null) {
            return aVar;
        }
        d.a();
        throw null;
    }
}
