package defpackage;

import java.util.List;

/* compiled from: ArrayWheelAdapter.java */
/* renamed from: i3  reason: default package */
/* loaded from: classes.dex */
public class i3<T> implements b4 {
    private List<T> a;

    public i3(List<T> list) {
        this.a = list;
    }

    @Override // defpackage.b4
    public int a() {
        return this.a.size();
    }

    @Override // defpackage.b4
    public Object getItem(int i) {
        return (i < 0 || i >= this.a.size()) ? "" : this.a.get(i);
    }
}
