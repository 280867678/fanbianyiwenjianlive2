package com.qq.ssw.v2.nidongde.bangbangtang.main;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangTabConfig;
import com.qq.ssw.v2.nidongde.p016sg.search.SGSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p222gc.BottomNavigationTab;
import tencent.p255he.BangBangTangVideoFragment;
import tencent.p255he.C2272j;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* compiled from: BangBangTangMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.main.BangBangTangMainActivity */
/* loaded from: classes.dex */
public final class BangBangTangMainActivity extends AbstractActivityC1950f {

    /* renamed from: u */
    public static final /* synthetic */ int f2718u = 0;

    /* renamed from: s */
    public List<BangBangTangTabConfig> f2719s = new ArrayList();

    /* renamed from: t */
    public BangBangTangTabConfig f2720t;

    /* compiled from: BangBangTangMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.main.BangBangTangMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0478a extends BottomNavigationTab {
        public C0478a() {
            super(R.string.xj_nav_tab_index_title, R.drawable.smt_tab_shou_ye_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            List<BangBangTangTabConfig> list = BangBangTangMainActivity.this.f2719s;
            C5964j.m2153e(list, "navInfoData");
            C2272j jVar = new C2272j();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", new ArrayList<>(list));
            jVar.m936R0(bundle);
            return jVar;
        }
    }

    /* compiled from: BangBangTangMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.main.BangBangTangMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0479b extends BottomNavigationTab {
        public C0479b() {
            super(R.string.nav_tab_zhao_pian, R.drawable.smt_tab_zhao_pian_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            BangBangTangTabConfig bangBangTangTabConfig = BangBangTangMainActivity.this.f2720t;
            C5964j.m2155c(bangBangTangTabConfig);
            C5964j.m2153e(bangBangTangTabConfig, "navInfo");
            BangBangTangVideoFragment gVar = new BangBangTangVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_activity_param_1", bangBangTangTabConfig);
            gVar.m936R0(bundle);
            return gVar;
        }
    }

    public BangBangTangMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.white));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.smt_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.color.white, null));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0478a());
        if (this.f2720t != null) {
            arrayList.add(new C0479b());
        }
        return arrayList;
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.smt_selected_color));
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: D */
    public void mo8587D() {
        Object obj;
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        C5964j.m2155c(parcelableArrayListExtra);
        Iterator it = parcelableArrayListExtra.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (C5964j.m2157a(((BangBangTangTabConfig) obj).getName(), "全部")) {
                break;
            }
        }
        BangBangTangTabConfig bangBangTangTabConfig = (BangBangTangTabConfig) obj;
        this.f2720t = bangBangTangTabConfig;
        if (bangBangTangTabConfig != null) {
            parcelableArrayListExtra.remove(bangBangTangTabConfig);
            this.f2719s.addAll(parcelableArrayListExtra);
        }
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: E */
    public void mo8586E() {
        this.f9195r = "棒棒糖视频";
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: F */
    public void mo8585F(View view, TextView textView, ImageView imageView) {
        C5964j.m2153e(view, "toolBarContainer");
        C5964j.m2153e(textView, "titleView");
        C5964j.m2153e(imageView, "navBackView");
        view.setBackgroundColor(getResources().getColor(R.color.smt_selected_color));
        textView.setTextColor(getResources().getColor(R.color.white));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.nav_search);
        imageView2.setImageTintList(ColorStateList.valueOf(imageView2.getResources().getColor(R.color.white)));
        imageView2.setVisibility(0);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: tencent.fe.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BangBangTangMainActivity bangBangTangMainActivity = BangBangTangMainActivity.this;
                int i = BangBangTangMainActivity.f2718u;
                C5964j.m2153e(bangBangTangMainActivity, "this$0");
                C5964j.m2153e(bangBangTangMainActivity, "activity");
                Intent intent = new Intent(bangBangTangMainActivity, SGSearchActivity.class);
                intent.putExtra("key_activity_param_1", -1);
                bangBangTangMainActivity.startActivity(intent);
            }
        });
    }
}
