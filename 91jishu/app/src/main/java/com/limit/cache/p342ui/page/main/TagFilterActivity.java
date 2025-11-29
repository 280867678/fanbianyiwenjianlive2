package com.limit.cache.p342ui.page.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.adapter.TagFilterMvListAdapter;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesAndTag;
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import java.util.ArrayList;
import java.util.Collection;
import p063c.p089d.p090a.p093l.C1477v;

/* renamed from: com.limit.cache.ui.page.main.TagFilterActivity */
/* loaded from: classes.dex */
public class TagFilterActivity extends PlayerBaseActivity {

    /* renamed from: A */
    private LoadService f23933A;

    /* renamed from: u */
    private RecyclerView f23934u;

    /* renamed from: v */
    private SmartRefreshLayout f23935v;

    /* renamed from: w */
    private int f23936w = 1;

    /* renamed from: x */
    private String f23937x;

    /* renamed from: y */
    private String f23938y;

    /* renamed from: z */
    private TagFilterMvListAdapter f23939z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.TagFilterActivity$a */
    /* loaded from: classes.dex */
    public class C5831a implements AbstractC6204h {
        C5831a() {
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
        /* renamed from: g */
        public void mo5089g(AbstractC6190f abstractC6190f) {
            TagFilterActivity.this.f23936w = 1;
            TagFilterActivity.this.m5993N0();
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
        /* renamed from: p */
        public void mo5098p(AbstractC6190f abstractC6190f) {
            TagFilterActivity.m5998I0(TagFilterActivity.this);
            TagFilterActivity.this.m5993N0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.TagFilterActivity$b */
    /* loaded from: classes.dex */
    public class C5832b extends AbstractC5471c<ListEntity<MoviesAndTag>> {
        C5832b(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            super.mo216a(th);
            TagFilterActivity.this.f23933A.showCallback(C5354b.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<MoviesAndTag> listEntity) {
            TagFilterActivity.this.f23935v.m5115w();
            TagFilterActivity.this.f23935v.m5120r();
            TagFilterActivity.this.f23933A.showSuccess();
            if (TagFilterActivity.this.f23936w == 1) {
                TagFilterActivity.this.f23939z.setNewData(listEntity.getList());
            } else {
                TagFilterActivity.this.f23939z.addData((Collection) listEntity.getList());
            }
            if (listEntity.getList().size() < 10) {
                TagFilterActivity.this.f23935v.m5142I(false);
                TagFilterActivity.this.f23935v.m5116v();
            }
            if (TagFilterActivity.this.f23939z.getData().isEmpty()) {
                TagFilterActivity.this.f23933A.showCallback(C5353a.class);
            }
        }
    }

    /* renamed from: I0 */
    static /* synthetic */ int m5998I0(TagFilterActivity tagFilterActivity) {
        int i = tagFilterActivity.f23936w;
        tagFilterActivity.f23936w = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public void m5993N0() {
        AbstractC5470b m7101b = C5482i.m7101b();
        String str = this.f23937x;
        m7101b.m7150i0(str, this.f23936w + "").m2454k(C1477v.m20621f(this)).mo2376d(new C5832b(this, false));
    }

    /* renamed from: O0 */
    private void m5992O0() {
        this.f23938y = getIntent().getStringExtra("tag");
        this.f23937x = getIntent().getStringExtra("tag_id");
        m14612F0(this.f23938y);
        m5993N0();
    }

    /* renamed from: P0 */
    private void m5991P0() {
        this.f23935v = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.f23934u = (RecyclerView) findViewById(R.id.recyclerView);
        this.f23934u.setLayoutManager(new LinearLayoutManager(this));
        TagFilterMvListAdapter tagFilterMvListAdapter = new TagFilterMvListAdapter(R.layout.item_tag_movies_list, new ArrayList());
        this.f23939z = tagFilterMvListAdapter;
        this.f23934u.setAdapter(tagFilterMvListAdapter);
        this.f23939z.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.z0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                TagFilterActivity.this.m5988S0(baseQuickAdapter, view, i);
            }
        });
        this.f23933A = LoadSir.getDefault().register(this.f23935v, new C5919y0(this));
        this.f23935v.m5142I(true);
        this.f23935v.m5140K(true);
        this.f23935v.m5143H(true);
        this.f23935v.m5136O(new C5831a());
    }

    /* renamed from: Q0 */
    public static void m5990Q0(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, TagFilterActivity.class);
        intent.putExtra("tag", str);
        intent.putExtra("tag_id", str2);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public /* synthetic */ void m5988S0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MoviesDetailActivity.m6221N1(this, this.f23939z.getItem(i).getId() + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public /* synthetic */ void m5986U0(View view) {
        m5993N0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tag_filter_mv);
        m14615C0();
        m5991P0();
        m5992O0();
    }
}
