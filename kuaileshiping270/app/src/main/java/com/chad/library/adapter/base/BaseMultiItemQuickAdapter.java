package com.chad.library.adapter.base;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.EnumC1724os;
import com.google.android.exoplayer2.util.oOO0O0O0;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class BaseMultiItemQuickAdapter<T extends oOO0O0O0, VH extends BaseViewHolder> extends BaseQuickAdapter<T, VH> {
    public final AbstractC1615ls OooOoOO;

    /* loaded from: classes3.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<SparseIntArray> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final SparseIntArray invoke() {
            return new SparseIntArray();
        }
    }

    public BaseMultiItemQuickAdapter() {
        this(null, 1, null);
    }

    public /* synthetic */ BaseMultiItemQuickAdapter(List list, int i, C1728ow owVar) {
        this((i & 1) != 0 ? null : list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public int OooOo0(int i) {
        return ((oOO0O0O0) OooOOoo().get(i)).getItemType();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public VH OoooO00(ViewGroup viewGroup, int i) {
        C1907tw.OooO0o(viewGroup, "parent");
        int i2 = Ooooooo().get(i);
        if (i2 != 0) {
            return OooOOOO(viewGroup, i2);
        }
        throw new IllegalArgumentException(("ViewType: " + i + " found layoutResId，please use addItemType() first!").toString());
    }

    public final void OoooooO(int i, @LayoutRes int i2) {
        Ooooooo().put(i, i2);
    }

    public final SparseIntArray Ooooooo() {
        return (SparseIntArray) this.OooOoOO.getValue();
    }

    public BaseMultiItemQuickAdapter(List<T> list) {
        super(0, list);
        this.OooOoOO = C1687ns.OooO00o(EnumC1724os.NONE, OooO00o.OooO0Oo);
    }
}
