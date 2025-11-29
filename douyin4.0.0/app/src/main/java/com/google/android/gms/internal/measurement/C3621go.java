package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.go */
/* loaded from: classes.dex */
final class C3621go implements Iterator<Map.Entry<K, V>> {

    /* renamed from: a */
    private int f22250a;

    /* renamed from: b */
    private boolean f22251b;

    /* renamed from: c */
    private Iterator<Map.Entry<K, V>> f22252c;

    /* renamed from: d */
    private final /* synthetic */ C3613gg f22253d;

    private C3621go(C3613gg ggVar) {
        this.f22253d = ggVar;
        this.f22250a = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        Map map;
        int i = this.f22250a + 1;
        list = this.f22253d.f22234b;
        if (i >= list.size()) {
            map = this.f22253d.f22235c;
            if (map.isEmpty() || !m20282a().hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final void remove() {
        List list;
        if (this.f22251b) {
            this.f22251b = false;
            this.f22253d.m20288f();
            int i = this.f22250a;
            list = this.f22253d.f22234b;
            if (i < list.size()) {
                C3613gg ggVar = this.f22253d;
                int i2 = this.f22250a;
                this.f22250a = i2 - 1;
                ggVar.m20293c(i2);
                return;
            }
            m20282a().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }

    /* renamed from: a */
    private final Iterator<Map.Entry<K, V>> m20282a() {
        Map map;
        if (this.f22252c == null) {
            map = this.f22253d.f22235c;
            this.f22252c = map.entrySet().iterator();
        }
        return this.f22252c;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        List list2;
        this.f22251b = true;
        int i = this.f22250a + 1;
        this.f22250a = i;
        list = this.f22253d.f22234b;
        if (i >= list.size()) {
            return (Map.Entry) m20282a().next();
        }
        list2 = this.f22253d.f22234b;
        return (Map.Entry) list2.get(this.f22250a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3621go(C3613gg ggVar, C3612gf gfVar) {
        this(ggVar);
    }
}
