package com.cxw.hv_lusir.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.cxw.hv_lusir.p015ui.fragment.SortDetailChildFragment;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class LuSirVp2ActivityAdapter extends FragmentStateAdapter {
    public final String OooO00o;
    public final int OooO0O0;
    public final boolean OooO0OO;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LuSirVp2ActivityAdapter(String str, int i, boolean z, FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        C1907tw.OooO0o0(str, "tag");
        C1907tw.OooO0o0(fragmentActivity, "fm");
        this.OooO00o = str;
        this.OooO0O0 = i;
        this.OooO0OO = z;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        return SortDetailChildFragment.OooOOOO.OooO00o(i, this.OooO00o, this.OooO0OO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.OooO0O0;
    }
}
