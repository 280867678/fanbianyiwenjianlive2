package e.f.a.e.d;

import android.view.View;
import java.util.List;

/* compiled from: FlowAdapter.java */
/* loaded from: classes.dex */
public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public List<T> f8762a;

    public a(List<T> list) {
        this.f8762a = list;
    }

    public int a() {
        List<T> list = this.f8762a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public abstract View a(int i2);
}
