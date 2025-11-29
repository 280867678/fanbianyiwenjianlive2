package tencent.p106cn;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import java.util.ArrayList;
import tencent.p043an.WQSQCategoryListFragment;
import tencent.p138dn.WQSQRecommendVideoFragment;
import tencent.p233gn.WQSQVideosFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.cn.d */
/* loaded from: classes.dex */
public final class WQSQMainTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C1411f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQSQMainTabFragment(C1411f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        ArrayList<WQSQNavInfo> arrayList = this.this$0.f6998j0;
        if (arrayList == null) {
            C5964j.m2147k("navInfos");
            throw null;
        } else if (arrayList.get(i).getType() == 39) {
            ArrayList<WQSQNavInfo> arrayList2 = this.this$0.f6998j0;
            if (arrayList2 != null) {
                WQSQNavInfo wQSQNavInfo = arrayList2.get(i);
                C5964j.m2154d(wQSQNavInfo, "navInfos[position]");
                WQSQNavInfo wQSQNavInfo2 = wQSQNavInfo;
                C5964j.m2153e(wQSQNavInfo2, "navInfo");
                WQSQRecommendVideoFragment iVar = new WQSQRecommendVideoFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("key_activity_param_1", wQSQNavInfo2);
                iVar.m936R0(bundle);
                return iVar;
            }
            C5964j.m2147k("navInfos");
            throw null;
        } else {
            ArrayList<WQSQNavInfo> arrayList3 = this.this$0.f6998j0;
            if (arrayList3 == null) {
                C5964j.m2147k("navInfos");
                throw null;
            } else if (arrayList3.get(i).getType() == 9) {
                ArrayList<WQSQNavInfo> arrayList4 = this.this$0.f6998j0;
                if (arrayList4 != null) {
                    WQSQNavInfo wQSQNavInfo3 = arrayList4.get(i);
                    C5964j.m2154d(wQSQNavInfo3, "navInfos[position]");
                    WQSQNavInfo wQSQNavInfo4 = wQSQNavInfo3;
                    C5964j.m2153e(wQSQNavInfo4, "navInfo");
                    WQSQCategoryListFragment fVar = new WQSQCategoryListFragment();
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelable("LT_VIDEOS_PATH_KEY", wQSQNavInfo4);
                    fVar.m936R0(bundle2);
                    return fVar;
                }
                C5964j.m2147k("navInfos");
                throw null;
            } else {
                ArrayList<WQSQNavInfo> arrayList5 = this.this$0.f6998j0;
                if (arrayList5 != null) {
                    WQSQNavInfo wQSQNavInfo5 = arrayList5.get(i);
                    C5964j.m2154d(wQSQNavInfo5, "navInfos[position]");
                    return WQSQVideosFragment.m8398p1("DATA_FROM_NAV", wQSQNavInfo5);
                }
                C5964j.m2147k("navInfos");
                throw null;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        ArrayList<WQSQNavInfo> arrayList = this.this$0.f6998j0;
        if (arrayList != null) {
            return arrayList.size();
        }
        C5964j.m2147k("navInfos");
        throw null;
    }
}
