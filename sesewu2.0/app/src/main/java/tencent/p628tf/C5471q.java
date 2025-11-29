package tencent.p628tf;

import android.os.Bundle;
import com.qq.ssw6.R;
import tencent.p222gc.BottomNavigationTab;
import tencent.p768y0.Fragment;

/* compiled from: HXTuiJianMainFragment.kt */
/* renamed from: tencent.tf.q */
/* loaded from: classes.dex */
public final class C5471q extends BottomNavigationTab {
    public C5471q() {
        super(R.string.hx_tui_jian_type_re_dian, R.drawable.mm_tab_collections_selector);
    }

    @Override // tencent.p222gc.BottomNavigationTab
    /* renamed from: a */
    public Fragment mo94a() {
        HXReDianListFragment oVar = new HXReDianListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", 2);
        oVar.m936R0(bundle);
        return oVar;
    }
}
