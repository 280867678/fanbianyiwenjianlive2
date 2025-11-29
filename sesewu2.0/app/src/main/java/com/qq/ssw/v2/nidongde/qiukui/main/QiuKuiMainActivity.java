package com.qq.ssw.v2.nidongde.qiukui.main;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.nidongde.qiukui.search.QiuKuiSearchActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import tencent.p071bk.QiuKuiApi;
import tencent.p103ck.C1398n;
import tencent.p127dc.C1527f;
import tencent.p135dk.QiuKuiHotFragment;
import tencent.p167ek.QiuKuiIndexFragment;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p199fk.QiuKuiChangeToCategoryEvent;
import tencent.p222gc.BottomNavigationTab;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;
import tencent.p735wt.C6308c;
import tencent.p735wt.Subscribe;
import tencent.p768y0.Fragment;

/* compiled from: QiuKuiMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiukui.main.QiuKuiMainActivity */
/* loaded from: classes.dex */
public final class QiuKuiMainActivity extends AbstractActivityC1950f {

    /* renamed from: t */
    public static final /* synthetic */ int f2914t = 0;

    /* renamed from: s */
    public EnumC4689a f2915s = EnumC4689a.CM;

    /* compiled from: QiuKuiMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.qiukui.main.QiuKuiMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0505a extends BottomNavigationTab {
        public C0505a() {
            super(R.string.aiqu_nav_tab_index_title, R.drawable.qk_tab_index_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            EnumC4689a aVar = QiuKuiMainActivity.this.f2915s;
            C5964j.m2153e(aVar, "currentPlatform");
            QiuKuiIndexFragment hVar = new QiuKuiIndexFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", aVar.type);
            hVar.m936R0(bundle);
            return hVar;
        }
    }

    /* compiled from: QiuKuiMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.qiukui.main.QiuKuiMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0506b extends BottomNavigationTab {
        public C0506b() {
            super(R.string.aiqu_nav_tab_hot_title, R.drawable.qk_tab_tuijian_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            EnumC4689a aVar = QiuKuiMainActivity.this.f2915s;
            C5964j.m2153e(aVar, "currentPlatform");
            QiuKuiHotFragment gVar = new QiuKuiHotFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", aVar.type);
            gVar.m936R0(bundle);
            return gVar;
        }
    }

    /* compiled from: QiuKuiMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.qiukui.main.QiuKuiMainActivity$c */
    /* loaded from: classes.dex */
    public static final class C0507c extends BottomNavigationTab {
        public C0507c() {
            super(R.string.aiqu_nav_tab_collection_title, R.drawable.qk_tab_fenlei_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            EnumC4689a aVar = QiuKuiMainActivity.this.f2915s;
            C5964j.m2153e(aVar, "currentPlatform");
            C1398n nVar = new C1398n();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", aVar.type);
            nVar.m936R0(bundle);
            return nVar;
        }
    }

    public QiuKuiMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.qk_bottom_navigation_color));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.qk_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.drawable.qk_bottom_navigation_item_bg, null));
        return C4211b.m5270a(new C0505a(), new C0506b(), new C0507c());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.qk_toolbar));
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
        QiuKuiApi.C1104a aVar = QiuKuiApi.f6088a;
        String str = C1527f.f7568a;
        C5964j.m2154d(str, "API_URL");
        aVar.m9657a(str);
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: D */
    public void mo8587D() {
        EnumC4689a b = EnumC4689a.m4489b(getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.CM.type));
        C5964j.m2154d(b, "of(intent.getIntExtra(KE…TFORM, Platform.CM.type))");
        this.f2915s = b;
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: E */
    public void mo8586E() {
        this.f9195r = "草莓视频";
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: F */
    public void mo8585F(View view, TextView textView, ImageView imageView) {
        C5964j.m2153e(view, "toolBarContainer");
        C5964j.m2153e(textView, "titleView");
        C5964j.m2153e(imageView, "navBackView");
        view.setBackgroundColor(getResources().getColor(R.color.qk_toolbar));
        textView.setTextColor(getResources().getColor(R.color.white));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.nav_search);
        imageView2.setImageTintList(ColorStateList.valueOf(imageView2.getResources().getColor(R.color.white)));
        imageView2.setVisibility(0);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: tencent.fk.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QiuKuiMainActivity qiuKuiMainActivity = QiuKuiMainActivity.this;
                int i = QiuKuiMainActivity.f2914t;
                C5964j.m2153e(qiuKuiMainActivity, "this$0");
                int i2 = qiuKuiMainActivity.f2915s.type;
                C5964j.m2153e(qiuKuiMainActivity, "activity");
                Intent intent = new Intent(qiuKuiMainActivity, QiuKuiSearchActivity.class);
                intent.putExtra("key_activity_param_platform", i2);
                qiuKuiMainActivity.startActivity(intent);
            }
        });
    }

    @Override // tencent.p191fc.AbstractActivityC1950f, tencent.p191fc.AbstractActivityC1949d, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C6308c.m1725b().m1717j(this);
    }

    @Override // tencent.p302j.ActivityC2501f, tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onDestroy() {
        C6308c.m1725b().m1715l(this);
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveChangeToCategoryEvent(QiuKuiChangeToCategoryEvent bVar) {
        C5964j.m2153e(bVar, "event");
        this.f9194q.setSelectedItemId(R.drawable.qk_tab_fenlei_selector);
    }
}
