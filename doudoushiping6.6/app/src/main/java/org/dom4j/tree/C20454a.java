package org.dom4j.tree;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.dom4j.AbstractC20441m;
import org.dom4j.IllegalAddException;

/* renamed from: org.dom4j.tree.a */
/* loaded from: classes.dex */
public class C20454a<T extends AbstractC20441m> extends AbstractList<T> {

    /* renamed from: a */
    private List<T> f63007a;

    /* renamed from: b */
    private AbstractBranch f63008b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* synthetic */ boolean add(Object obj) {
        return m6110a((C20454a<T>) ((AbstractC20441m) obj));
    }

    public C20454a(AbstractBranch abstractBranch, List<T> list) {
        this.f63008b = abstractBranch;
        this.f63007a = list;
    }

    /* renamed from: a */
    public boolean m6110a(T t) {
        this.f63008b.childAdded(t);
        return this.f63007a.add(t);
    }

    /* renamed from: a */
    public void add(int i, T t) {
        this.f63008b.childAdded(t);
        this.f63007a.add(i, t);
    }

    /* renamed from: b */
    public T set(int i, T t) {
        this.f63008b.childAdded(t);
        return this.f63007a.set(i, t);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        this.f63008b.childRemoved(m6111a(obj));
        return this.f63007a.remove(obj);
    }

    /* renamed from: a */
    public T remove(int i) {
        T remove = this.f63007a.remove(i);
        if (remove != null) {
            this.f63008b.childRemoved(remove);
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends T> collection) {
        int size = this.f63007a.size();
        for (T t : collection) {
            m6110a((C20454a<T>) t);
            size++;
        }
        return size == this.f63007a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends T> collection) {
        int size = this.f63007a.size();
        for (T t : collection) {
            i++;
            add(i, t);
            size--;
        }
        return size == this.f63007a.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        Iterator<T> it2 = iterator();
        while (it2.hasNext()) {
            this.f63008b.childRemoved((AbstractC20441m) it2.next());
        }
        this.f63007a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            this.f63008b.childRemoved(m6111a(it2.next()));
        }
        return this.f63007a.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f63007a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f63007a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f63007a.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return this.f63007a.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        return this.f63007a.toArray(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean containsAll(Collection<?> collection) {
        return this.f63007a.containsAll(collection);
    }

    /* renamed from: b */
    public T get(int i) {
        return this.f63007a.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        return this.f63007a.indexOf(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        return this.f63007a.lastIndexOf(obj);
    }

    /* renamed from: a */
    protected AbstractC20441m m6111a(Object obj) {
        if (obj instanceof AbstractC20441m) {
            return (AbstractC20441m) obj;
        }
        throw new IllegalAddException("This list must contain instances of Node. Invalid type: " + obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public List<T> m6114a() {
        return this.f63007a;
    }
}
