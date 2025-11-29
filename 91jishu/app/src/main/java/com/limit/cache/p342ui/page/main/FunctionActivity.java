package com.limit.cache.p342ui.page.main;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.KeywordsTagAdapter;
import com.limit.cache.adapter.SearchTagAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.KeyWords;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesTag;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5378j;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.mine.MySheetFolderActivity;
import com.p481cw.p482x173d658.R;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6475am;
import java.util.List;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p424c0.C7123q;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.main.FunctionActivity */
/* loaded from: classes.dex */
public final class FunctionActivity extends BaseActivity {

    /* renamed from: u */
    private ListEntity<KeyWords> f23787u;

    /* renamed from: v */
    private ListEntity<VideoTag> f23788v;

    /* renamed from: com.limit.cache.ui.page.main.FunctionActivity$a */
    /* loaded from: classes.dex */
    public static final class C5783a extends AbstractC5471c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5783a() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            ((RelativeLayout) FunctionActivity.this.findViewById(R$id.rl_his_search)).setVisibility(8);
            ((RecyclerView) FunctionActivity.this.findViewById(R$id.tfl_history)).setVisibility(8);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.FunctionActivity$b */
    /* loaded from: classes.dex */
    public static final class C5784b extends AbstractC5471c<ListEntity<MoviesTag>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5784b() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<MoviesTag> listEntity) {
            LinearLayout linearLayout;
            int i;
            C7261l.m1863e(listEntity, C6475am.f26140aH);
            if (listEntity.getList() == null || listEntity.getList().size() == 0) {
                linearLayout = (LinearLayout) FunctionActivity.this.findViewById(R$id.lltTags);
                i = 8;
            } else {
                linearLayout = (LinearLayout) FunctionActivity.this.findViewById(R$id.lltTags);
                i = 0;
            }
            linearLayout.setVisibility(i);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.FunctionActivity$c */
    /* loaded from: classes.dex */
    public static final class C5785c extends AbstractC5471c<ListEntity<KeyWords>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5785c() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<KeyWords> listEntity) {
            FunctionActivity.this.f23787u = listEntity;
            if ((listEntity == null ? null : listEntity.getList()) == null || listEntity.getList().size() == 0) {
                ((RelativeLayout) FunctionActivity.this.findViewById(R$id.rl_his_search)).setVisibility(8);
                ((RecyclerView) FunctionActivity.this.findViewById(R$id.tfl_history)).setVisibility(8);
                return;
            }
            ((RelativeLayout) FunctionActivity.this.findViewById(R$id.rl_his_search)).setVisibility(0);
            ((RecyclerView) FunctionActivity.this.findViewById(R$id.tfl_history)).setVisibility(0);
            FunctionActivity.this.m6284O0(listEntity.getList());
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.FunctionActivity$d */
    /* loaded from: classes.dex */
    public static final class C5786d extends AbstractC5471c<ListEntity<VideoTag>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5786d() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<VideoTag> listEntity) {
            FunctionActivity.this.f23788v = listEntity;
            if ((listEntity == null ? null : listEntity.getList()) == null || listEntity.getList().size() == 0) {
                return;
            }
            FunctionActivity functionActivity = FunctionActivity.this;
            List<VideoTag> list = listEntity.getList();
            C7261l.m1864d(list, "t.list");
            functionActivity.m6282Q0(list);
        }
    }

    /* renamed from: K0 */
    private final void m6288K0() {
        C5482i.m7101b().m7130s0().m2454k(C1477v.m20621f(this)).mo2376d(new C5783a());
    }

    /* renamed from: L0 */
    private final void m6287L0() {
        C5482i.m7101b().m7163c().m2454k(C1477v.m20621f(this)).mo2376d(new C5784b());
    }

    /* renamed from: M0 */
    private final void m6286M0() {
        AdData m7469a = C5379k.m7469a();
        C5378j.m7481g((XBanner) findViewById(R.id.banner1), m7469a == null ? null : m7469a.getClass_top(), 0, 4, null);
        C5378j.m7481g((XBanner) findViewById(R.id.banner2), m7469a == null ? null : m7469a.getClass_under(), 0, 4, null);
    }

    /* renamed from: N0 */
    private final void m6285N0() {
        C5482i.m7101b().m7128t0().m2454k(C1477v.m20621f(this)).mo2376d(new C5785c());
        C5482i.m7101b().m7125v().m2454k(C1477v.m20621f(this)).mo2376d(new C5786d());
    }

    /* renamed from: O0 */
    public final void m6284O0(final List<KeyWords> list) {
        if ((list == null ? 0 : list.size()) > 30) {
            list = list == null ? null : list.subList(0, 30);
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.tfl_history);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(this));
        KeywordsTagAdapter keywordsTagAdapter = new KeywordsTagAdapter(R.layout.item_tag_flow, list);
        keywordsTagAdapter.bindToRecyclerView(recyclerView);
        keywordsTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.d
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FunctionActivity.m6283P0(list, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: P0 */
    public static final void m6283P0(List list, FunctionActivity functionActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        KeyWords keyWords;
        CharSequence m2088r0;
        C7261l.m1863e(functionActivity, "this$0");
        String str = null;
        String keywords = (list == null || (keyWords = (KeyWords) list.get(i)) == null) ? null : keyWords.getKeywords();
        if (C1482y.m20597a(keywords)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, functionActivity.getString(R.string.contain_emoji));
            return;
        }
        if (keywords != null) {
            m2088r0 = C7123q.m2088r0(keywords);
            str = m2088r0.toString();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5377i.m7526L(functionActivity, keywords, functionActivity.f23787u, functionActivity.f23788v);
    }

    /* renamed from: Q0 */
    public final void m6282Q0(final List<VideoTag> list) {
        if (list.size() > 30) {
            list = list.subList(0, 30);
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.tfl_hot);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(this));
        SearchTagAdapter searchTagAdapter = new SearchTagAdapter(R.layout.item_tag_flow, list);
        searchTagAdapter.bindToRecyclerView(recyclerView);
        searchTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FunctionActivity.m6281R0(list, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: R0 */
    public static final void m6281R0(List list, FunctionActivity functionActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CharSequence m2088r0;
        C7261l.m1863e(list, "$listData");
        C7261l.m1863e(functionActivity, "this$0");
        VideoTag videoTag = (VideoTag) list.get(i);
        String str = null;
        String title = videoTag == null ? null : videoTag.getTitle();
        if (C1482y.m20597a(title)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, functionActivity.getString(R.string.contain_emoji));
            return;
        }
        if (title != null) {
            m2088r0 = C7123q.m2088r0(title);
            str = m2088r0.toString();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5377i.m7526L(functionActivity, title, functionActivity.f23787u, functionActivity.f23788v);
    }

    /* renamed from: S0 */
    private final void m6280S0() {
        ((ImageView) findViewById(R$id.iv_del_key)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.g
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6279T0(FunctionActivity.this, view);
            }
        });
        ((RelativeLayout) findViewById(R$id.rltSearch)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.e
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6278U0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltStars)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.h
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6277V0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltTags)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.i
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6276W0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltProducer)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.f
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6275X0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltMyCollections)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.j
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6274Y0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltMyDownloads)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.k
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6273Z0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltMyVisits)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.b
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6272a1(FunctionActivity.this, view);
            }
        });
    }

    /* renamed from: T0 */
    public static final void m6279T0(FunctionActivity functionActivity, View view) {
        C7261l.m1863e(functionActivity, "this$0");
        functionActivity.m6288K0();
    }

    /* renamed from: U0 */
    public static final void m6278U0(FunctionActivity functionActivity, View view) {
        C7261l.m1863e(functionActivity, "this$0");
        C5377i.m7526L(functionActivity, "", functionActivity.f23787u, functionActivity.f23788v);
    }

    /* renamed from: V0 */
    public static final void m6277V0(FunctionActivity functionActivity, View view) {
        C7261l.m1863e(functionActivity, "this$0");
        functionActivity.startActivity(new Intent(functionActivity, StarsActivity.class));
    }

    /* renamed from: W0 */
    public static final void m6276W0(FunctionActivity functionActivity, View view) {
        C7261l.m1863e(functionActivity, "this$0");
        new TagFragmentDialog().show(functionActivity.m24335c0(), "tag");
    }

    /* renamed from: X0 */
    public static final void m6275X0(FunctionActivity functionActivity, View view) {
        C7261l.m1863e(functionActivity, "this$0");
        functionActivity.startActivity(new Intent(functionActivity, ProductListActivity.class));
    }

    /* renamed from: Y0 */
    public static final void m6274Y0(FunctionActivity functionActivity, View view) {
        C7261l.m1863e(functionActivity, "this$0");
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7491w(functionActivity);
        } else {
            functionActivity.startActivity(new Intent(functionActivity, MySheetFolderActivity.class));
        }
    }

    /* renamed from: Z0 */
    public static final void m6273Z0(FunctionActivity functionActivity, View view) {
        C7261l.m1863e(functionActivity, "this$0");
        C5377i.m7498p(functionActivity);
    }

    /* renamed from: a1 */
    public static final void m6272a1(FunctionActivity functionActivity, View view) {
        C7261l.m1863e(functionActivity, "this$0");
        C5377i.m7500n(functionActivity);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_function);
        m14615C0();
        m14617A0().setText(getString(R.string.app_name));
        m6286M0();
        m6287L0();
        m6280S0();
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m6285N0();
    }
}
