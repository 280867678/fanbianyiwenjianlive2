package com.qq.ssw.v2.nidongde.aiqu.main;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.nidongde.aiqu.search.AiQuSearchActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p127dc.C1516b;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p222gc.BottomNavigationTab;
import tencent.p347kd.AiQuApi;
import tencent.p378ld.C3090p;
import tencent.p440nd.AiQuHotFragment;
import tencent.p471od.AiQuIndexFragment;
import tencent.p486os.C4211b;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* compiled from: AiQuMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.main.AiQuMainActivity */
/* loaded from: classes.dex */
public final class AiQuMainActivity extends AbstractActivityC1950f {

    /* renamed from: s */
    public static final /* synthetic */ int f2702s = 0;

    /* compiled from: AiQuMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.aiqu.main.AiQuMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0469a extends BottomNavigationTab {
        public C0469a() {
            super(R.string.aiqu_nav_tab_index_title, R.drawable.aq_tab_index_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new AiQuIndexFragment();
        }
    }

    /* compiled from: AiQuMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.aiqu.main.AiQuMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0470b extends BottomNavigationTab {
        public C0470b() {
            super(R.string.aiqu_nav_tab_hot_title, R.drawable.aq_tab_hot_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new AiQuHotFragment();
        }
    }

    /* compiled from: AiQuMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.aiqu.main.AiQuMainActivity$c */
    /* loaded from: classes.dex */
    public static final class C0471c extends BottomNavigationTab {
        public C0471c() {
            super(R.string.aiqu_nav_tab_collection_title, R.drawable.ai_qu_tab_category_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new C3090p();
        }
    }

    public AiQuMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.aq_bn_color));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.aq_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.drawable.aq_bottom_navigation_item_bg, null));
        return C4211b.m5270a(new C0469a(), new C0470b(), new C0471c());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.aq_toolbar));
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
        AiQuApi.C2892a aVar = AiQuApi.f12791a;
        String str = C1516b.f7526b;
        C5964j.m2154d(str, "BASE_URL");
        aVar.m7366a(str);
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: F */
    public void mo8585F(View view, TextView textView, ImageView imageView) {
        C5964j.m2153e(view, "toolBarContainer");
        C5964j.m2153e(textView, "titleView");
        C5964j.m2153e(imageView, "navBackView");
        view.setBackgroundColor(getResources().getColor(R.color.aq_toolbar));
        textView.setTextColor(getResources().getColor(R.color.aq_navigator_text_color));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.aq_navigator_text_color)));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.nav_search);
        imageView2.setImageTintList(ColorStateList.valueOf(imageView2.getResources().getColor(R.color.aq_navigator_text_color)));
        imageView2.setVisibility(0);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: tencent.pd.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AiQuMainActivity aiQuMainActivity = AiQuMainActivity.this;
                int i = AiQuMainActivity.f2702s;
                C5964j.m2153e(aiQuMainActivity, "this$0");
                C5964j.m2153e(aiQuMainActivity, "activity");
                aiQuMainActivity.startActivity(new Intent(aiQuMainActivity, AiQuSearchActivity.class));
            }
        });
    }
}
