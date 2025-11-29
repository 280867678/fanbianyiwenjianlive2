package com.google.android.exoplayer2.util;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* loaded from: classes3.dex */
public class oOOOoo00 {
    public oOOO00 OooO00o;
    public boolean OooO0Oo;
    public boolean OooO0o;
    public boolean OooOO0;
    public final BaseQuickAdapter<?, ?> OooOO0O;
    public boolean OooO0O0 = true;
    public oOOO0O0o OooO0OO = oOOO0O0o.Complete;
    public oOOO00o0 OooO0o0 = oOOo0O00.OooO00o();
    public boolean OooO0oO = true;
    public boolean OooO0oo = true;
    public int OooO = 1;

    /* loaded from: classes3.dex */
    public static final class OooO00o implements Runnable {
        public final /* synthetic */ RecyclerView.LayoutManager OooO0o0;

        public OooO00o(RecyclerView.LayoutManager layoutManager) {
            this.OooO0o0 = layoutManager;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (oOOOoo00.this.OooOOOO((LinearLayoutManager) this.OooO0o0)) {
                oOOOoo00.this.OooO0O0 = true;
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0O0 implements Runnable {
        public final /* synthetic */ RecyclerView.LayoutManager OooO0o0;

        public OooO0O0(RecyclerView.LayoutManager layoutManager) {
            this.OooO0o0 = layoutManager;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int[] iArr = new int[((StaggeredGridLayoutManager) this.OooO0o0).getSpanCount()];
            ((StaggeredGridLayoutManager) this.OooO0o0).findLastCompletelyVisibleItemPositions(iArr);
            if (oOOOoo00.this.OooOO0o(iArr) + 1 != oOOOoo00.this.OooOO0O.getItemCount()) {
                oOOOoo00.this.OooO0O0 = true;
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0OO implements Runnable {
        public OooO0OO() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            oOOO00 oooo00 = oOOOoo00.this.OooO00o;
            if (oooo00 != null) {
                oooo00.OooO00o();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0o implements View.OnClickListener {
        public OooO0o() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (oOOOoo00.this.OooO() == oOOO0O0o.Fail) {
                oOOOoo00.this.OooOo00();
            } else if (oOOOoo00.this.OooO() == oOOO0O0o.Complete) {
                oOOOoo00.this.OooOo00();
            } else if (oOOOoo00.this.OooO0oo() && oOOOoo00.this.OooO() == oOOO0O0o.End) {
                oOOOoo00.this.OooOo00();
            }
        }
    }

    public oOOOoo00(BaseQuickAdapter<?, ?> baseQuickAdapter) {
        C1907tw.OooO0o(baseQuickAdapter, "baseQuickAdapter");
        this.OooOO0O = baseQuickAdapter;
    }

    public static /* synthetic */ void OooOOoo(oOOOoo00 oooooo00, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            oooooo00.OooOOo(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreEnd");
    }

    public final oOOO0O0o OooO() {
        return this.OooO0OO;
    }

    public final void OooO0o(int i) {
        oOOO0O0o oooo0o0o;
        if (this.OooO0oO && OooOOO0() && i >= this.OooOO0O.getItemCount() - this.OooO && (oooo0o0o = this.OooO0OO) == oOOO0O0o.Complete && oooo0o0o != oOOO0O0o.Loading && this.OooO0O0) {
            OooOOO();
        }
    }

    public final void OooO0oO() {
        RecyclerView.LayoutManager layoutManager;
        if (!this.OooO0oo) {
            this.OooO0O0 = false;
            RecyclerView OooOooO = this.OooOO0O.OooOooO();
            if (OooOooO != null && (layoutManager = OooOooO.getLayoutManager()) != null) {
                C1907tw.OooO0O0(layoutManager, "recyclerView.layoutManager ?: return");
                if (layoutManager instanceof LinearLayoutManager) {
                    OooOooO.postDelayed(new OooO00o(layoutManager), 50L);
                } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                    OooOooO.postDelayed(new OooO0O0(layoutManager), 50L);
                }
            }
        }
    }

    public final boolean OooO0oo() {
        return this.OooO0o;
    }

    public final oOOO00o0 OooOO0() {
        return this.OooO0o0;
    }

    public final int OooOO0O() {
        if (this.OooOO0O.Oooo0OO()) {
            return -1;
        }
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.OooOO0O;
        return baseQuickAdapter.OooOo() + baseQuickAdapter.OooOOoo().size() + baseQuickAdapter.OooOo0O();
    }

    public final int OooOO0o(int[] iArr) {
        int i = -1;
        if (iArr != null) {
            if (!(iArr.length == 0)) {
                for (int i2 : iArr) {
                    if (i2 > i) {
                        i = i2;
                    }
                }
            }
        }
        return i;
    }

    public final void OooOOO() {
        this.OooO0OO = oOOO0O0o.Loading;
        RecyclerView OooOooO = this.OooOO0O.OooOooO();
        if (OooOooO != null) {
            OooOooO.post(new OooO0OO());
            return;
        }
        oOOO00 oooo00 = this.OooO00o;
        if (oooo00 != null) {
            oooo00.OooO00o();
        }
    }

    public final boolean OooOOO0() {
        if (this.OooO00o == null || !this.OooOO0) {
            return false;
        }
        if (this.OooO0OO != oOOO0O0o.End || !this.OooO0Oo) {
            return !this.OooOO0O.OooOOoo().isEmpty();
        }
        return false;
    }

    public final boolean OooOOOO(LinearLayoutManager linearLayoutManager) {
        return (linearLayoutManager.findLastCompletelyVisibleItemPosition() + 1 == this.OooOO0O.getItemCount() && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0) ? false : true;
    }

    public final boolean OooOOOo() {
        return this.OooO0OO == oOOO0O0o.Loading;
    }

    public final void OooOOo(boolean z) {
        if (OooOOO0()) {
            this.OooO0Oo = z;
            this.OooO0OO = oOOO0O0o.End;
            if (z) {
                this.OooOO0O.notifyItemRemoved(OooOO0O());
            } else {
                this.OooOO0O.notifyItemChanged(OooOO0O());
            }
        }
    }

    public final void OooOOo0() {
        if (OooOOO0()) {
            this.OooO0OO = oOOO0O0o.Complete;
            this.OooOO0O.notifyItemChanged(OooOO0O());
            OooO0oO();
        }
    }

    public final void OooOo(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "viewHolder");
        baseViewHolder.itemView.setOnClickListener(new OooO0o());
    }

    public final void OooOo0() {
        if (this.OooO00o != null) {
            OooOo0O(true);
            this.OooO0OO = oOOO0O0o.Complete;
        }
    }

    public final void OooOo00() {
        oOOO0O0o oooo0o0o = this.OooO0OO;
        oOOO0O0o oooo0o0o2 = oOOO0O0o.Loading;
        if (oooo0o0o != oooo0o0o2) {
            this.OooO0OO = oooo0o0o2;
            this.OooOO0O.notifyItemChanged(OooOO0O());
            OooOOO();
        }
    }

    public final void OooOo0O(boolean z) {
        boolean OooOOO0 = OooOOO0();
        this.OooOO0 = z;
        boolean OooOOO02 = OooOOO0();
        if (OooOOO0) {
            if (!OooOOO02) {
                this.OooOO0O.notifyItemRemoved(OooOO0O());
            }
        } else if (OooOOO02) {
            this.OooO0OO = oOOO0O0o.Complete;
            this.OooOO0O.notifyItemInserted(OooOO0O());
        }
    }

    public void OooOo0o(oOOO00 oooo00) {
        this.OooO00o = oooo00;
        OooOo0O(true);
    }
}
