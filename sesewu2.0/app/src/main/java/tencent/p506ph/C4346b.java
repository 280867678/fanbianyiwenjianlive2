package tencent.p506ph;

import com.qq.ssw.v2.nidongde.lutube.LTMainActivity;
import com.qq.ssw6.R;
import tencent.p222gc.BottomNavigationTab;
import tencent.p754xh.C6784l;
import tencent.p768y0.Fragment;

/* compiled from: LTMainActivity.kt */
/* renamed from: tencent.ph.b */
/* loaded from: classes.dex */
public final class C4346b extends BottomNavigationTab {

    /* renamed from: c */
    public final /* synthetic */ int f17254c;
    public final /* synthetic */ LTMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4346b(int i, LTMainActivity lTMainActivity, int i2) {
        super(R.string.lt_nav_tab_index_title, i2);
        this.f17254c = i;
        this.this$0 = lTMainActivity;
    }

    @Override // tencent.p222gc.BottomNavigationTab
    /* renamed from: a */
    public Fragment mo94a() {
        return C6784l.m1234f1(this.f17254c, this.this$0.f2838s);
    }
}
