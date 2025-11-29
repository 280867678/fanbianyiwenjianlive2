package com.chad.library.adapter.base;

import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class BaseSectionQuickAdapter<T extends oOO0O0O, VH extends BaseViewHolder> extends BaseMultiItemQuickAdapter<T, VH> {
    public final int OooOoo0;

    public BaseSectionQuickAdapter(@LayoutRes int i, List<T> list) {
        super(list);
        this.OooOoo0 = i;
        OoooooO(-99, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: Oooo */
    public void onBindViewHolder(VH vh, int i, List<Object> list) {
        C1907tw.OooO0o(vh, "holder");
        C1907tw.OooO0o(list, "payloads");
        if (list.isEmpty()) {
            onBindViewHolder(vh, i);
        } else if (vh.getItemViewType() == -99) {
            ooOO(vh, (oOO0O0O) getItem(i - OooOo()), list);
        } else {
            super.onBindViewHolder(vh, i, list);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public boolean Oooo0oO(int i) {
        return super.Oooo0oO(i) || i == -99;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: Oooo0oo */
    public void onBindViewHolder(VH vh, int i) {
        C1907tw.OooO0o(vh, "holder");
        if (vh.getItemViewType() == -99) {
            o0OoOo0(vh, (oOO0O0O) getItem(i - OooOo()));
        } else {
            super.onBindViewHolder(vh, i);
        }
    }

    public final void o00O0O(@LayoutRes int i) {
        OoooooO(-100, i);
    }

    public abstract void o0OoOo0(VH vh, T t);

    public void ooOO(VH vh, T t, List<Object> list) {
        C1907tw.OooO0o(vh, "helper");
        C1907tw.OooO0o(t, "item");
        C1907tw.OooO0o(list, "payloads");
    }

    public BaseSectionQuickAdapter(@LayoutRes int i, @LayoutRes int i2, List<T> list) {
        this(i, list);
        o00O0O(i2);
    }
}
