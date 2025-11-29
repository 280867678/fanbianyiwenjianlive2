package tencent.p069bi;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDNavInfo;
import java.util.ArrayList;
import tencent.p197fi.MDVideoFragment;
import tencent.p197fi.MDVideoWithCategoryFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.bi.d */
/* loaded from: classes.dex */
public final class MDMainTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C1092f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDMainTabFragment(C1092f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        ArrayList<MDNavInfo> arrayList = this.this$0.f6073j0;
        if (arrayList == null) {
            C5964j.m2147k("navInfoData");
            throw null;
        } else if (arrayList.get(i).getFnav().isEmpty()) {
            ArrayList<MDNavInfo> arrayList2 = this.this$0.f6073j0;
            if (arrayList2 != null) {
                MDNavInfo mDNavInfo = arrayList2.get(i);
                C5964j.m2154d(mDNavInfo, "navInfoData[position]");
                MDNavInfo mDNavInfo2 = mDNavInfo;
                C5964j.m2153e(mDNavInfo2, "navInfo");
                MDVideoFragment nVar = new MDVideoFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("key_activity_param_1", mDNavInfo2);
                nVar.m936R0(bundle);
                return nVar;
            }
            C5964j.m2147k("navInfoData");
            throw null;
        } else {
            ArrayList<MDNavInfo> arrayList3 = this.this$0.f6073j0;
            if (arrayList3 != null) {
                MDNavInfo mDNavInfo3 = arrayList3.get(i);
                C5964j.m2154d(mDNavInfo3, "navInfoData[position]");
                MDNavInfo mDNavInfo4 = mDNavInfo3;
                C5964j.m2153e(mDNavInfo4, "navInfo");
                MDVideoWithCategoryFragment oVar = new MDVideoWithCategoryFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("key_activity_param_1", mDNavInfo4);
                oVar.m936R0(bundle2);
                return oVar;
            }
            C5964j.m2147k("navInfoData");
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        ArrayList<MDNavInfo> arrayList = this.this$0.f6073j0;
        if (arrayList != null) {
            return arrayList.size();
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }
}
