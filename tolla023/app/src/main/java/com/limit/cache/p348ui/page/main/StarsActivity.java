package com.limit.cache.p348ui.page.main;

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
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5414t;
import com.limit.cache.adapter.StarFilterAdapter;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Nation;
import com.limit.cache.p341d.C5468d0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5665h0;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.fragment.StarListFragment;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7483n;
import p426f.C7487r;
import p426f.p430s.C7507h;
import p426f.p430s.C7512l;
import p426f.p430s.C7513m;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.StarsActivity */
/* loaded from: classes.dex */
public final class StarsActivity extends BaseActivity {

    /* renamed from: u */
    private StarFilterAdapter f24547u;

    /* renamed from: v */
    private StarFilterAdapter f24548v;

    /* renamed from: w */
    private StarFilterAdapter f24549w;

    /* renamed from: x */
    private final ArrayList<Category> f24550x = new ArrayList<>();

    /* renamed from: y */
    private final ArrayList<Nation> f24551y = new ArrayList<>();

    /* renamed from: z */
    private int f24552z = 1;

    /* renamed from: A */
    private int f24543A = 1;

    /* renamed from: B */
    private String f24544B = "0";

    /* renamed from: C */
    private String f24545C = "0";

    /* renamed from: D */
    private String f24546D = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.StarsActivity$a */
    /* loaded from: classes.dex */
    public static final class C6105a extends AbstractC7605m implements AbstractC7578l<C5665h0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.main.StarsActivity$a$a */
        /* loaded from: classes.dex */
        public static final class C6106a extends AbstractC7605m implements AbstractC7578l<Integer, C7487r> {

            /* renamed from: b */
            final /* synthetic */ StarsActivity f24554b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6106a(StarsActivity starsActivity) {
                super(1);
                this.f24554b = starsActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Integer num) {
                m6291d(num.intValue());
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6291d(int i) {
                if (i != 0 || !ApplicationC5437b.f23061h.m15534l()) {
                    this.f24554b.f24552z = i;
                    return;
                }
                C5477j.m8341B(this.f24554b);
                ((ViewPager) this.f24554b.findViewById(R$id.viewPager)).setCurrentItem(this.f24554b.f24552z);
            }
        }

