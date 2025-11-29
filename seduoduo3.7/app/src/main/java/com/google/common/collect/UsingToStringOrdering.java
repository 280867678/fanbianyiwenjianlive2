package com.google.common.collect;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class UsingToStringOrdering extends Ordering<Object> implements Serializable {

    /* renamed from: a */
    public static final UsingToStringOrdering f25675a = new UsingToStringOrdering();

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return obj.toString().compareTo(obj2.toString());
    }

    public String toString() {
        return "Ordering.usingToString()";
    }
}
