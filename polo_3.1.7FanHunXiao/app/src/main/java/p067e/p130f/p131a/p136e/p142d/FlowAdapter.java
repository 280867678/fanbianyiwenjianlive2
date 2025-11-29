package p067e.p130f.p131a.p136e.p142d;

import android.view.View;
import java.util.List;

/* renamed from: e.f.a.e.d.a */
/* loaded from: classes.dex */
public abstract class FlowAdapter<T> {

    /* renamed from: a */
    public List<T> f13241a;

    public FlowAdapter(List<T> list) {
        this.f13241a = list;
    }

    /* renamed from: a */
    public int m9018a() {
        List<T> list = this.f13241a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public abstract View mo9017a(int i);
}
