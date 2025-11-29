package com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.main;

import android.os.Bundle;
import android.util.TypedValue;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p075bo.XiaoHuangShuDSPVideoFragment;
import tencent.p191fc.AbstractActivityC1949d;
import tencent.p222gc.BottomNavigationTab;
import tencent.p299ir.UltimateBarX;
import tencent.p330jr.BarConfig;
import tencent.p333k.AppCompatResources;
import tencent.p455ns.Unit;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;
import tencent.p768y0.Fragment;
import tencent.p822zn.XiaoHuangShuCategoriesFragment;

/* compiled from: XiaoHuangShuDSPMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.main.XiaoHuangShuDSPMainActivity */
/* loaded from: classes.dex */
public final class XiaoHuangShuDSPMainActivity extends AbstractActivityC1949d {

    /* renamed from: r */
    public int f3042r = EnumC4689a.XiaoHuangShu.type;

    /* compiled from: XiaoHuangShuDSPMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.main.XiaoHuangShuDSPMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0524a extends BottomNavigationTab {
        public C0524a() {
            super(R.string.fg_home_title, R.drawable.fg_home_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return XiaoHuangShuDSPVideoFragment.f6157v0.m9647a(-1, "", -1, -1);
        }
    }

    /* compiled from: XiaoHuangShuDSPMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.main.XiaoHuangShuDSPMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0525b extends BottomNavigationTab {
        public C0525b() {
            super(R.string.nav_common_title_zui_xin, R.drawable.fg_styles_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            int i = XiaoHuangShuDSPMainActivity.this.f3042r;
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            XiaoHuangShuCategoriesFragment eVar = new XiaoHuangShuCategoriesFragment();
            eVar.m936R0(bundle);
            return eVar;
        }
    }

    /* compiled from: XiaoHuangShuDSPMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.main.XiaoHuangShuDSPMainActivity$c */
    /* loaded from: classes.dex */
    public static final class C0526c extends Lambda implements AbstractC5675l<BarConfig, Unit> {

        /* renamed from: a */
        public static final C0526c f3043a = new C0526c();

        public C0526c() {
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

    public XiaoHuangShuDSPMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.fg_action_bar_bg));
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        bottomNavigationView.setItemTextColor(getColorStateList(R.color.fg_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.color.fg_action_bar_bg, null));
        return C4211b.m5270a(new C0524a(), new C0525b());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        UltimateBarX.m8092c(this, C0526c.f3043a);
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: D */
    public void mo8587D() {
        this.f3042r = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.XiaoHuangShu.type);
    }
}
