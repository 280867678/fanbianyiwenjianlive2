package com.qq.ssw.v2.nidongde.maomi.main;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p127dc.C1559v;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p222gc.BottomNavigationTab;
import tencent.p486os.C4211b;
import tencent.p538qi.MMApi;
import tencent.p569ri.MMCollectionDashboardFragment;
import tencent.p693vi.MMIndexFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* compiled from: MMMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.main.MMMainActivity */
/* loaded from: classes.dex */
public final class MMMainActivity extends AbstractActivityC1950f {

    /* compiled from: MMMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.maomi.main.MMMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0499a extends BottomNavigationTab {
        public C0499a() {
            super(R.string.mm_nav_tab_index_title, R.drawable.mm_tab_videos_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new MMIndexFragment();
        }
    }

    /* compiled from: MMMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.maomi.main.MMMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0500b extends BottomNavigationTab {
        public C0500b() {
            super(R.string.mm_nav_tab_collection_title, R.drawable.mm_tab_collections_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new MMCollectionDashboardFragment();
        }
    }

    public MMMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        return C4211b.m5270a(new C0499a(), new C0500b());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        getWindow().setStatusBarColor(getColor(R.color.white));
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
        MMApi.C4647a aVar = MMApi.f18193a;
        String str = C1559v.f7747d;
        C5964j.m2154d(str, "fetchMaoMiBaseUrl()");
        aVar.m4506a(str);
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: F */
    public void mo8585F(View view, TextView textView, ImageView imageView) {
        C5964j.m2153e(view, "toolBarContainer");
        C5964j.m2153e(textView, "titleView");
        C5964j.m2153e(imageView, "navBackView");
        view.setBackgroundColor(getResources().getColor(R.color.white));
        textView.setTextColor(getResources().getColor(R.color.black));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.black)));
    }
}
