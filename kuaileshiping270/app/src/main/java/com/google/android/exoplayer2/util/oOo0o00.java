package com.google.android.exoplayer2.util;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class oOo0o00<T> {
    public final AbstractC1615ls OooO00o = C1687ns.OooO00o(EnumC1724os.NONE, OooO00o.OooO0Oo);
    public final AbstractC1615ls OooO0O0 = C1687ns.OooO00o(EnumC1724os.NONE, OooO0O0.OooO0Oo);

    /* loaded from: classes3.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<ArrayList<Integer>> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ArrayList<Integer> invoke() {
            return new ArrayList<>();
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<ArrayList<Integer>> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ArrayList<Integer> invoke() {
            return new ArrayList<>();
        }
    }

    public boolean OooO(BaseViewHolder baseViewHolder, View view, T t, int i) {
        C1907tw.OooO0o(baseViewHolder, "helper");
        C1907tw.OooO0o(view, "view");
        return false;
    }

    public abstract void OooO00o(BaseViewHolder baseViewHolder, T t);

    public void OooO0O0(BaseViewHolder baseViewHolder, T t, List<? extends Object> list) {
        C1907tw.OooO0o(baseViewHolder, "helper");
        C1907tw.OooO0o(list, "payloads");
    }

    public final ArrayList<Integer> OooO0OO() {
        return OooO0o0();
    }

    public final ArrayList<Integer> OooO0Oo() {
        return OooO0oO();
    }

    @LayoutRes
    public abstract int OooO0o();

    public final ArrayList<Integer> OooO0o0() {
        return (ArrayList) this.OooO00o.getValue();
    }

    public final ArrayList<Integer> OooO0oO() {
        return (ArrayList) this.OooO0O0.getValue();
    }

    public void OooO0oo(BaseViewHolder baseViewHolder, View view, T t, int i) {
        C1907tw.OooO0o(baseViewHolder, "helper");
        C1907tw.OooO0o(view, "view");
    }

    public void OooOO0(BaseViewHolder baseViewHolder, View view, T t, int i) {
        C1907tw.OooO0o(baseViewHolder, "helper");
        C1907tw.OooO0o(view, "view");
    }

    public BaseViewHolder OooOO0O(ViewGroup viewGroup, int i) {
        C1907tw.OooO0o(viewGroup, "parent");
        return new BaseViewHolder(oo000000.OooO00o(viewGroup, OooO0o()));
    }

    public boolean OooOO0o(BaseViewHolder baseViewHolder, View view, T t, int i) {
        C1907tw.OooO0o(baseViewHolder, "helper");
        C1907tw.OooO0o(view, "view");
        return false;
    }

    public void OooOOO(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "holder");
    }

    public void OooOOO0(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "holder");
    }

    public void OooOOOO(BaseViewHolder baseViewHolder, int i) {
        C1907tw.OooO0o(baseViewHolder, "viewHolder");
    }

    public final void OooOOOo(Context context) {
        C1907tw.OooO0o(context, "<set-?>");
    }
}
