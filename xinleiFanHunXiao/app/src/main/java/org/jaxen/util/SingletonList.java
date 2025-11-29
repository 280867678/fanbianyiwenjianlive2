package org.jaxen.util;

import java.util.AbstractList;

/* loaded from: classes12.dex */
public class SingletonList extends AbstractList {
    private final Object element;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return 1;
    }

    public SingletonList(Object obj) {
        this.element = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        if (i == 0) {
            return this.element;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i);
        stringBuffer.append(" != 0");
        throw new IndexOutOfBoundsException(stringBuffer.toString());
    }
}
