package com.qq.ssw.v2.nidongde.p009hg.main;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGChannelModel;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p127dc.C1537k;
import tencent.p191fc.AbstractActivityC1949d;
import tencent.p222gc.BottomNavigationTab;
import tencent.p256hf.HGApi;
import tencent.p380lf.C3102n;
import tencent.p442nf.C3467m;
import tencent.p486os.C4211b;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* compiled from: HGMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hg.main.HGMainActivity */
/* loaded from: classes.dex */
public final class HGMainActivity extends AbstractActivityC1949d {

    /* renamed from: r */
    public ArrayList<HGChannelModel> f2760r;

    /* compiled from: HGMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.hg.main.HGMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0483a extends BottomNavigationTab {
        public C0483a() {
            super(R.string.hg_nav_tab_index_title, R.drawable.hg_tab_shou_ye_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            ArrayList<HGChannelModel> arrayList = HGMainActivity.this.f2760r;
            if (arrayList != null) {
                C5964j.m2153e(arrayList, "params");
                C3102n nVar = new C3102n();
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("key_activity_param_1", arrayList);
                nVar.m936R0(bundle);
                return nVar;
            }
            C5964j.m2147k("hgChannels");
            throw null;
        }
    }

    /* compiled from: HGMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.hg.main.HGMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0484b extends BottomNavigationTab {
        public C0484b() {
            super(R.string.hg_nav_tab_pin_dao_title, R.drawable.hg_tab_pin_dao_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            ArrayList<HGChannelModel> arrayList = HGMainActivity.this.f2760r;
            if (arrayList != null) {
                C5964j.m2153e(arrayList, "params");
                C3467m mVar = new C3467m();
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("key_activity_param_1", arrayList);
                mVar.m936R0(bundle);
                return mVar;
            }
            C5964j.m2147k("hgChannels");
            throw null;
        }
    }

    public HGMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.hg_bg));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.hg_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.color.hg_bg, null));
        return C4211b.m5270a(new C0483a(), new C0484b());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.hg_bg));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
        HGApi.C2273a aVar = HGApi.f10264a;
        String str = C1537k.f7617b;
        C5964j.m2154d(str, "BASE_URL");
        aVar.m8272a(str);
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: D */
    public void mo8587D() {
        ArrayList<HGChannelModel> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        C5964j.m2155c(parcelableArrayListExtra);
        this.f2760r = parcelableArrayListExtra;
    }
}
