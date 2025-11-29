package com.limit.cache.p342ui.page.main;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.AbstractC0557j;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5322p;
import com.limit.cache.adapter.StarFilterAdapter;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Nation;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5405y;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5523b0;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p342ui.fragment.StarListFragment;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.C7141n;
import p421f.C7145r;
import p421f.p425s.C7165h;
import p421f.p425s.C7170l;
import p421f.p425s.C7171m;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.main.StarsActivity */
/* loaded from: classes.dex */
public final class StarsActivity extends BaseActivity {

    /* renamed from: u */
    private StarFilterAdapter f23919u;

    /* renamed from: v */
    private StarFilterAdapter f23920v;

    /* renamed from: w */
    private StarFilterAdapter f23921w;

    /* renamed from: x */
    private final ArrayList<Category> f23922x = new ArrayList<>();

    /* renamed from: y */
    private final ArrayList<Nation> f23923y = new ArrayList<>();

    /* renamed from: z */
    private int f23924z = 1;

    /* renamed from: A */
    private int f23915A = 1;

    /* renamed from: B */
    private String f23916B = "0";

    /* renamed from: C */
    private String f23917C = "0";

    /* renamed from: D */
    private String f23918D = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.StarsActivity$a */
    /* loaded from: classes.dex */
    public static final class C5825a extends AbstractC7263m implements AbstractC7236l<C5523b0, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.main.StarsActivity$a$a */
        /* loaded from: classes.dex */
        public static final class C5826a extends AbstractC7263m implements AbstractC7236l<Integer, C7145r> {

            /* renamed from: b */
            final /* synthetic */ StarsActivity f23926b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5826a(StarsActivity starsActivity) {
                super(1);
                this.f23926b = starsActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Integer num) {
                m6017d(num.intValue());
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m6017d(int i) {
                if (i != 0 || !ApplicationC5344b.f22811h.m14597l()) {
                    this.f23926b.f23924z = i;
                    return;
                }
                C5377i.m7491w(this.f23926b);
                ((ViewPager) this.f23926b.findViewById(R$id.viewPager)).setCurrentItem(this.f23926b.f23924z);
            }
        }

