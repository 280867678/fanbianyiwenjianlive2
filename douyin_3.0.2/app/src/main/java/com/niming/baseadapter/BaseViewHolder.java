package com.niming.baseadapter;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.niming.baseadapter.c */
/* loaded from: classes2.dex */
public class BaseViewHolder extends RecyclerView.AbstractC0832u {

    /* renamed from: F */
    private SparseArray<View> f26449F = new SparseArray<>();

    public BaseViewHolder(View view) {
        super(view);
    }

    /* renamed from: a */
    public static BaseViewHolder m9842a(View view, View view2) {
        if (view != null) {
            return (BaseViewHolder) view.getTag();
        }
        BaseViewHolder cVar = new BaseViewHolder(view2);
        view2.setTag(cVar);
        return cVar;
    }

    @Deprecated
    /* renamed from: c */
    public <T extends View> T m9841c(int i) {
        return (T) m9840d(i);
    }

    /* renamed from: d */
    public <T extends View> T m9840d(int i) {
        T t = (T) this.f26449F.get(i);
        if (t == null && (t = (T) this.f6243a.findViewById(i)) != null) {
            this.f26449F.put(i, t);
        }
        return t;
    }
}
