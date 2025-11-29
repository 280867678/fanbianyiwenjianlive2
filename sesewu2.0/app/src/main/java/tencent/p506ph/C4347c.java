package tencent.p506ph;

import com.qq.ssw6.R;
import tencent.p222gc.BottomNavigationTab;
import tencent.p599sh.LTAVCategoryMainFragment;
import tencent.p768y0.Fragment;

/* compiled from: LTMainActivity.kt */
/* renamed from: tencent.ph.c */
/* loaded from: classes.dex */
public final class C4347c extends BottomNavigationTab {

    /* renamed from: c */
    public final /* synthetic */ int f17255c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4347c(int i, int i2) {
        super(R.string.lt_nav_tab_category_title, i2);
        this.f17255c = i;
    }

    @Override // tencent.p222gc.BottomNavigationTab
    /* renamed from: a */
    public Fragment mo94a() {
        return LTAVCategoryMainFragment.f20311l0.m3507a(this.f17255c, null);
    }
}
