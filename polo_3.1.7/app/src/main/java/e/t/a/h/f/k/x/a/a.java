package e.t.a.h.f.k.x.a;

import java.util.List;

/* compiled from: ArrayWheelAdapter.java */
/* loaded from: classes2.dex */
public class a<T> implements c {

    /* renamed from: a  reason: collision with root package name */
    public List<T> f13664a;

    public a(List<T> list) {
        this.f13664a = list;
    }

    @Override // e.t.a.h.f.k.x.a.c
    public int a() {
        return this.f13664a.size();
    }

    @Override // e.t.a.h.f.k.x.a.c
    public Object getItem(int i2) {
        return (i2 < 0 || i2 >= this.f13664a.size()) ? "" : this.f13664a.get(i2);
    }
}
