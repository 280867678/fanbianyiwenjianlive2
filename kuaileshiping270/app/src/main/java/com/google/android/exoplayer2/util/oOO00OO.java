package com.google.android.exoplayer2.util;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class oOO00OO<T, VH extends BaseViewHolder> {
    public final AbstractC1615ls OooO00o = C1687ns.OooO00o(EnumC1724os.NONE, OooO00o.OooO0Oo);
    public final AbstractC1615ls OooO0O0 = C1687ns.OooO00o(EnumC1724os.NONE, OooO0O0.OooO0Oo);
    public BaseBinderAdapter OooO0OO;
    public Context OooO0Oo;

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

    public final ArrayList<Integer> OooO() {
        return (ArrayList) this.OooO0O0.getValue();
    }

    public final void OooO00o(@IdRes int... iArr) {
        C1907tw.OooO0o(iArr, "ids");
        for (int i : iArr) {
            OooO0oO().add(Integer.valueOf(i));
        }
    }

    public abstract void OooO0O0(VH vh, T t);

    public void OooO0OO(VH vh, T t, List<? extends Object> list) {
        C1907tw.OooO0o(vh, "holder");
        C1907tw.OooO0o(list, "payloads");
    }

    public final BaseBinderAdapter OooO0Oo() {
        BaseBinderAdapter baseBinderAdapter = this.OooO0OO;
        if (baseBinderAdapter == null) {
            throw new IllegalStateException(("This " + this + " has not been attached to BaseBinderAdapter yet.\n                    You should not call the method before addItemBinder().").toString());
        } else if (baseBinderAdapter != null) {
            return baseBinderAdapter;
        } else {
            C1907tw.OooOOO();
            throw null;
        }
    }

    public final ArrayList<Integer> OooO0o() {
        return OooO();
    }

    public final ArrayList<Integer> OooO0o0() {
        return OooO0oO();
    }

    public final ArrayList<Integer> OooO0oO() {
        return (ArrayList) this.OooO00o.getValue();
    }

    public final Context OooO0oo() {
        Context context = this.OooO0Oo;
        if (context == null) {
            throw new IllegalStateException(("This " + this + " has not been attached to BaseBinderAdapter yet.\n                    You should not call the method before onCreateViewHolder().").toString());
        } else if (context != null) {
            return context;
        } else {
            C1907tw.OooOOO();
            throw null;
        }
    }

    public void OooOO0(VH vh, View view, T t, int i) {
        C1907tw.OooO0o(vh, "holder");
        C1907tw.OooO0o(view, "view");
    }

    public boolean OooOO0O(VH vh, View view, T t, int i) {
        C1907tw.OooO0o(vh, "holder");
        C1907tw.OooO0o(view, "view");
        return false;
    }

    public void OooOO0o(VH vh, View view, T t, int i) {
        C1907tw.OooO0o(vh, "holder");
        C1907tw.OooO0o(view, "view");
    }

    public boolean OooOOO(VH vh) {
        C1907tw.OooO0o(vh, "holder");
        return false;
    }

    public abstract VH OooOOO0(ViewGroup viewGroup, int i);

    public boolean OooOOOO(VH vh, View view, T t, int i) {
        C1907tw.OooO0o(vh, "holder");
        C1907tw.OooO0o(view, "view");
        return false;
    }

    public void OooOOOo(VH vh) {
        C1907tw.OooO0o(vh, "holder");
    }

    public final void OooOOo(BaseBinderAdapter baseBinderAdapter) {
        this.OooO0OO = baseBinderAdapter;
    }

    public void OooOOo0(VH vh) {
        C1907tw.OooO0o(vh, "holder");
    }

    public final void OooOOoo(Context context) {
        this.OooO0Oo = context;
    }
}
