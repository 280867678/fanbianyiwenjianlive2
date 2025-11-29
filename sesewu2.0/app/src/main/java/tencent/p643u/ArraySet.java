package tencent.p643u;

import java.util.Map;

/* renamed from: tencent.u.b */
/* loaded from: classes.dex */
public class ArraySet extends MapCollections<E, E> {
    public final /* synthetic */ C5537c this$0;

    public ArraySet(C5537c cVar) {
        this.this$0 = cVar;
    }

    @Override // tencent.p643u.MapCollections
    /* renamed from: a */
    public void mo3250a() {
        this.this$0.clear();
    }

    @Override // tencent.p643u.MapCollections
    /* renamed from: b */
    public Object mo3249b(int i, int i2) {
        return this.this$0.f20898b[i];
    }

    @Override // tencent.p643u.MapCollections
    /* renamed from: c */
    public Map<E, E> mo3248c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // tencent.p643u.MapCollections
    /* renamed from: d */
    public int mo3247d() {
        return this.this$0.f20899c;
    }

    @Override // tencent.p643u.MapCollections
    /* renamed from: e */
    public int mo3246e(Object obj) {
        return this.this$0.indexOf(obj);
    }

    @Override // tencent.p643u.MapCollections
    /* renamed from: f */
    public int mo3245f(Object obj) {
        return this.this$0.indexOf(obj);
    }

    @Override // tencent.p643u.MapCollections
    /* renamed from: g */
    public void mo3244g(E e, E e2) {
        this.this$0.add(e);
    }

    @Override // tencent.p643u.MapCollections
    /* renamed from: h */
    public void mo3243h(int i) {
        this.this$0.m3273j(i);
    }

    @Override // tencent.p643u.MapCollections
    /* renamed from: i */
    public E mo3242i(int i, E e) {
        throw new UnsupportedOperationException("not a map");
    }
}
