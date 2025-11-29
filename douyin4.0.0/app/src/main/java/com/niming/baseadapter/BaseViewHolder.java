package com.niming.baseadapter;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.niming.baseadapter.c */
/* loaded from: classes2.dex */
public class BaseViewHolder extends RecyclerView.AbstractC0959t {

    /* renamed from: a */
    private SparseArray<View> f28634a = new SparseArray<>();

    public BaseViewHolder(View view) {
        super(view);
    }

    /* renamed from: a */
    public static BaseViewHolder m12264a(View view, View view2) {
        if (view != null) {
            return (BaseViewHolder) view.getTag();
        }
        BaseViewHolder cVar = new BaseViewHolder(view2);
        view2.setTag(cVar);
        return cVar;
    }

    @Deprecated
    /* renamed from: a */
    public <T extends View> T m12265a(int i) {
        return (T) m12263b(i);
    }

    /* renamed from: b */
    public <T extends View> T m12263b(int i) {
        T t = (T) this.f28634a.get(i);
        if (t == null && (t = (T) this.itemView.findViewById(i)) != null) {
            this.f28634a.put(i, t);
        }
        return t;
    }
}
