package com.limit.cache.p343ui.page.main;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.AbstractC0546j;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5297p;
import com.limit.cache.adapter.StarFilterAdapter;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Nation;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5380y;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5497b0;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p343ui.fragment.StarListFragment;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.C7114n;
import p423f.C7118r;
import p423f.p427s.C7138h;
import p423f.p427s.C7143l;
import p423f.p427s.C7144m;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.main.StarsActivity */
/* loaded from: classes.dex */
public final class StarsActivity extends BaseActivity {

    /* renamed from: u */
    private StarFilterAdapter f21767u;

    /* renamed from: v */
    private StarFilterAdapter f21768v;

    /* renamed from: w */
    private StarFilterAdapter f21769w;

    /* renamed from: x */
    private final ArrayList<Category> f21770x = new ArrayList<>();

    /* renamed from: y */
    private final ArrayList<Nation> f21771y = new ArrayList<>();

    /* renamed from: z */
    private int f21772z = 1;

    /* renamed from: A */
    private int f21763A = 1;

    /* renamed from: B */
    private String f21764B = "0";

    /* renamed from: C */
    private String f21765C = "0";

    /* renamed from: D */
    private String f21766D = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.StarsActivity$a */
    /* loaded from: classes.dex */
    public static final class C5799a extends AbstractC7236m implements AbstractC7209l<C5497b0, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.main.StarsActivity$a$a */
        /* loaded from: classes.dex */
        public static final class C5800a extends AbstractC7236m implements AbstractC7209l<Integer, C7118r> {

            /* renamed from: b */
            final /* synthetic */ StarsActivity f21774b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5800a(StarsActivity starsActivity) {
                super(1);
                this.f21774b = starsActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Integer num) {
                mo21509d(num.intValue());
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21509d(int i) {
                if (i != 0 || !ApplicationC5319b.f20658h.mo12209l()) {
                    this.f21774b.f21772z = i;
                    return;
                }
                C5352i.m23845w(this.f21774b);
                ((ViewPager) this.f21774b.findViewById(R$id.viewPager)).setCurrentItem(this.f21774b.f21772z);
            }
        }

