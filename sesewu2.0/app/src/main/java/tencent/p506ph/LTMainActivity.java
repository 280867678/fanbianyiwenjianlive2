package tencent.p506ph;

import com.qq.ssw6.R;
import tencent.p222gc.BottomNavigationTab;
import tencent.p754xh.C6784l;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ph.a */
/* loaded from: classes.dex */
public final class LTMainActivity extends BottomNavigationTab {

    /* renamed from: c */
    public final /* synthetic */ int f17253c;
    public final /* synthetic */ com.qq.ssw.v2.nidongde.lutube.LTMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTMainActivity(int i, com.qq.ssw.v2.nidongde.lutube.LTMainActivity lTMainActivity) {
        super(R.string.lt_nav_tab_index_title, R.drawable.lt_tab_av_selector);
        this.f17253c = i;
        this.this$0 = lTMainActivity;
    }

    @Override // tencent.p222gc.BottomNavigationTab
    /* renamed from: a */
    public Fragment mo94a() {
        return C6784l.m1234f1(this.f17253c, this.this$0.f2838s);
    }
}
