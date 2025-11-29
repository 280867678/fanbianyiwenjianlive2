package tencent.p754xh;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.xh.j */
/* loaded from: classes.dex */
public final class LTVideosMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C6784l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTVideosMainFragment(C6784l lVar) {
        super(lVar);
        this.this$0 = lVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        String str = this.this$0.f25458i0.get(i).f20631b;
        String str2 = this.this$0.f25458i0.get(i).f20630a;
        int i2 = this.this$0.f25460k0;
        C5964j.m2153e(str, "path");
        C5964j.m2153e(str2, "category");
        LTVideosFragment iVar = new LTVideosFragment();
        Bundle f = outline.m3629f("LT_VIDEOS_PATH_KEY", str, "LT_VIDEOS_CATEGORY_TITLE_KEY", str2);
        f.putInt("key_activity_param_platform", i2);
        iVar.m936R0(f);
        return iVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f25458i0.size();
    }
}
