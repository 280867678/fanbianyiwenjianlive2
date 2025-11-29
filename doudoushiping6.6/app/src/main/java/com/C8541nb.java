package com;

import arm.r9;
import java.util.List;

/* compiled from: ۢۢۢۢۖۢۢۖۖۢۖۢۢۢۢۢۖۢۢۖۖۢۢۢۖۢۖۢۖۢ */
/* renamed from: com.nb */
/* loaded from: classes6.dex */
public class C8541nb<K, V> {

    /* renamed from: a */
    public final K f27579a;

    /* renamed from: b */
    public List<V> f27580b;

    /* renamed from: c */
    public r9.a<K, V> f27581c;

    /* renamed from: d */
    public r9.a<K, V> f27582d;

    public C8541nb() {
        this(null);
    }

    public C8541nb(K k) {
        this.f27582d = this;
        this.f27581c = this;
        this.f27579a = k;
    }

    /* renamed from: a */
    public V m42169a() {
        List<V> list = this.f27580b;
        int size = list != null ? list.size() : 0;
        if (size > 0) {
            return this.f27580b.remove(size - 1);
        }
        return null;
    }
}