        C6105a() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5665h0 c5665h0) {
            m6292d(c5665h0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6292d(C5665h0 c5665h0) {
            C7603l.m1980e(c5665h0, "$this$addOnPageChangeListener");
            c5665h0.m7669a(new C6106a(StarsActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarsActivity$b */
    /* loaded from: classes.dex */
    public static final class C6107b extends DrawerLayout.AbstractC0519g {
        C6107b() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0519g, androidx.drawerlayout.widget.DrawerLayout.AbstractC0515d
        /* renamed from: b */
        public void mo6290b(View view) {
            C7603l.m1980e(view, "drawerView");
            super.mo6290b(view);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarsActivity$c */
    /* loaded from: classes.dex */
    public static final class C6108c extends AbstractC5583c<ListEntity<Nation>> {
        C6108c() {
            super(StarsActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Nation> listEntity) {
            int m2090q;
            C7603l.m1980e(listEntity, C6817am.f26898aH);
            if (listEntity.getList() != null) {
                StarsActivity.this.f24551y.clear();
                StarsActivity.this.f24551y.addAll(listEntity.getList());
                StarFilterAdapter starFilterAdapter = StarsActivity.this.f24547u;
                if (starFilterAdapter == null) {
                    return;
                }
                ArrayList<Nation> arrayList = StarsActivity.this.f24551y;
                m2090q = C7513m.m2090q(arrayList, 10);
                ArrayList arrayList2 = new ArrayList(m2090q);
                for (Nation nation : arrayList) {
                    arrayList2.add(nation.getTitle());
                }
                starFilterAdapter.setNewData(arrayList2);
            }
        }
    }

    /* renamed from: V0 */
    private final void m6307V0() {
        List m2097j;
        List m2097j2;
        List m2097j3;
        List m2141q;
        int i = R$id.viewPager;
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(4);
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        StarListFragment.C5753a c5753a = StarListFragment.f23760f;
        m2097j = C7512l.m2097j(c5753a.m7278a(1), c5753a.m7278a(2), c5753a.m7278a(3), c5753a.m7278a(4));
        m2097j2 = C7512l.m2097j("我关注的", "最新收录", "片量最多", "最高人气");
        ((ViewPager) findViewById(i)).setAdapter(new C5414t(m25370m0, m2097j, m2097j2));
        int i2 = R$id.tabLayout;
        ((SlidingTabLayout) findViewById(i2)).setViewPager((ViewPager) findViewById(i));
        ((SlidingTabLayout) findViewById(i2)).setCurrentTab(this.f24543A);
        ViewPager viewPager = (ViewPager) findViewById(i);
        C7603l.m1981d(viewPager, "viewPager");
        C5677p.m7645a(viewPager, new C6105a());
        int i3 = R$id.drawer;
        ((DrawerLayout) findViewById(i3)).m25427a(new C6107b());
        int i4 = R$id.rvNation;
        ((RecyclerView) findViewById(i4)).setLayoutManager(new GridLayoutManager(this, 3));
        final StarFilterAdapter starFilterAdapter = new StarFilterAdapter();
        starFilterAdapter.bindToRecyclerView((RecyclerView) findViewById(i4));
        starFilterAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.c1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i5) {
                StarsActivity.m6306W0(StarFilterAdapter.this, baseQuickAdapter, view, i5);
            }
        });
        C7487r c7487r = C7487r.f29901a;
        this.f24547u = starFilterAdapter;
        int i5 = R$id.rvGender;
        ((RecyclerView) findViewById(i5)).setLayoutManager(new GridLayoutManager(this, 3));
        final StarFilterAdapter starFilterAdapter2 = new StarFilterAdapter();
        starFilterAdapter2.bindToRecyclerView((RecyclerView) findViewById(i5));
        m2097j3 = C7512l.m2097j("全部", "男性", "女性", "中性");
        starFilterAdapter2.setNewData(m2097j3);
        starFilterAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.d1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i6) {
                StarsActivity.m6305X0(StarFilterAdapter.this, this, baseQuickAdapter, view, i6);
            }
        });
        this.f24548v = starFilterAdapter2;
        int i6 = R$id.rvCup;
        ((RecyclerView) findViewById(i6)).setLayoutManager(new GridLayoutManager(this, 3));
        final StarFilterAdapter starFilterAdapter3 = new StarFilterAdapter();
        starFilterAdapter3.bindToRecyclerView((RecyclerView) findViewById(i6));
        starFilterAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.a1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                StarsActivity.m6304Y0(StarFilterAdapter.this, baseQuickAdapter, view, i7);
            }
        });
        String[] stringArray = getResources().getStringArray(R.array.cup_list);
        C7603l.m1981d(stringArray, "resources.getStringArray(R.array.cup_list)");
        m2141q = C7507h.m2141q(stringArray);
        starFilterAdapter3.setNewData(m2141q);
        this.f24549w = starFilterAdapter3;
        ((Button) findViewById(R$id.btnReset)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarsActivity.m6303Z0(StarsActivity.this, view);
            }
        });
        ((Button) findViewById(R$id.btnConfirm)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarsActivity.m6302a1(StarsActivity.this, view);
            }
        });
        ((DrawerLayout) findViewById(i3)).m25422f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public static final void m6306W0(StarFilterAdapter starFilterAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(starFilterAdapter, "$this_apply");
        starFilterAdapter.m8598c(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m6305X0(StarFilterAdapter starFilterAdapter, StarsActivity starsActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        StarFilterAdapter starFilterAdapter2;
        C7603l.m1980e(starFilterAdapter, "$this_apply");
        C7603l.m1980e(starsActivity, "this$0");
        starFilterAdapter.m8598c(i);
        int i2 = 8;
        ((TextView) starsActivity.findViewById(R$id.tvTitleCup)).setVisibility(starFilterAdapter.m8599b() == 1 ? 8 : 0);
        RecyclerView recyclerView = (RecyclerView) starsActivity.findViewById(R$id.rvCup);
        if (starFilterAdapter.m8599b() != 1) {
            i2 = 0;
        }
        recyclerView.setVisibility(i2);
        if (starFilterAdapter.m8599b() != 1 || (starFilterAdapter2 = starsActivity.f24549w) == null) {
            return;
        }
        starFilterAdapter2.m8598c(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public static final void m6304Y0(StarFilterAdapter starFilterAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(starFilterAdapter, "$this_apply");
        starFilterAdapter.m8598c(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public static final void m6303Z0(StarsActivity starsActivity, View view) {
        C7603l.m1980e(starsActivity, "this$0");
        starsActivity.m6293j1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* renamed from: a1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6302a1(StarsActivity starsActivity, View view) {
        String str;
        StarFilterAdapter starFilterAdapter;
        String str2;
        List<String> data;
        StarFilterAdapter starFilterAdapter2;
        C7603l.m1980e(starsActivity, "this$0");
        if (NetworkUtils.isConnected(ApplicationC5437b.f23061h)) {
            StarFilterAdapter starFilterAdapter3 = starsActivity.f24548v;
            int i = 0;
            int m8599b = starFilterAdapter3 == null ? 0 : starFilterAdapter3.m8599b();
            String str3 = "0";
            if (m8599b != 0) {
                if (m8599b == 1) {
                    str = "2";
                } else if (m8599b == 2) {
                    str = SdkVersion.MINI_VERSION;
                } else if (m8599b == 3) {
                    str = "3";
                }
                starsActivity.f24545C = str;
                if (starsActivity.f24551y.size() > 0) {
                    ArrayList<Nation> arrayList = starsActivity.f24551y;
                    StarFilterAdapter starFilterAdapter4 = starsActivity.f24547u;
                    str3 = String.valueOf(arrayList.get(starFilterAdapter4 == null ? 0 : starFilterAdapter4.m8599b()).getId());
                }
                starsActivity.f24544B = str3;
                starFilterAdapter = starsActivity.f24549w;
                str2 = null;
                if (starFilterAdapter != null && (data = starFilterAdapter.getData()) != null) {
                    starFilterAdapter2 = starsActivity.f24549w;
                    if (starFilterAdapter2 != null) {
                        i = starFilterAdapter2.m8599b();
                    }
                    str2 = data.get(i);
                }
                C7603l.m1982c(str2);
                starsActivity.f24546D = str2;
                if (C7603l.m1984a(str2, "全部")) {
                    starsActivity.f24546D = "";
                }
                ((DrawerLayout) starsActivity.findViewById(R$id.drawer)).m25422f();
            }
            str = str3;
            starsActivity.f24545C = str;
            if (starsActivity.f24551y.size() > 0) {
            }
            starsActivity.f24544B = str3;
            starFilterAdapter = starsActivity.f24549w;
            str2 = null;
            if (starFilterAdapter != null) {
                starFilterAdapter2 = starsActivity.f24549w;
                if (starFilterAdapter2 != null) {
                }
                str2 = data.get(i);
            }
            C7603l.m1982c(str2);
            starsActivity.f24546D = str2;
            if (C7603l.m1984a(str2, "全部")) {
            }
            ((DrawerLayout) starsActivity.findViewById(R$id.drawer)).m25422f();
        }
        C8162c.m177c().m168l(new C5468d0(((ViewPager) starsActivity.findViewById(R$id.viewPager)).getCurrentItem() + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h1 */
    public static final void m6295h1(StarsActivity starsActivity, View view) {
        C7603l.m1980e(starsActivity, "this$0");
        ((DrawerLayout) starsActivity.findViewById(R$id.drawer)).m25440G(8388613);
    }

    /* renamed from: i1 */
    private final void m6294i1() {
        C5594i.m7839b().m7882n0(1).m2583k(C1493w.m21634f(this)).mo2505d(new C6108c());
    }

    /* renamed from: j1 */
    private final void m6293j1() {
        StarFilterAdapter starFilterAdapter = this.f24547u;
        if (starFilterAdapter != null) {
            starFilterAdapter.m8598c(0);
        }
        StarFilterAdapter starFilterAdapter2 = this.f24548v;
        if (starFilterAdapter2 != null) {
            starFilterAdapter2.m8598c(0);
        }
        StarFilterAdapter starFilterAdapter3 = this.f24549w;
        if (starFilterAdapter3 != null) {
            starFilterAdapter3.m8598c(0);
        }
        ((TextView) findViewById(R$id.tvTitleCup)).setVisibility(0);
        ((RecyclerView) findViewById(R$id.rvCup)).setVisibility(0);
    }

    /* renamed from: U0 */
    public final C7483n<String, String, String> m6308U0() {
        return new C7483n<>(this.f24544B, this.f24545C, this.f24546D);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_star);
        m15551M0();
        m15548P0("明星列表");
        this.f24543A = getIntent().getIntExtra("currentTab", 1);
        int i = R$id.btnAction;
        ((TextView) findViewById(i)).setVisibility(0);
        ((TextView) findViewById(i)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.b1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarsActivity.m6295h1(StarsActivity.this, view);
            }
        });
        m6307V0();
        m6294i1();
    }
}
