package android.databinding;

import android.databinding.AbstractC0191t;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes3.dex */
public class ObservableArrayList<T> extends ArrayList<T> implements AbstractC0191t<T> {

    /* renamed from: a */
    private transient C0184q f115a = new C0184q();

    @Override // android.databinding.AbstractC0191t
    public void addOnListChangedCallback(AbstractC0191t.AbstractC0192a aVar) {
        if (this.f115a == null) {
            this.f115a = new C0184q();
        }
        this.f115a.m72304a((C0184q) aVar);
    }

    @Override // android.databinding.AbstractC0191t
    public void removeOnListChangedCallback(AbstractC0191t.AbstractC0192a aVar) {
        C0184q qVar = this.f115a;
        if (qVar != null) {
            qVar.m72298b((C0184q) aVar);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t) {
        super.add(t);
        m72484a(size() - 1, 1);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i, T t) {
        super.add(i, t);
        m72484a(i, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends T> collection) {
        int size = size();
        boolean addAll = super.addAll(collection);
        if (addAll) {
            m72484a(size, size() - size);
        }
        return addAll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends T> collection) {
        boolean addAll = super.addAll(i, collection);
        if (addAll) {
            m72484a(i, collection.size());
        }
        return addAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int size = size();
        super.clear();
        if (size != 0) {
            m72483b(0, size);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T remove(int i) {
        T t = (T) super.remove(i);
        m72483b(i, 1);
        return t;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T set(int i, T t) {
        T t2 = (T) super.set(i, t);
        C0184q qVar = this.f115a;
        if (qVar != null) {
            qVar.m72268a(this, i, 1);
        }
        return t2;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    protected void removeRange(int i, int i2) {
        super.removeRange(i, i2);
        m72483b(i, i2 - i);
    }

    /* renamed from: a */
    private void m72484a(int i, int i2) {
        C0184q qVar = this.f115a;
        if (qVar != null) {
            qVar.m72264b(this, i, i2);
        }
    }

    /* renamed from: b */
    private void m72483b(int i, int i2) {
        C0184q qVar = this.f115a;
        if (qVar != null) {
            qVar.m72263c(this, i, i2);
        }
    }
}
