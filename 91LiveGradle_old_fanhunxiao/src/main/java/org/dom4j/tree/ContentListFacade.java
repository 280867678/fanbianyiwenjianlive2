package org.dom4j.tree;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.dom4j.IllegalAddException;
import org.dom4j.Node;

public class ContentListFacade<T extends Node> extends AbstractList<T> {
    private AbstractBranch branch;
    private List<T> branchContent;

    public ContentListFacade(AbstractBranch abstractBranch, List<T> list) {
        this.branch = abstractBranch;
        this.branchContent = list;
    }

    public boolean add(T t) {
        this.branch.childAdded(t);
        return this.branchContent.add(t);
    }

    public void add(int i, T t) {
        this.branch.childAdded(t);
        this.branchContent.add(i, t);
    }

    public T set(int i, T t) {
        this.branch.childAdded(t);
        return this.branchContent.set(i, t);
    }

    @Override // java.util.List
    public boolean remove(Object obj) {
        this.branch.childRemoved(asNode(obj));
        return this.branchContent.remove(obj);
    }

    @Override // java.util.List, java.util.AbstractList
    public T remove(int i) {
        T remove = this.branchContent.remove(i);
        if (remove != null) {
            this.branch.childRemoved(remove);
        }
        return remove;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: org.dom4j.tree.ContentListFacade<T extends org.dom4j.Node> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        int size = this.branchContent.size();
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            add((Node) it.next());
            size++;
        }
        return size == this.branchContent.size();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: org.dom4j.tree.ContentListFacade<T extends org.dom4j.Node> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List, java.util.AbstractList
    public boolean addAll(int i, Collection<? extends T> collection) {
        int size = this.branchContent.size();
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            add(i, (Node) it.next());
            size--;
            i++;
        }
        return size == this.branchContent.size();
    }

    public void clear() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            this.branch.childRemoved(it.next());
        }
        this.branchContent.clear();
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            this.branch.childRemoved(asNode(it.next()));
        }
        return this.branchContent.removeAll(collection);
    }

    public int size() {
        return this.branchContent.size();
    }

    public boolean isEmpty() {
        return this.branchContent.isEmpty();
    }

    public boolean contains(Object obj) {
        return this.branchContent.contains(obj);
    }

    public Object[] toArray() {
        return this.branchContent.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.branchContent.toArray(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.branchContent.containsAll(collection);
    }

    @Override // java.util.List, java.util.AbstractList
    public T get(int i) {
        return this.branchContent.get(i);
    }

    public int indexOf(Object obj) {
        return this.branchContent.indexOf(obj);
    }

    public int lastIndexOf(Object obj) {
        return this.branchContent.lastIndexOf(obj);
    }

    /* access modifiers changed from: protected */
    public Node asNode(Object obj) {
        if (obj instanceof Node) {
            return (Node) obj;
        }
        throw new IllegalAddException("This list must contain instances of Node. Invalid type: " + obj);
    }

    /* access modifiers changed from: protected */
    public List<T> getBackingList() {
        return this.branchContent;
    }
}
