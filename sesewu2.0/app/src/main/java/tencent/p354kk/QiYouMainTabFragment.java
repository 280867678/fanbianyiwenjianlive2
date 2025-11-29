package tencent.p354kk;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouNavInfo;
import java.util.ArrayList;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.kk.p */
/* loaded from: classes.dex */
public final class QiYouMainTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C2956r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiYouMainTabFragment(C2956r rVar) {
        super(rVar);
        this.this$0 = rVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        ArrayList<QiYouNavInfo> arrayList = this.this$0.f12895j0;
        if (arrayList != null) {
            QiYouNavInfo qiYouNavInfo = arrayList.get(i);
            C5964j.m2154d(qiYouNavInfo, "navInfoData[position]");
            QiYouNavInfo qiYouNavInfo2 = qiYouNavInfo;
            C5964j.m2153e(qiYouNavInfo2, "navInfo");
            QiYouVideoWithCategoryFragment sVar = new QiYouVideoWithCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_activity_param_1", qiYouNavInfo2);
            sVar.m936R0(bundle);
            return sVar;
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        ArrayList<QiYouNavInfo> arrayList = this.this$0.f12895j0;
        if (arrayList != null) {
            return arrayList.size();
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }
}
