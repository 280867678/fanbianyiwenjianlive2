package com.koushikdutta.async.util;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class TaggedList<T> extends ArrayList<T> {

    /* renamed from: a  reason: collision with root package name */
    public Object f558a;

    public synchronized <V> V a() {
        return (V) this.f558a;
    }

    public synchronized <V> void a(V v) {
        if (this.f558a == null) {
            this.f558a = v;
        }
    }
}
