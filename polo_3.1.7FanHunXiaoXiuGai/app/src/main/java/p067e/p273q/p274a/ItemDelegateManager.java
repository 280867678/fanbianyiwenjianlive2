package p067e.p273q.p274a;

import android.support.p001v4.util.SparseArrayCompat;
import com.lxj.easyadapter.ViewHolder;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: e.q.a.b */
/* loaded from: classes.dex */
public final class ItemDelegateManager<T> {

    /* renamed from: a */
    public SparseArrayCompat<ItemDelegate<T>> f17205a = new SparseArrayCompat<>();

    /* renamed from: a */
    public final int m4904a() {
        return this.f17205a.size();
    }

    /* renamed from: a */
    public final ItemDelegateManager<T> m4901a(ItemDelegate<T> aVar) {
        Intrinsics.m373b(aVar, "delegate");
        this.f17205a.put(this.f17205a.size(), aVar);
        return this;
    }

    /* renamed from: a */
    public final int m4900a(T t, int i) {
        for (int size = this.f17205a.size() - 1; size >= 0; size--) {
            if (this.f17205a.valueAt(size).mo4905a(t, i)) {
                return this.f17205a.keyAt(size);
            }
        }
        throw new IllegalArgumentException("No ItemDelegate added that matches position=" + i + " in data source");
    }

    /* renamed from: a */
    public final void m4902a(ViewHolder viewHolder, T t, int i) {
        Intrinsics.m373b(viewHolder, "holder");
        int size = this.f17205a.size();
        for (int i2 = 0; i2 < size; i2++) {
            ItemDelegate<T> valueAt = this.f17205a.valueAt(i2);
            if (valueAt.mo4905a(t, i)) {
                valueAt.mo4906a(viewHolder, t, i);
                return;
            }
        }
        throw new IllegalArgumentException("No ItemDelegateManager added that matches position=" + i + " in data source");
    }

    /* renamed from: a */
    public final ItemDelegate<T> m4903a(int i) {
        ItemDelegate<T> aVar = this.f17205a.get(i);
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.m379a();
        throw null;
    }
}
