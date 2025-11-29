package com.qq.ssw.v2.nidongde.lutube;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p191fc.AbstractActivityC1949d;
import tencent.p222gc.BottomNavigationTab;
import tencent.p333k.AppCompatResources;
import tencent.p444nh.LSJUtil;
import tencent.p486os.C4211b;
import tencent.p506ph.C4346b;
import tencent.p506ph.C4347c;
import tencent.p506ph.C4348d;
import tencent.p506ph.C4349e;
import tencent.p542qm.EnumC4689a;
import tencent.p627te.Channel;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;

/* compiled from: LTMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.LTMainActivity */
/* loaded from: classes.dex */
public final class LTMainActivity extends AbstractActivityC1949d {

    /* renamed from: r */
    public int f2837r;

    /* renamed from: s */
    public final List<Channel> f2838s = new ArrayList();

    public LTMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        Resources resources = getResources();
        boolean w = LSJUtil.m6737w();
        int i = R.color.nana_action_bar_bg;
        bottomNavigationView.setBackgroundColor(resources.getColor((w || LSJUtil.m6735y()) ? R.color.mm_default_bg_color : R.color.nana_action_bar_bg));
        int i2 = (LSJUtil.m6737w() || LSJUtil.m6735y()) ? R.color.xj_bottom_tab_text_color_selector : R.color.nana_bottom_tab_text_color_selector;
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        bottomNavigationView.setItemTextColor(getColorStateList(i2));
        Resources resources2 = getResources();
        if (LSJUtil.m6737w() || LSJUtil.m6735y()) {
            i = R.color.mm_default_bg_color;
        }
        bottomNavigationView.setItemBackground(resources2.getDrawable(i, null));
        if (this.f2837r == EnumC4689a.FuLaoYouMa_AV.type) {
            bottomNavigationView.setVisibility(8);
        }
        int i3 = this.f2837r;
        LutubeHandler bVar = LutubeHandler.f23749a;
        int ordinal = LutubeHandler.f23750b.ordinal();
        int i4 = R.drawable.lt_tab_category_selector;
        if (ordinal == 18 || ordinal == 26) {
            BottomNavigationTab[] aVarArr = new BottomNavigationTab[2];
            aVarArr[0] = new C4346b(i3, this, LSJUtil.m6735y() ? R.drawable.lt_tab_av_selector : R.drawable.nana_tab_av_selector);
            if (!LSJUtil.m6735y()) {
                i4 = R.drawable.nana_tab_category_selector;
            }
            aVarArr[1] = new C4347c(i3, i4);
            return C4211b.m5270a(aVarArr);
        } else if (ordinal == 70) {
            return C4211b.m5270a(new tencent.p506ph.LTMainActivity(i3, this));
        } else {
            BottomNavigationTab[] aVarArr2 = new BottomNavigationTab[2];
            aVarArr2[0] = new C4348d(i3, this, (LSJUtil.m6737w() || LSJUtil.m6735y()) ? R.drawable.lt_tab_gc_selector : R.drawable.nana_tab_gc_selector);
            if (!LSJUtil.m6737w() && !LSJUtil.m6735y()) {
                i4 = R.drawable.nana_tab_category_selector;
            }
            aVarArr2[1] = new C4349e(i3, i4);
            return C4211b.m5270a(aVarArr2);
        }
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor((LSJUtil.m6737w() || LSJUtil.m6735y()) ? R.color.white : R.color.nana_action_bar_bg));
        if (LSJUtil.m6737w() || LSJUtil.m6735y()) {
            getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        }
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: D */
    public void mo8587D() {
        this.f2837r = getIntent().getIntExtra("key_activity_param_platform", 0);
        ArrayList<Channel> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        if (parcelableArrayListExtra != null) {
            for (Channel aVar : parcelableArrayListExtra) {
                List<Channel> list = this.f2838s;
                C5964j.m2154d(aVar, "it");
                list.add(aVar);
            }
        }
    }
}
