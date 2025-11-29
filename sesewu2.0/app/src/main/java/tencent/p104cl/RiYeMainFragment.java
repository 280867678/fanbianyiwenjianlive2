package tencent.p104cl;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p168el.RiYeVideosFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;
import tencent.p819zk.RiYeCategoryFragment;

/* renamed from: tencent.cl.g */
/* loaded from: classes.dex */
public final class RiYeMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C1406i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiYeMainFragment(C1406i iVar) {
        super(iVar);
        this.this$0 = iVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        Object obj = this.this$0.f6986i0.get(i).second;
        C5964j.m2154d(obj, "channels[position].second");
        if (((Number) obj).intValue() < 0) {
            Object obj2 = this.this$0.f6986i0.get(i).first;
            C5964j.m2154d(obj2, "channels[position].first");
            String str = (String) obj2;
            C5964j.m2153e(str, "path");
            RiYeCategoryFragment gVar = new RiYeCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", str);
            gVar.m936R0(bundle);
            return gVar;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.this$0.f6986i0.get(i).first);
        sb.append(',');
        sb.append(this.this$0.f6986i0.get(i).second);
        String sb2 = sb.toString();
        C5964j.m2153e(sb2, "path");
        RiYeVideosFragment gVar2 = new RiYeVideosFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString("LT_VIDEOS_PATH_KEY", sb2);
        gVar2.m936R0(bundle2);
        return gVar2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f6986i0.size();
    }
}
