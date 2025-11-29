package com.niming.baseadapter;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: BaseViewHolder.java */
/* loaded from: classes2.dex */
public class c extends RecyclerView.a0 {

    /* renamed from: a  reason: collision with root package name */
    private SparseArray<View> f8226a = new SparseArray<>();

    public c(View view) {
        super(view);
    }

    public static c a(View view, View view2) {
        if (view != null) {
            return (c) view.getTag();
        }
        c cVar = new c(view2);
        view2.setTag(cVar);
        return cVar;
    }

    @Deprecated
    public <T extends View> T getView(int i) {
        return (T) a(i);
    }

    public <T extends View> T a(int i) {
        T t = (T) this.f8226a.get(i);
        if (t == null && (t = (T) this.itemView.findViewById(i)) != null) {
            this.f8226a.put(i, t);
        }
        return t;
    }
}