        C5799a() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5497b0 c5497b0) {
            mo21508d(c5497b0);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21508d(C5497b0 c5497b0) {
            C7234l.m30617e(c5497b0, "$this$addOnPageChangeListener");
            c5497b0.mo21145b(new C5800a(StarsActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarsActivity$b */
    /* loaded from: classes.dex */
    public static final class C5801b extends DrawerLayout.AbstractC0508g {
        C5801b() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0508g, androidx.drawerlayout.widget.DrawerLayout.AbstractC0504d
        /* renamed from: b */
        public void mo2931b(View view) {
            C7234l.m30617e(view, "drawerView");
            super.mo2931b(view);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarsActivity$c */
    /* loaded from: classes.dex */
    public static final class C5802c extends AbstractC5445c<ListEntity<Nation>> {
        C5802c() {
            super(StarsActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Nation> listEntity) {
            int m30495p;
            C7234l.m30617e(listEntity, C6448am.f23979aH);
            if (listEntity.getList() != null) {
                StarsActivity.this.f21771y.clear();
                StarsActivity.this.f21771y.addAll(listEntity.getList());
                StarFilterAdapter starFilterAdapter = StarsActivity.this.f21767u;
                if (starFilterAdapter == null) {
                    return;
                }
                ArrayList<Nation> arrayList = StarsActivity.this.f21771y;
                m30495p = C7144m.m30495p(arrayList, 10);
                ArrayList arrayList2 = new ArrayList(m30495p);
                for (Nation nation : arrayList) {
                    arrayList2.add(nation.getTitle());
                }
                starFilterAdapter.setNewData(arrayList2);
            }
        }
    }

    /* renamed from: L0 */
    private final void m25714L0() {
        List m30488i;
        List m30488i2;
        List m30488i3;
        List m30448p;
        int i = R$id.viewPager;
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(4);
        AbstractC0546j mo3155c0 = mo3155c0();
        C7234l.m30616d(mo3155c0, "supportFragmentManager");
        StarListFragment.C5565a c5565a = StarListFragment.f21197f;
        m30488i = C7143l.m30488i(c5565a.mo21253a(1), c5565a.mo21253a(2), c5565a.mo21253a(3), c5565a.mo21253a(4));
        m30488i2 = C7143l.m30488i("我关注的", "最新收录", "片量最多", "最高人气");
        ((ViewPager) findViewById(i)).setAdapter(new C5297p(mo3155c0, m30488i, m30488i2));
        int i2 = R$id.tabLayout;
        ((SlidingTabLayout) findViewById(i2)).setViewPager((ViewPager) findViewById(i));
        ((SlidingTabLayout) findViewById(i2)).setCurrentTab(this.f21763A);
        ViewPager viewPager = (ViewPager) findViewById(i);
        C7234l.m30616d(viewPager, "viewPager");
        C5508k.m24451a(viewPager, new C5799a());
        int i3 = R$id.drawer;
        ((DrawerLayout) findViewById(i3)).mo2876a(new C5801b());
        int i4 = R$id.rvNation;
        ((RecyclerView) findViewById(i4)).setLayoutManager(new GridLayoutManager(this, 3));
        final StarFilterAdapter starFilterAdapter = new StarFilterAdapter();
        starFilterAdapter.bindToRecyclerView((RecyclerView) findViewById(i4));
        starFilterAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.r0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i5) {
                StarsActivity.m25715M0(StarFilterAdapter.this, baseQuickAdapter, view, i5);
            }
        });
        C7118r c7118r = C7118r.f26294a;
        this.f21767u = starFilterAdapter;
        int i5 = R$id.rvGender;
        ((RecyclerView) findViewById(i5)).setLayoutManager(new GridLayoutManager(this, 3));
        final StarFilterAdapter starFilterAdapter2 = new StarFilterAdapter();
        starFilterAdapter2.bindToRecyclerView((RecyclerView) findViewById(i5));
        m30488i3 = C7143l.m30488i("全部", "男性", "女性", "中性");
        starFilterAdapter2.setNewData(m30488i3);
        starFilterAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.s0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i6) {
                StarsActivity.m25716N0(StarFilterAdapter.this, this, baseQuickAdapter, view, i6);
            }
        });
        this.f21768v = starFilterAdapter2;
        int i6 = R$id.rvCup;
        ((RecyclerView) findViewById(i6)).setLayoutManager(new GridLayoutManager(this, 3));
        final StarFilterAdapter starFilterAdapter3 = new StarFilterAdapter();
        starFilterAdapter3.bindToRecyclerView((RecyclerView) findViewById(i6));
        starFilterAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.p0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                StarsActivity.m25717O0(StarFilterAdapter.this, baseQuickAdapter, view, i7);
            }
        });
        String[] stringArray = getResources().getStringArray(R.array.cup_list);
        C7234l.m30616d(stringArray, "resources.getStringArray(R.array.cup_list)");
        m30448p = C7138h.m30448p(stringArray);
        starFilterAdapter3.setNewData(m30448p);
        this.f21769w = starFilterAdapter3;
        ((Button) findViewById(R$id.btnReset)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarsActivity.m25718P0(StarsActivity.this, view);
            }
        });
        ((Button) findViewById(R$id.btnConfirm)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarsActivity.m25719Q0(StarsActivity.this, view);
            }
        });
        ((DrawerLayout) findViewById(i3)).mo2887f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m25715M0(StarFilterAdapter starFilterAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(starFilterAdapter, "$this_apply");
        starFilterAdapter.mo19309c(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final void m25716N0(StarFilterAdapter starFilterAdapter, StarsActivity starsActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        StarFilterAdapter starFilterAdapter2;
        C7234l.m30617e(starFilterAdapter, "$this_apply");
        C7234l.m30617e(starsActivity, "this$0");
        starFilterAdapter.mo19309c(i);
        int i2 = 8;
        ((TextView) starsActivity.findViewById(R$id.tvTitleCup)).setVisibility(starFilterAdapter.mo19308b() == 1 ? 8 : 0);
        RecyclerView recyclerView = (RecyclerView) starsActivity.findViewById(R$id.rvCup);
        if (starFilterAdapter.mo19308b() != 1) {
            i2 = 0;
        }
        recyclerView.setVisibility(i2);
        if (starFilterAdapter.mo19308b() != 1 || (starFilterAdapter2 = starsActivity.f21769w) == null) {
            return;
        }
        starFilterAdapter2.mo19309c(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public static final void m25717O0(StarFilterAdapter starFilterAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(starFilterAdapter, "$this_apply");
        starFilterAdapter.mo19309c(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public static final void m25718P0(StarsActivity starsActivity, View view) {
        C7234l.m30617e(starsActivity, "this$0");
        starsActivity.m25728Z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* renamed from: Q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m25719Q0(StarsActivity starsActivity, View view) {
        String str;
        StarFilterAdapter starFilterAdapter;
        String str2;
        List<String> data;
        StarFilterAdapter starFilterAdapter2;
        C7234l.m30617e(starsActivity, "this$0");
        if (NetworkUtils.isConnected(ApplicationC5319b.f20658h)) {
            StarFilterAdapter starFilterAdapter3 = starsActivity.f21768v;
            int i = 0;
            int mo19308b = starFilterAdapter3 == null ? 0 : starFilterAdapter3.mo19308b();
            String str3 = "0";
            if (mo19308b != 0) {
                if (mo19308b == 1) {
                    str = "2";
                } else if (mo19308b == 2) {
                    str = SdkVersion.MINI_VERSION;
                } else if (mo19308b == 3) {
                    str = "3";
                }
                starsActivity.f21765C = str;
                if (starsActivity.f21771y.size() > 0) {
                    ArrayList<Nation> arrayList = starsActivity.f21771y;
                    StarFilterAdapter starFilterAdapter4 = starsActivity.f21767u;
                    str3 = String.valueOf(arrayList.get(starFilterAdapter4 == null ? 0 : starFilterAdapter4.mo19308b()).getId());
                }
                starsActivity.f21764B = str3;
                starFilterAdapter = starsActivity.f21769w;
                str2 = null;
                if (starFilterAdapter != null && (data = starFilterAdapter.getData()) != null) {
                    starFilterAdapter2 = starsActivity.f21769w;
                    if (starFilterAdapter2 != null) {
                        i = starFilterAdapter2.mo19308b();
                    }
                    str2 = data.get(i);
                }
                C7234l.m30615c(str2);
                starsActivity.f21766D = str2;
                if (C7234l.m30613a(str2, "全部")) {
                    starsActivity.f21766D = "";
                }
                ((DrawerLayout) starsActivity.findViewById(R$id.drawer)).mo2887f();
            }
            str = str3;
            starsActivity.f21765C = str;
            if (starsActivity.f21771y.size() > 0) {
            }
            starsActivity.f21764B = str3;
            starFilterAdapter = starsActivity.f21769w;
            str2 = null;
            if (starFilterAdapter != null) {
                starFilterAdapter2 = starsActivity.f21769w;
                if (starFilterAdapter2 != null) {
                }
                str2 = data.get(i);
            }
            C7234l.m30615c(str2);
            starsActivity.f21766D = str2;
            if (C7234l.m30613a(str2, "全部")) {
            }
            ((DrawerLayout) starsActivity.findViewById(R$id.drawer)).mo2887f();
        }
        C7759c.m32683c().mo26425l(new C5380y(((ViewPager) starsActivity.findViewById(R$id.viewPager)).getCurrentItem() + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m25726X0(StarsActivity starsActivity, View view) {
        C7234l.m30617e(starsActivity, "this$0");
        ((DrawerLayout) starsActivity.findViewById(R$id.drawer)).mo2867G(8388613);
    }

    /* renamed from: Y0 */
    private final void m25727Y0() {
        C5456i.m24297b().mo21022Y(1).mo24599k(C1459v.m7424f(this)).mo24598d(new C5802c());
    }

    /* renamed from: Z0 */
    private final void m25728Z0() {
        StarFilterAdapter starFilterAdapter = this.f21767u;
        if (starFilterAdapter != null) {
            starFilterAdapter.mo19309c(0);
        }
        StarFilterAdapter starFilterAdapter2 = this.f21768v;
        if (starFilterAdapter2 != null) {
            starFilterAdapter2.mo19309c(0);
        }
        StarFilterAdapter starFilterAdapter3 = this.f21769w;
        if (starFilterAdapter3 != null) {
            starFilterAdapter3.mo19309c(0);
        }
        ((TextView) findViewById(R$id.tvTitleCup)).setVisibility(0);
        ((RecyclerView) findViewById(R$id.rvCup)).setVisibility(0);
    }

    /* renamed from: K0 */
    public final C7114n<String, String, String> mo21507K0() {
        return new C7114n<>(this.f21764B, this.f21765C, this.f21766D);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_star);
        mo12188C0();
        mo12190F0("明星列表");
        this.f21763A = getIntent().getIntExtra("currentTab", 1);
        int i = R$id.btnAction;
        ((TextView) findViewById(i)).setVisibility(0);
        ((TextView) findViewById(i)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarsActivity.m25726X0(StarsActivity.this, view);
            }
        });
        m25714L0();
        m25727Y0();
    }
}
