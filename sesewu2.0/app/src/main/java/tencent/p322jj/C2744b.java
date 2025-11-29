package tencent.p322jj;

import com.qq.ssw6.R;
import tencent.p222gc.BottomNavigationTab;
import tencent.p260hj.MTActorsFragment;
import tencent.p768y0.Fragment;

/* compiled from: MTMainActivity.kt */
/* renamed from: tencent.jj.b */
/* loaded from: classes.dex */
public final class C2744b extends BottomNavigationTab {
    public C2744b() {
        super(R.string.lt_nav_tab_category_title, R.drawable.lt_tab_category_selector);
    }

    @Override // tencent.p222gc.BottomNavigationTab
    /* renamed from: a */
    public Fragment mo94a() {
        return new MTActorsFragment();
    }
}
