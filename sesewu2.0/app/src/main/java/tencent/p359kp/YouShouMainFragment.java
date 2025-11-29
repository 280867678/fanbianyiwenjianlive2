package tencent.p359kp;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p297ip.YouShouCategoryFragment;
import tencent.p452np.YouShouVideosFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.kp.d */
/* loaded from: classes.dex */
public final class YouShouMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C2986f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YouShouMainFragment(C2986f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        if (C5964j.m2157a(this.this$0.f12957i0.get(i), "%E7%B2%BE%E9%80%89") || C5964j.m2157a(this.this$0.f12957i0.get(i), "%E7%83%AD%E9%97%A8")) {
            String str = this.this$0.f12957i0.get(i);
            C5964j.m2153e(str, "path");
            YouShouCategoryFragment hVar = new YouShouCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", str);
            hVar.m936R0(bundle);
            return hVar;
        }
        String str2 = this.this$0.f12957i0.get(i);
        C5964j.m2153e(str2, "path");
        YouShouVideosFragment jVar = new YouShouVideosFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString("LT_VIDEOS_PATH_KEY", str2);
        jVar.m936R0(bundle2);
        return jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f12957i0.size();
    }
}
