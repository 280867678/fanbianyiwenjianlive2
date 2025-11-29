package com.koushikdutta.async.util;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class TaggedList<T> extends ArrayList<T> {

    /* renamed from: a  reason: collision with root package name */
    public Object f589a;

    public synchronized <V> V a() {
        return (V) this.f589a;
    }

    public synchronized <V> void a(V v) {
        if (this.f589a == null) {
            this.f589a = v;
        }
    }
}
