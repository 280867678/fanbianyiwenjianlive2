package org.dom4j.tree;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.dom4j.Node;

public class BackedList<T extends Node> extends ArrayList<T> {
    private AbstractBranch branch;
    private List<Node> branchContent;

    public BackedList(AbstractBranch abstractBranch, List<Node> list) {
        this(abstractBranch, list, list.size());
    }

    public BackedList(AbstractBranch abstractBranch, List<Node> list, int i) {
        super(i);
        this.branch = abstractBranch;
        this.branchContent = list;
    }

    public BackedList(AbstractBranch abstractBranch, List<Node> list, List<T> list2) {
        super(list2);
        this.branch = abstractBranch;
        this.branchContent = list;
    }

    public boolean add(T t) {
        this.branch.addNode(t);
        return super.add((Object) t);
    }

    public void add(int i, T t) {
        int i2;
        int size = size();
        if (i < 0) {
            throw new IndexOutOfBoundsException("Index value: " + i + " is less than zero");
        } else if (i <= size) {
            if (size == 0) {
                i2 = this.branchContent.size();
            } else if (i < size) {
                i2 = this.branchContent.indexOf(get(i));
            } else {
                i2 = this.branchContent.indexOf(get(size - 1)) + 1;
            }
            this.branch.addNode(i2, t);
            super.add(i, (Object) t);
        } else {
            throw new IndexOutOfBoundsException("Index value: " + i + " cannot be greater than the size: " + size);
        }
    }

    public T set(int i, T t) {
        int indexOf = this.branchContent.indexOf(get(i));
        if (indexOf < 0) {
            indexOf = i == 0 ? 0 : Integer.MAX_VALUE;
        }
        if (indexOf < this.branchContent.size()) {
            this.branch.removeNode((Node) get(i));
            this.branch.addNode(indexOf, t);
        } else {
            this.branch.removeNode((Node) get(i));
            this.branch.addNode(t);
        }
        this.branch.childAdded(t);
        return (T) ((Node) super.set(i, (Object) t));
    }

    @Override // java.util.List, java.util.ArrayList
    public boolean remove(Object obj) {
        if (obj instanceof Node) {
            this.branch.removeNode((Node) obj);
        }
        return super.remove(obj);
    }

    @Override // java.util.List, java.util.AbstractList, java.util.ArrayList
    public T remove(int i) {
        T t = (T) ((Node) super.remove(i));
        if (t != null) {
            this.branch.removeNode(t);
        }
        return t;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: org.dom4j.tree.BackedList<T extends org.dom4j.Node> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, java.util.ArrayList
    public boolean addAll(Collection<? extends T> collection) {
        ensureCapacity(size() + collection.size());
        int size = size();
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            add((Node) it.next());
            size--;
        }
        return size != 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: org.dom4j.tree.BackedList<T extends org.dom4j.Node> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List, java.util.AbstractList, java.util.ArrayList
    public boolean addAll(int i, Collection<? extends T> collection) {
        ensureCapacity(size() + collection.size());
        int size = size();
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            add(i, (Node) it.next());
            size--;
            i++;
        }
        return size != 0;
    }

    public void clear() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            E next = it.next();
            this.branchContent.remove(next);
            this.branch.childRemoved(next);
        }
        super.clear();
    }

    public void addLocal(T t) {
        super.add((Object) t);
    }
}
