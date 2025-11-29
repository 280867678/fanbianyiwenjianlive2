package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.go */
/* loaded from: classes.dex */
final class C3258go implements Iterator<Map.Entry<K, V>> {

    /* renamed from: a */
    private int f20224a;

    /* renamed from: b */
    private boolean f20225b;

    /* renamed from: c */
    private Iterator<Map.Entry<K, V>> f20226c;

    /* renamed from: d */
    private final /* synthetic */ C3250gg f20227d;

    private C3258go(C3250gg ggVar) {
        this.f20227d = ggVar;
        this.f20224a = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        Map map;
        int i = this.f20224a + 1;
        list = this.f20227d.f20208b;
        if (i >= list.size()) {
            map = this.f20227d.f20209c;
            if (map.isEmpty() || !m17697a().hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final void remove() {
        List list;
        if (this.f20225b) {
            this.f20225b = false;
            this.f20227d.m17703f();
            int i = this.f20224a;
            list = this.f20227d.f20208b;
            if (i < list.size()) {
                C3250gg ggVar = this.f20227d;
                int i2 = this.f20224a;
                this.f20224a = i2 - 1;
                ggVar.m17708c(i2);
                return;
            }
            m17697a().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }

    /* renamed from: a */
    private final Iterator<Map.Entry<K, V>> m17697a() {
        Map map;
        if (this.f20226c == null) {
            map = this.f20227d.f20209c;
            this.f20226c = map.entrySet().iterator();
        }
        return this.f20226c;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        List list2;
        this.f20225b = true;
        int i = this.f20224a + 1;
        this.f20224a = i;
        list = this.f20227d.f20208b;
        if (i >= list.size()) {
            return (Map.Entry) m17697a().next();
        }
        list2 = this.f20227d.f20208b;
        return (Map.Entry) list2.get(this.f20224a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3258go(C3250gg ggVar, C3249gf gfVar) {
        this(ggVar);
    }
}
