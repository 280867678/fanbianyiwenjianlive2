package tencent.p724wi;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.wi.h */
/* loaded from: classes.dex */
public final class MMNovelActivity extends FragmentStateAdapter {
    public final /* synthetic */ com.qq.ssw.v2.nidongde.maomi.novel.MMNovelActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMNovelActivity(com.qq.ssw.v2.nidongde.maomi.novel.MMNovelActivity mMNovelActivity) {
        super(mMNovelActivity);
        this.this$0 = mMNovelActivity;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        Integer num = this.this$0.f2882p.get(i);
        C5964j.m2154d(num, "paths[position]");
        int intValue = num.intValue();
        Bundle bundle = new Bundle();
        bundle.putInt("NOVEL_TYPE_KEY", intValue);
        NovelListFragment jVar = new NovelListFragment();
        jVar.m936R0(bundle);
        return jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f2882p.size();
    }
}
