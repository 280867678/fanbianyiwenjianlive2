package com.koushikdutta.async.util;

import java.util.ArrayList;

public class TaggedList<T> extends ArrayList<T> {

    /* renamed from: a */
    public Object f1605a;

    /* renamed from: a */
    public synchronized <V> V mo34612a() {
        return (V) this.f1605a;
    }

    /* renamed from: a */
    public synchronized <V> void mo34613a(V v) {
        if (this.f1605a == null) {
            this.f1605a = v;
        }
    }
}
