package tencent.p506ph;

import android.os.Bundle;
import com.qq.ssw6.R;
import tencent.p222gc.BottomNavigationTab;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p599sh.LTAVCategoryMainFragment;
import tencent.p599sh.LTCategoryListFragment;
import tencent.p768y0.Fragment;

/* compiled from: LTMainActivity.kt */
/* renamed from: tencent.ph.e */
/* loaded from: classes.dex */
public final class C4349e extends BottomNavigationTab {

    /* renamed from: c */
    public final /* synthetic */ int f17257c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4349e(int i, int i2) {
        super(R.string.lt_nav_tab_category_title, i2);
        this.f17257c = i;
    }

    @Override // tencent.p222gc.BottomNavigationTab
    /* renamed from: a */
    public Fragment mo94a() {
        int i = this.f17257c;
        if (i == EnumC4689a.FuLaoWuMa_GuoNei.type) {
            return LTAVCategoryMainFragment.f20311l0.m3507a(i, C4211b.m5270a("AV女优", "原创系列", "成人节目"));
        }
        LTCategoryListFragment b0Var = new LTCategoryListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        b0Var.m936R0(bundle);
        return b0Var;
    }
}
