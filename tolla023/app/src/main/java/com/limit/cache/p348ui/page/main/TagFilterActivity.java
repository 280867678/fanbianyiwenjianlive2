package com.limit.cache.p348ui.page.main;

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
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import java.util.ArrayList;
import java.util.Collection;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.ui.page.main.TagFilterActivity */
/* loaded from: classes.dex */
public class TagFilterActivity extends PlayerBaseActivity {

    /* renamed from: A */
    private LoadService f24561A;

    /* renamed from: u */
    private RecyclerView f24562u;

    /* renamed from: v */
    private SmartRefreshLayout f24563v;

    /* renamed from: w */
    private int f24564w = 1;

    /* renamed from: x */
    private String f24565x;

    /* renamed from: y */
    private String f24566y;

    /* renamed from: z */
    private TagFilterMvListAdapter f24567z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.TagFilterActivity$a */
    /* loaded from: classes.dex */
    public class C6111a implements AbstractC6546h {
        C6111a() {
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            TagFilterActivity.m6272S0(TagFilterActivity.this);
            TagFilterActivity.this.m6267X0();
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            TagFilterActivity.this.f24564w = 1;
            TagFilterActivity.this.m6267X0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.TagFilterActivity$b */
    /* loaded from: classes.dex */
    public class C6112b extends AbstractC5583c<ListEntity<MoviesAndTag>> {
        C6112b(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            super.mo248a(th);
            TagFilterActivity.this.f24561A.showCallback(C5447b.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<MoviesAndTag> listEntity) {
            TagFilterActivity.this.f24563v.m5242w();
            TagFilterActivity.this.f24563v.m5247r();
            TagFilterActivity.this.f24561A.showSuccess();
            if (TagFilterActivity.this.f24564w == 1) {
                TagFilterActivity.this.f24567z.setNewData(listEntity.getList());
            } else {
                TagFilterActivity.this.f24567z.addData((Collection) listEntity.getList());
            }
            if (listEntity.getList().size() < 10) {
                TagFilterActivity.this.f24563v.m5269I(false);
                TagFilterActivity.this.f24563v.m5243v();
            }
            if (TagFilterActivity.this.f24567z.getData().isEmpty()) {
                TagFilterActivity.this.f24561A.showCallback(C5446a.class);
            }
        }
    }

    /* renamed from: S0 */
    static /* synthetic */ int m6272S0(TagFilterActivity tagFilterActivity) {
        int i = tagFilterActivity.f24564w;
        tagFilterActivity.f24564w = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public void m6267X0() {
        AbstractC5582b m7839b = C5594i.m7839b();
        String str = this.f24565x;
        m7839b.m7858x0(str, this.f24564w + "").m2583k(C1493w.m21634f(this)).mo2505d(new C6112b(this, false));
    }

    /* renamed from: Y0 */
    private void m6266Y0() {
        this.f24566y = getIntent().getStringExtra("tag");
        this.f24565x = getIntent().getStringExtra("tag_id");
        m15548P0(this.f24566y);
        m6267X0();
    }

    /* renamed from: Z0 */
    private void m6265Z0() {
        this.f24563v = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.f24562u = (RecyclerView) findViewById(R.id.recyclerView);
        this.f24562u.setLayoutManager(new LinearLayoutManager(this));
        TagFilterMvListAdapter tagFilterMvListAdapter = new TagFilterMvListAdapter(R.layout.item_tag_movies_list, new ArrayList());
        this.f24567z = tagFilterMvListAdapter;
        this.f24562u.setAdapter(tagFilterMvListAdapter);
        this.f24567z.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.k1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                TagFilterActivity.this.m6262c1(baseQuickAdapter, view, i);
            }
        });
        this.f24561A = LoadSir.getDefault().register(this.f24563v, new C6164j1(this));
        this.f24563v.m5269I(true);
        this.f24563v.m5267K(true);
        this.f24563v.m5270H(true);
        this.f24563v.m5263O(new C6111a());
    }

    /* renamed from: a1 */
    public static void m6264a1(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, TagFilterActivity.class);
        intent.putExtra("tag", str);
        intent.putExtra("tag_id", str2);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public /* synthetic */ void m6262c1(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MoviesDetailActivity.m6517X1(this, this.f24567z.getItem(i).getId() + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d1 */
    public /* synthetic */ void m6260e1(View view) {
        m6267X0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tag_filter_mv);
        m15551M0();
        m6265Z0();
        m6266Y0();
    }
}
