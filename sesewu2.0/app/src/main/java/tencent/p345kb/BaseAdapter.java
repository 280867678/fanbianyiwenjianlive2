package tencent.p345kb;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: tencent.kb.a */
/* loaded from: classes.dex */
public abstract class BaseAdapter<T> extends RecyclerView.AbstractC0158g {

    /* renamed from: a */
    public List<T> f12776a = new ArrayList();

    /* renamed from: a */
    public void m7374a(List list) {
        this.f12776a.clear();
        if (list != null && !list.isEmpty()) {
            this.f12776a.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f12776a.size();
    }
}
