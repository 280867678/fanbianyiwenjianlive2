package p067e.slzhibo.library.ui.view.widget.pickView.adapter;

import java.util.List;

/* renamed from: e.t.a.h.f.k.x.a.a */
/* loaded from: classes2.dex */
public class ArrayWheelAdapter<T> implements WheelAdapter {

    /* renamed from: a */
    public List<T> f19745a;

    public ArrayWheelAdapter(List<T> list) {
        this.f19745a = list;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p415a.WheelAdapter
    /* renamed from: a */
    public int mo1971a() {
        return this.f19745a.size();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p415a.WheelAdapter
    public Object getItem(int i) {
        return (i < 0 || i >= this.f19745a.size()) ? "" : this.f19745a.get(i);
    }
}