        C5825a() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5523b0 c5523b0) {
            m6018d(c5523b0);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m6018d(C5523b0 c5523b0) {
            C7261l.m1863e(c5523b0, "$this$addOnPageChangeListener");
            c5523b0.m7001b(new C5826a(StarsActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarsActivity$b */
    /* loaded from: classes.dex */
    public static final class C5827b extends DrawerLayout.AbstractC0519g {
        C5827b() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0519g, androidx.drawerlayout.widget.DrawerLayout.AbstractC0515d
        /* renamed from: b */
        public void mo6016b(View view) {
            C7261l.m1863e(view, "drawerView");
            super.mo6016b(view);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarsActivity$c */
    /* loaded from: classes.dex */
    public static final class C5828c extends AbstractC5471c<ListEntity<Nation>> {
        C5828c() {
            super(StarsActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Nation> listEntity) {
            int m1971p;
            C7261l.m1863e(listEntity, C6475am.f26140aH);
            if (listEntity.getList() != null) {
                StarsActivity.this.f23923y.clear();
                StarsActivity.this.f23923y.addAll(listEntity.getList());
                StarFilterAdapter starFilterAdapter = StarsActivity.this.f23919u;
                if (starFilterAdapter == null) {
                    return;
                }
                ArrayList<Nation> arrayList = StarsActivity.this.f23923y;
                m1971p = C7171m.m1971p(arrayList, 10);
                ArrayList arrayList2 = new ArrayList(m1971p);
                for (Nation nation : arrayList) {
                    arrayList2.add(nation.getTitle());
                }
                starFilterAdapter.setNewData(arrayList2);
            }
        }
    }

    /* renamed from: L0 */
    private final void m6033L0() {
        List m1978i;
        List m1978i2;
        List m1978i3;
        List m2018p;
        int i = R$id.viewPager;
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(4);
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        StarListFragment.C5591a c5591a = StarListFragment.f23349f;
        m1978i = C7170l.m1978i(c5591a.m6724a(1), c5591a.m6724a(2), c5591a.m6724a(3), c5591a.m6724a(4));
        m1978i2 = C7170l.m1978i("我关注的", "最新收录", "片量最多", "最高人气");
        ((ViewPager) findViewById(i)).setAdapter(new C5322p(m24335c0, m1978i, m1978i2));
        int i2 = R$id.tabLayout;
        ((SlidingTabLayout) findViewById(i2)).setViewPager((ViewPager) findViewById(i));
        ((SlidingTabLayout) findViewById(i2)).setCurrentTab(this.f23915A);
        ViewPager viewPager = (ViewPager) findViewById(i);
        C7261l.m1864d(viewPager, "viewPager");
        C5534k.m6990a(viewPager, new C5825a());
        int i3 = R$id.drawer;
        ((DrawerLayout) findViewById(i3)).m24392a(new C5827b());
        int i4 = R$id.rvNation;
        ((RecyclerView) findViewById(i4)).setLayoutManager(new GridLayoutManager(this, 3));
        final StarFilterAdapter starFilterAdapter = new StarFilterAdapter();
        starFilterAdapter.bindToRecyclerView((RecyclerView) findViewById(i4));
        starFilterAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.r0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i5) {
                StarsActivity.m6032M0(StarFilterAdapter.this, baseQuickAdapter, view, i5);
            }
        });
        C7145r c7145r = C7145r.f29143a;
        this.f23919u = starFilterAdapter;
        int i5 = R$id.rvGender;
        ((RecyclerView) findViewById(i5)).setLayoutManager(new GridLayoutManager(this, 3));
        final StarFilterAdapter starFilterAdapter2 = new StarFilterAdapter();
        starFilterAdapter2.bindToRecyclerView((RecyclerView) findViewById(i5));
        m1978i3 = C7170l.m1978i("全部", "男性", "女性", "中性");
        starFilterAdapter2.setNewData(m1978i3);
        starFilterAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.s0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i6) {
                StarsActivity.m6031N0(StarFilterAdapter.this, this, baseQuickAdapter, view, i6);
            }
        });
        this.f23920v = starFilterAdapter2;
        int i6 = R$id.rvCup;
        ((RecyclerView) findViewById(i6)).setLayoutManager(new GridLayoutManager(this, 3));
        final StarFilterAdapter starFilterAdapter3 = new StarFilterAdapter();
        starFilterAdapter3.bindToRecyclerView((RecyclerView) findViewById(i6));
        starFilterAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.p0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                StarsActivity.m6030O0(StarFilterAdapter.this, baseQuickAdapter, view, i7);
            }
        });
        String[] stringArray = getResources().getStringArray(R.array.cup_list);
        C7261l.m1864d(stringArray, "resources.getStringArray(R.array.cup_list)");
        m2018p = C7165h.m2018p(stringArray);
        starFilterAdapter3.setNewData(m2018p);
        this.f23921w = starFilterAdapter3;
        ((Button) findViewById(R$id.btnReset)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarsActivity.m6029P0(StarsActivity.this, view);
            }
        });
        ((Button) findViewById(R$id.btnConfirm)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarsActivity.m6028Q0(StarsActivity.this, view);
            }
        });
        ((DrawerLayout) findViewById(i3)).m24387f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m6032M0(StarFilterAdapter starFilterAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(starFilterAdapter, "$this_apply");
        starFilterAdapter.m7730c(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final void m6031N0(StarFilterAdapter starFilterAdapter, StarsActivity starsActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        StarFilterAdapter starFilterAdapter2;
        C7261l.m1863e(starFilterAdapter, "$this_apply");
        C7261l.m1863e(starsActivity, "this$0");
        starFilterAdapter.m7730c(i);
        int i2 = 8;
        ((TextView) starsActivity.findViewById(R$id.tvTitleCup)).setVisibility(starFilterAdapter.m7731b() == 1 ? 8 : 0);
        RecyclerView recyclerView = (RecyclerView) starsActivity.findViewById(R$id.rvCup);
        if (starFilterAdapter.m7731b() != 1) {
            i2 = 0;
        }
        recyclerView.setVisibility(i2);
        if (starFilterAdapter.m7731b() != 1 || (starFilterAdapter2 = starsActivity.f23921w) == null) {
            return;
        }
        starFilterAdapter2.m7730c(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public static final void m6030O0(StarFilterAdapter starFilterAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(starFilterAdapter, "$this_apply");
        starFilterAdapter.m7730c(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public static final void m6029P0(StarsActivity starsActivity, View view) {
        C7261l.m1863e(starsActivity, "this$0");
        starsActivity.m6019Z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* renamed from: Q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6028Q0(StarsActivity starsActivity, View view) {
        String str;
        StarFilterAdapter starFilterAdapter;
        String str2;
        List<String> data;
        StarFilterAdapter starFilterAdapter2;
        C7261l.m1863e(starsActivity, "this$0");
        if (NetworkUtils.isConnected(ApplicationC5344b.f22811h)) {
            StarFilterAdapter starFilterAdapter3 = starsActivity.f23920v;
            int i = 0;
            int m7731b = starFilterAdapter3 == null ? 0 : starFilterAdapter3.m7731b();
            String str3 = "0";
            if (m7731b != 0) {
                if (m7731b == 1) {
                    str = "2";
                } else if (m7731b == 2) {
                    str = SdkVersion.MINI_VERSION;
                } else if (m7731b == 3) {
                    str = "3";
                }
                starsActivity.f23917C = str;
                if (starsActivity.f23923y.size() > 0) {
                    ArrayList<Nation> arrayList = starsActivity.f23923y;
                    StarFilterAdapter starFilterAdapter4 = starsActivity.f23919u;
                    str3 = String.valueOf(arrayList.get(starFilterAdapter4 == null ? 0 : starFilterAdapter4.m7731b()).getId());
                }
                starsActivity.f23916B = str3;
                starFilterAdapter = starsActivity.f23921w;
                str2 = null;
                if (starFilterAdapter != null && (data = starFilterAdapter.getData()) != null) {
                    starFilterAdapter2 = starsActivity.f23921w;
                    if (starFilterAdapter2 != null) {
                        i = starFilterAdapter2.m7731b();
                    }
                    str2 = data.get(i);
                }
                C7261l.m1865c(str2);
                starsActivity.f23918D = str2;
                if (C7261l.m1867a(str2, "全部")) {
                    starsActivity.f23918D = "";
                }
                ((DrawerLayout) starsActivity.findViewById(R$id.drawer)).m24387f();
            }
            str = str3;
            starsActivity.f23917C = str;
            if (starsActivity.f23923y.size() > 0) {
            }
            starsActivity.f23916B = str3;
            starFilterAdapter = starsActivity.f23921w;
            str2 = null;
            if (starFilterAdapter != null) {
                starFilterAdapter2 = starsActivity.f23921w;
                if (starFilterAdapter2 != null) {
                }
                str2 = data.get(i);
            }
            C7261l.m1865c(str2);
            starsActivity.f23918D = str2;
            if (C7261l.m1867a(str2, "全部")) {
            }
            ((DrawerLayout) starsActivity.findViewById(R$id.drawer)).m24387f();
        }
        C7786c.m177c().m168l(new C5405y(((ViewPager) starsActivity.findViewById(R$id.viewPager)).getCurrentItem() + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m6021X0(StarsActivity starsActivity, View view) {
        C7261l.m1863e(starsActivity, "this$0");
        ((DrawerLayout) starsActivity.findViewById(R$id.drawer)).m24405G(8388613);
    }

    /* renamed from: Y0 */
    private final void m6020Y0() {
        C5482i.m7101b().m7169Y(1).m2454k(C1477v.m20621f(this)).mo2376d(new C5828c());
    }

    /* renamed from: Z0 */
    private final void m6019Z0() {
        StarFilterAdapter starFilterAdapter = this.f23919u;
        if (starFilterAdapter != null) {
            starFilterAdapter.m7730c(0);
        }
        StarFilterAdapter starFilterAdapter2 = this.f23920v;
        if (starFilterAdapter2 != null) {
            starFilterAdapter2.m7730c(0);
        }
        StarFilterAdapter starFilterAdapter3 = this.f23921w;
        if (starFilterAdapter3 != null) {
            starFilterAdapter3.m7730c(0);
        }
        ((TextView) findViewById(R$id.tvTitleCup)).setVisibility(0);
        ((RecyclerView) findViewById(R$id.rvCup)).setVisibility(0);
    }

    /* renamed from: K0 */
    public final C7141n<String, String, String> m6034K0() {
        return new C7141n<>(this.f23916B, this.f23917C, this.f23918D);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_star);
        m14615C0();
        m14612F0("明星列表");
        this.f23915A = getIntent().getIntExtra("currentTab", 1);
        int i = R$id.btnAction;
        ((TextView) findViewById(i)).setVisibility(0);
        ((TextView) findViewById(i)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarsActivity.m6021X0(StarsActivity.this, view);
            }
        });
        m6033L0();
        m6020Y0();
    }
}
