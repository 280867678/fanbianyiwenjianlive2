package com.qq.ssw.v2.nidongde.xiongmao.dsp.main;

import android.util.TypedValue;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p191fc.AbstractActivityC1949d;
import tencent.p222gc.BottomNavigationTab;
import tencent.p299ir.UltimateBarX;
import tencent.p330jr.BarConfig;
import tencent.p333k.AppCompatResources;
import tencent.p455ns.Unit;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p544qo.XiongMaoDSPVideoFragment;
import tencent.p606so.XiongMaoVideoListFragment;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;
import tencent.p768y0.Fragment;

/* compiled from: XiongMaoDSPMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.dsp.main.XiongMaoDSPMainActivity */
/* loaded from: classes.dex */
public final class XiongMaoDSPMainActivity extends AbstractActivityC1949d {

    /* compiled from: XiongMaoDSPMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiongmao.dsp.main.XiongMaoDSPMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0530a extends BottomNavigationTab {
        public C0530a() {
            super(R.string.fg_home_title, R.drawable.fg_home_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return XiongMaoDSPVideoFragment.f18394t0.m4481a(-1, "", -1, -1);
        }
    }

    /* compiled from: XiongMaoDSPMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiongmao.dsp.main.XiongMaoDSPMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0531b extends BottomNavigationTab {
        public C0531b() {
            super(R.string.nav_common_title_zui_xin, R.drawable.fg_styles_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return XiongMaoVideoListFragment.m3450q1(2, "", "最新");
        }
    }

    /* compiled from: XiongMaoDSPMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiongmao.dsp.main.XiongMaoDSPMainActivity$c */
    /* loaded from: classes.dex */
    public static final class C0532c extends Lambda implements AbstractC5675l<BarConfig, Unit> {

        /* renamed from: a */
        public static final C0532c f3064a = new C0532c();

        public C0532c() {
            super(1);
        }

        @Override // tencent.p672us.AbstractC5675l
        /* renamed from: a */
        public Unit mo49a(BarConfig bVar) {
            BarConfig bVar2 = bVar;
            C5964j.m2153e(bVar2, "$this$statusBarOnly");
            bVar2.m7691a();
            return Unit.f15028a;
        }
    }

    public XiongMaoDSPMainActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.XiongMaoDSP;
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.fg_action_bar_bg));
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        bottomNavigationView.setItemTextColor(getColorStateList(R.color.fg_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.color.fg_action_bar_bg, null));
        return C4211b.m5270a(new C0530a(), new C0531b());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        UltimateBarX.m8092c(this, C0532c.f3064a);
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: D */
    public void mo8587D() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.AVF.type);
    }
}
