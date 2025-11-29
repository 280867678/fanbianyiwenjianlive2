package p067e.slzhibo.library.ui.view.widget.pickView.adapter;

/* renamed from: e.t.a.h.f.k.x.a.b */
/* loaded from: classes2.dex */
public class NumericWheelAdapter implements WheelAdapter {

    /* renamed from: a */
    public int f19746a;

    /* renamed from: b */
    public int f19747b;

    public NumericWheelAdapter(int i, int i2) {
        this.f19746a = i;
        this.f19747b = i2;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p415a.WheelAdapter
    /* renamed from: a */
    public int mo1971a() {
        return (this.f19747b - this.f19746a) + 1;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p415a.WheelAdapter
    public Object getItem(int i) {
        if (i < 0 || i >= mo1971a()) {
            return 0;
        }
        return Integer.valueOf(this.f19746a + i);
    }
}
