package com.qq.ssw.v2.nidongde.papa51.dsp.main;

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
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;
import tencent.p756xj.PaPa51DSPVideoFragment;
import tencent.p768y0.Fragment;

/* compiled from: PaPa51DSPMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.dsp.main.PaPa51DSPMainActivity */
/* loaded from: classes.dex */
public final class PaPa51DSPMainActivity extends AbstractActivityC1949d {

    /* compiled from: PaPa51DSPMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.papa51.dsp.main.PaPa51DSPMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0501a extends BottomNavigationTab {
        public C0501a() {
            super(R.string.papa_tuijian, R.drawable.papa_tuijian_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return PaPa51DSPVideoFragment.C6794a.m1228a(PaPa51DSPVideoFragment.f25484s0, 0, null, 0, 0, 14);
        }
    }

    /* compiled from: PaPa51DSPMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.papa51.dsp.main.PaPa51DSPMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0502b extends BottomNavigationTab {
        public C0502b() {
            super(R.string.papa_zuixin, R.drawable.papa_zuixin_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return PaPa51DSPVideoFragment.C6794a.m1228a(PaPa51DSPVideoFragment.f25484s0, 2, null, 0, 0, 14);
        }
    }

    /* compiled from: PaPa51DSPMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.papa51.dsp.main.PaPa51DSPMainActivity$c */
    /* loaded from: classes.dex */
    public static final class C0503c extends BottomNavigationTab {
        public C0503c() {
            super(R.string.papa_jingxuan, R.drawable.papa_jingxuan_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return PaPa51DSPVideoFragment.C6794a.m1228a(PaPa51DSPVideoFragment.f25484s0, 3, null, 0, 0, 14);
        }
    }

    /* compiled from: PaPa51DSPMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.papa51.dsp.main.PaPa51DSPMainActivity$d */
    /* loaded from: classes.dex */
    public static final class C0504d extends Lambda implements AbstractC5675l<BarConfig, Unit> {

        /* renamed from: a */
        public static final C0504d f2908a = new C0504d();

        public C0504d() {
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

    public PaPa51DSPMainActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.PaPa51_DSP;
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.fg_action_bar_bg));
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        bottomNavigationView.setItemTextColor(getColorStateList(R.color.fg_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.color.fg_action_bar_bg, null));
        return C4211b.m5270a(new C0501a(), new C0502b(), new C0503c());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        UltimateBarX.m8092c(this, C0504d.f2908a);
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: D */
    public void mo8587D() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.PaPa51_DSP.type);
    }
}
