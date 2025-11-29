package tencent.p383li;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p768y0.Fragment;

/* renamed from: tencent.li.k */
/* loaded from: classes.dex */
public final class ManManLuNovelFragment extends FragmentStateAdapter {
    public final /* synthetic */ C3124n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManManLuNovelFragment(C3124n nVar) {
        super(nVar);
        this.this$0 = nVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        int id = this.this$0.f13433l0.get(i).getId();
        Bundle bundle = new Bundle();
        bundle.putInt("NOVEL_TYPE_KEY", id);
        ManManLuNovelListFragment pVar = new ManManLuNovelListFragment();
        pVar.m936R0(bundle);
        return pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f13433l0.size();
    }
}
