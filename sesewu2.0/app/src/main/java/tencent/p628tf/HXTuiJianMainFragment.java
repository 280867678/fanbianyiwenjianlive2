package tencent.p628tf;

import com.qq.ssw6.R;
import tencent.p222gc.BottomNavigationTab;
import tencent.p768y0.Fragment;

/* renamed from: tencent.tf.p */
/* loaded from: classes.dex */
public final class HXTuiJianMainFragment extends BottomNavigationTab {
    public HXTuiJianMainFragment() {
        super(R.string.hx_tui_jian_type_zhi_bo, R.drawable.mm_tab_videos_selector);
    }

    @Override // tencent.p222gc.BottomNavigationTab
    /* renamed from: a */
    public Fragment mo94a() {
        return new HXLiveListFragment();
    }
}
