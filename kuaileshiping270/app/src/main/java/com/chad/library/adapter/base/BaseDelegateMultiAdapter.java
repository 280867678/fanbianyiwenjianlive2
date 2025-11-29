package com.chad.library.adapter.base;

import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class BaseDelegateMultiAdapter<T, VH extends BaseViewHolder> extends BaseQuickAdapter<T, VH> {
    public oOO0<T> OooOoOO;

    public BaseDelegateMultiAdapter() {
        this(null, 1, null);
    }

    public /* synthetic */ BaseDelegateMultiAdapter(List list, int i, C1728ow owVar) {
        this((i & 1) != 0 ? null : list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public int OooOo0(int i) {
        oOO0<T> OoooooO = OoooooO();
        if (OoooooO != null) {
            return OoooooO.OooO00o(OooOOoo(), i);
        }
        throw new IllegalStateException("Please use setMultiTypeDelegate first!".toString());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public VH OoooO00(ViewGroup viewGroup, int i) {
        C1907tw.OooO0o(viewGroup, "parent");
        oOO0<T> OoooooO = OoooooO();
        if (OoooooO == null) {
            throw new IllegalStateException("Please use setMultiTypeDelegate first!".toString());
        }
        OoooooO.OooO0O0(i);
        throw null;
    }

    public final oOO0<T> OoooooO() {
        return this.OooOoOO;
    }

    public BaseDelegateMultiAdapter(List<T> list) {
        super(0, list);
    }
}
