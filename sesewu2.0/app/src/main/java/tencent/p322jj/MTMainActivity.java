package tencent.p322jj;

import android.os.Bundle;
import com.qq.ssw6.R;
import tencent.p222gc.BottomNavigationTab;
import tencent.p384lj.C3137o;
import tencent.p768y0.Fragment;

/* renamed from: tencent.jj.a */
/* loaded from: classes.dex */
public final class MTMainActivity extends BottomNavigationTab {

    /* renamed from: c */
    public final /* synthetic */ int f11938c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MTMainActivity(int i) {
        super(R.string.lt_nav_tab_index_title, R.drawable.lt_tab_gc_selector);
        this.f11938c = i;
    }

    @Override // tencent.p222gc.BottomNavigationTab
    /* renamed from: a */
    public Fragment mo94a() {
        int i = this.f11938c;
        C3137o oVar = new C3137o();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        oVar.m936R0(bundle);
        return oVar;
    }
}
